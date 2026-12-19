"""Static analysis helper for badlion_js.dll and other PEs.

Read-only. Does not modify the target binary. Provides annotated disassembly,
decoded obfuscated-string labels, direct-call xrefs, and call graph queries.

Usage:
  python js_reverse.py funcs [--min SIZE] [--max SIZE]
  python js_reverse.py dump ADDR [--len N] [--out FILE]
  python js_reverse.py callers ADDR
  python js_reverse.py calls ADDR
  python js_reverse.py strings [PATTERN]
  python js_reverse.py strrefs ADDR
  python js_reverse.py callgraph ADDR [--depth N] [--out FILE]
"""

import argparse
import os
import re
import struct
import sys

import capstone
import pefile

DEFAULT_DLL = r"D:\Badlion\Launcher\Badlion Client\native-modules\badlion_js.dll"
DEFAULT_STRINGS = r"D:\Projects\WingClient\analysis\out\pe\badlion_js_strings.txt"


class PEAnalysis:
    def __init__(self, path=DEFAULT_DLL, strings_path=DEFAULT_STRINGS):
        self.path = path
        self.pe = pefile.PE(path)
        self.base = self.pe.OPTIONAL_HEADER.ImageBase
        self.md = capstone.Cs(capstone.CS_ARCH_X86, capstone.CS_MODE_64)
        self.md.detail = False

        self.imports = {}
        for entry in getattr(self.pe, "DIRECTORY_ENTRY_IMPORT", []):
            dll = entry.dll.decode("latin-1", "replace")
            for sym in entry.imports:
                name = sym.name.decode("latin-1", "replace") if sym.name else f"ord_{sym.ordinal}"
                self.imports[sym.address] = f"{dll}!{name}"

        self.exports = {}
        if hasattr(self.pe, "DIRECTORY_ENTRY_EXPORT"):
            for exp in self.pe.DIRECTORY_ENTRY_EXPORT.symbols:
                if exp.name:
                    self.exports[exp.name.decode("latin-1", "replace")] = exp.address - self.base

        self.funcs = {}
        for entry in getattr(self.pe, "DIRECTORY_ENTRY_EXCEPTION", []):
            start = entry.struct.BeginAddress
            end = entry.struct.EndAddress
            if end > start:
                self.funcs[start] = max(self.funcs.get(start, 0), end)

        self.strings = {}
        if strings_path and os.path.exists(strings_path):
            with open(strings_path, encoding="utf-8") as f:
                for line in f:
                    m = re.match(r"0x([0-9a-f]+): (.*)", line.rstrip("\n"))
                    if m:
                        self.strings[int(m.group(1), 16)] = m.group(2)

        self._text = None
        self._call_index = None
        self._data_ref_index = None

    def text_section(self):
        if self._text is None:
            for s in self.pe.sections:
                if s.Name.rstrip(b"\x00") == b".text":
                    self._text = (s.VirtualAddress, s.Misc_VirtualSize, s.get_data())
                    break
        return self._text

    def read(self, rva, size):
        return self.pe.get_data(rva, size)

    def label(self, rva):
        if rva in self.imports:
            return f"IMP {self.imports[rva]}"
        if rva in self.strings:
            return f"STR {rva:#x} {self.strings[rva]!r}"
        if rva in self.funcs:
            return f"FUNC {rva:#x} ({self.funcs[rva] - rva}B)"
        return f"->{rva:#x}"

    def disasm(self, rva, size):
        return list(self.md.disasm(self.read(rva, size), self.base + rva))

    def dump(self, rva, size=None, out=None):
        if size is None:
            end = self.funcs.get(rva)
            if end is None:
                raise ValueError(f"{rva:#x} is not a known function start; pass --len")
            size = end - rva
        lines = [f"=== {rva:#x}-{rva + size:#x} ({size} B) ==="]
        for ins in self.disasm(rva, size):
            off = ins.address - self.base
            line = f"{off:06x}: {ins.mnemonic:8} {ins.op_str}"
            if ins.mnemonic in ("call", "jmp", "je", "jne", "jz", "jnz", "ja", "jb", "jae",
                                "jbe", "jg", "jl", "jge", "jle", "js", "jns", "jo", "jno") \
                    and ins.op_str.startswith("0x"):
                target = int(ins.op_str, 16) - self.base
                if ins.mnemonic == "call":
                    line += "  ; " + self.label(target)
                elif target in self.funcs:
                    line += f"  ; {target:#x}"
            elif "rip +" in ins.op_str or "rip -" in ins.op_str:
                m = re.search(r"rip ([+-]) (0x[0-9a-f]+)", ins.op_str)
                if m:
                    disp = int(m.group(2), 16)
                    target = off + ins.size + (disp if m.group(1) == "+" else -disp)
                    if target in self.strings:
                        line += f"  ; STR {target:#x} {self.strings[target]!r}"
                    elif target in self.exports:
                        line += f"  ; EXPORT {target:#x}"
            lines.append(line)
        text = "\n".join(lines)
        if out:
            with open(out, "w", encoding="utf-8") as f:
                f.write(text + "\n")
            return f"wrote {out} ({len(lines) - 1} instructions)"
        return text

    def build_call_index(self):
        if self._call_index is not None:
            return
        va, vsize, data = self.text_section()
        index = {}
        n = len(data)
        i = 0
        # Linear sweep by decoding instructions would be expensive; find E8/E9 by
        # walking function bodies. Pdata covers almost all real code.
        for fstart, fend in self.funcs.items():
            if fstart < va or fend > va + vsize:
                continue
            start = fstart - va
            size = fend - fstart
            for ins in self.md.disasm(data[start:start + size], self.base + fstart):
                if ins.mnemonic == "call" and ins.op_str.startswith("0x"):
                    target = int(ins.op_str, 16) - self.base
                    index.setdefault(target, []).append(ins.address - self.base)
        self._call_index = index

    def build_data_ref_index(self):
        if self._data_ref_index is not None:
            return
        va, vsize, data = self.text_section()
        index = {}
        # Collect RIP-relative targets by decoding every pdata function.
        for fstart, fend in self.funcs.items():
            if fstart < va or fend > va + vsize:
                continue
            start = fstart - va
            for ins in self.md.disasm(data[start:start + (fend - fstart)], self.base + fstart):
                m = re.search(r"rip ([+-]) (0x[0-9a-f]+)", ins.op_str)
                if m:
                    off = ins.address - self.base
                    disp = int(m.group(2), 16)
                    target = off + ins.size + (disp if m.group(1) == "+" else -disp)
                    index.setdefault(target, []).append(off)
        self._data_ref_index = index

    def callers(self, target):
        self.build_call_index()
        return self._call_index.get(target, [])

    def calls(self, fstart):
        fend = self.funcs.get(fstart)
        if fend is None:
            raise ValueError(f"{fstart:#x} not a known function")
        va, vsize, data = self.text_section()
        out = []
        for ins in self.md.disasm(data[fstart - va:fend - va], self.base + fstart):
            if ins.mnemonic == "call" and ins.op_str.startswith("0x"):
                out.append((ins.address - self.base, int(ins.op_str, 16) - self.base))
        return out

    def callgraph(self, root, depth=2, out=None):
        lines = [f"=== callgraph {root:#x} depth={depth} ==="]
        seen = set()

        def walk(fn, d, indent):
            lines.append(f"{indent}{fn:#x} ({self.funcs.get(fn, 0) - fn}B)")
            if d == 0 or fn in seen:
                return
            seen.add(fn)
            for callsite, target in self.calls(fn):
                if target in self.funcs or target in self.imports:
                    desc = self.label(target)
                    lines.append(f"{indent}  {callsite:#x}: {desc}")
                    if target in self.funcs and target not in self.imports:
                        walk(target, d - 1, indent + "    ")
                else:
                    lines.append(f"{indent}  {callsite:#x}: ->{target:#x}")

        walk(root, depth, "")
        text = "\n".join(lines)
        if out:
            with open(out, "w", encoding="utf-8") as f:
                f.write(text + "\n")
            return f"wrote {out} ({len(lines)} lines)"
        return text


