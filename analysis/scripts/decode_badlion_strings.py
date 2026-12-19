"""Decode obfuscated GString constructors in badlion_js.dll.

The binary stores patch/string constructor constants XORed with a 96-qword
master keystream. The keystream is extracted from the longest in-place
decryptor function (all decryptors begin by cycling through the same qwords).
String constructors call helper 0x3370 once per qword constant; decoded bytes
are little-endian qwords with trailing NUL padding trimmed.

Writes analysis/out/pe/badlion_js_strings.txt in the format:
    0xADDR: string
where ADDR is the constructor RVA (the same address is the call target that
materializes the string at runtime).
"""

import os
import re
import struct
import sys

import capstone
import pefile

DEFAULT_DLL = r"D:\Badlion\Launcher\Badlion Client\native-modules\badlion_js.dll"
DEFAULT_OUT = r"D:\Projects\WingClient\analysis\out\pe\badlion_js_strings.txt"
IDENTITY_HELPER = 0x3370
FIRST_KEY_QWORD = 0x2ED6638D4310CC65


class Decoder:
    def __init__(self, dll):
        self.dll = dll
        self.pe = pefile.PE(dll)
        self.base = self.pe.OPTIONAL_HEADER.ImageBase
        self.md = capstone.Cs(capstone.CS_ARCH_X86, capstone.CS_MODE_64)
        self.funcs = {}
        for entry in getattr(self.pe, "DIRECTORY_ENTRY_EXCEPTION", []):
            start = entry.struct.BeginAddress
            end = entry.struct.EndAddress
            if end > start:
                self.funcs[start] = max(self.funcs.get(start, 0), end)
        self.keystream = self._extract_keystream()

    def _qwords_for(self, start, end, max_instructions=20000):
        data = self.pe.get_data(start, end - start)
        qwords = []
        for count, ins in enumerate(self.md.disasm(data, self.base + start)):
            if count > max_instructions:
                break
            if ins.mnemonic == "movabs" and ins.op_str.startswith("rcx, "):
                try:
                    qwords.append(int(ins.op_str.split(", ", 1)[1], 16))
                except ValueError:
                    pass
        return qwords

    def _extract_keystream(self):
        best = None
        best_addr = None
        for start, end in self.funcs.items():
            if end - start > 6000:
                continue
            qwords = self._qwords_for(start, end)
            if qwords and qwords[0] == FIRST_KEY_QWORD and (best is None or len(qwords) > len(best)):
                best = qwords
                best_addr = start
        if not best:
            raise RuntimeError("master keystream decryptor not found")
        self.keystream_addr = best_addr
        self.keystream_len = len(best)
        return best

    def decode_qwords(self, qwords):
        if len(qwords) > len(self.keystream):
            raise ValueError(f"constructor needs {len(qwords)} qwords, keystream has {len(self.keystream)}")
        raw = b"".join(struct.pack("<Q", q ^ k) for q, k in zip(qwords, self.keystream))
        nul = raw.find(b"\x00")
        if nul >= 0:
            raw = raw[:nul]
        try:
            text = raw.decode("utf-8")
        except UnicodeDecodeError:
            text = raw.decode("latin-1")
        return text

    def iter_constructor_qwords(self):
        # Every string constructor starts with: sub rsp, imm ; mov rdx, rcx ;
        # then alternates movabs rcx,<key> / call 0x3370 / mov [rdx+off],rax.
        for start, end in sorted(self.funcs.items()):
            size = end - start
            if size < 20 or size > 1200:
                continue
            data = self.pe.get_data(start, min(size, 1200))
            insns = list(self.md.disasm(data, self.base + start))
            if not insns or insns[0].mnemonic not in ("sub", "mov", "push", "lea"):
                continue
            calls_identity = [ins for ins in insns if ins.mnemonic == "call" and ins.op_str == f"0x{self.base + IDENTITY_HELPER:x}"]
            if not calls_identity:
                continue
            qwords = []
            for ins in insns:
                if ins.mnemonic == "movabs" and ins.op_str.startswith("rcx, "):
                    try:
                        qwords.append(int(ins.op_str.split(", ", 1)[1], 16))
                    except ValueError:
                        pass
            if not qwords or len(qwords) != len(calls_identity):
                continue
            # Decryptor helper functions themselves start with the keystream's
            # first qword and are not string constructors.
            if qwords[0] == FIRST_KEY_QWORD and all(q == k for q, k in zip(qwords, self.keystream)):
                continue
            try:
                text = self.decode_qwords(qwords)
            except ValueError:
                continue
            yield start, len(qwords), text


def main():
    dll = sys.argv[1] if len(sys.argv) > 1 else DEFAULT_DLL
    out = sys.argv[2] if len(sys.argv) > 2 else DEFAULT_OUT
    dec = Decoder(dll)
    print(f"keystream: {dec.keystream_len} qwords from decryptor {dec.keystream_addr:#x}")
    entries = list(dec.iter_constructor_qwords())
    entries.sort()
    lines = [f"# master key qwords: {dec.keystream_len} (decryptor {dec.keystream_addr:#x})"]
    nonstring = 0
    for addr, nq, text in entries:
        if not text or any((ord(c) < 0x20 and c not in "\r\n\t") or ord(c) == 0x7F for c in text):
            lines.append(f"0x{addr:06x}: <NONSTRING>")
            nonstring += 1
        else:
            lines.append(f"0x{addr:06x}: {text}")
    os.makedirs(os.path.dirname(out), exist_ok=True)
    with open(out, "w", encoding="utf-8", newline="\n") as f:
        f.write("\n".join(lines) + "\n")
    print(f"decoded {len(entries)} constructors ({nonstring} non-printable) -> {out}")


if __name__ == "__main__":
    main()