def parse_addr(s):
    return int(s, 16) if isinstance(s, str) and s.lower().startswith("0x") else int(s, 16)


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--dll", default=DEFAULT_DLL)
    ap.add_argument("--strings", default=DEFAULT_STRINGS)
    sub = ap.add_subparsers(dest="cmd", required=True)

    p = sub.add_parser("funcs")
    p.add_argument("--min", type=int, default=0)
    p.add_argument("--max", type=int, default=1 << 30)

    p = sub.add_parser("dump")
    p.add_argument("addr")
    p.add_argument("--len", type=lambda x: int(x, 0), default=None)
    p.add_argument("--out")

    p = sub.add_parser("callers")
    p.add_argument("addr")

    p = sub.add_parser("calls")
    p.add_argument("addr")

    p = sub.add_parser("strings")
    p.add_argument("pattern", nargs="?")

    p = sub.add_parser("strrefs")
    p.add_argument("addr")

    p = sub.add_parser("callgraph")
    p.add_argument("addr")
    p.add_argument("--depth", type=int, default=2)
    p.add_argument("--out")

    args = ap.parse_args()
    an = PEAnalysis(args.dll, args.strings)

    if args.cmd == "funcs":
        for addr in sorted(an.funcs):
            size = an.funcs[addr] - addr
            if args.min <= size <= args.max:
                print(f"{addr:06x} {size:6d}")
    elif args.cmd == "dump":
        print(an.dump(parse_addr(args.addr), args.len, args.out))
    elif args.cmd == "callers":
        target = parse_addr(args.addr)
        callers = an.callers(target)
        print(f"callers of {target:#x}: {len(callers)}")
        for c in callers:
            owner = None
            for fs, fe in an.funcs.items():
                if fs <= c < fe:
                    owner = fs
                    break
            print(f"  {c:#x} in {owner:#x}" if owner is not None else f"  {c:#x}")
    elif args.cmd == "calls":
        fn = parse_addr(args.addr)
        for site, target in an.calls(fn):
            print(f"{site:#x}: {target:#x}  {an.label(target)}")
    elif args.cmd == "strings":
        for addr in sorted(an.strings):
            if args.pattern is None or args.pattern.lower() in an.strings[addr].lower():
                print(f"{addr:06x}: {an.strings[addr]}")
    elif args.cmd == "strrefs":
        target = parse_addr(args.addr)
        an.build_data_ref_index()
        refs = an._data_ref_index.get(target, [])
        print(f"data refs to {target:#x}: {len(refs)}")
        for r in refs:
            print(f"  {r:#x}")
    elif args.cmd == "callgraph":
        print(an.callgraph(parse_addr(args.addr), args.depth, args.out))


if __name__ == "__main__":
    main()
