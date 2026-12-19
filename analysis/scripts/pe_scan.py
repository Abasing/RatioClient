"""PE static scan for Badlion 4.5.12 native modules.

Extracts PE headers, sections, exports, imports, version info and categorized
strings. Read-only; outputs go to analysis/out/pe/<name>/.
"""

import collections
import hashlib
import json
import math
import os
import re
import sys

import pefile

OUT_ROOT = r"D:\Projects\WingClient\analysis\out\pe"

ASCII_RE = re.compile(rb"[\x20-\x7e]{5,}")
UTF16_RE = re.compile(rb"(?:[\x20-\x7e]\x00){4,}")

HOST_RE = re.compile(
    rb"(?i)\b[a-z0-9][a-z0-9.-]{1,60}\.(?:badlion\.net|moonsworth\.[a-z]{2,10}|minecraft\.net|mojang\.com|live\.com|microsoftonline\.com|xboxlive\.com|discord\.gg|discord\.com)\b"
)
URL_RE = re.compile(rb"https?://[\x21-\x7e]{4,160}")
GRPC_PATH_RE = re.compile(rb"/[a-z][a-z0-9_.]{1,40}\.[A-Z][A-Za-z0-9_]{1,40}/[A-Za-z][A-Za-z0-9_]{1,40}")
GRPC_HDR_RE = re.compile(rb"(?i)(?:application/grpc|grpc-[a-z-]+|:authority|grpc\.status|grpc\.message)")
BADLION_RE = re.compile(rb"(?i)badlion")
KEYWORD_RE = re.compile(
    rb"(?i)(?:launcher_cache|patcher|versionmanifest|versionservice|mcpatch|updates\.badlion|client-updates|java-updates|assets\.badlion|owlmessenger|servermapping|GetMinecraftClientVersions|MinecraftAuth|MinecraftPatcher|launchApp|jarUpdate|checkForJarUpdates|BLClient)"
)
ENV_RE = re.compile(rb"\b(?:BADLION|BLC|MOONSWORTH|MC|MINECRAFT)_[A-Z0-9_]{2,40}\b")


def entropy(data: bytes) -> float:
    if not data:
        return 0.0
    counts = collections.Counter(data)
    n = len(data)
    return -sum((c / n) * math.log2(c / n) for c in counts.values())


def unique_cap(values, cap=2000):
    seen = []
    s = set()
    for v in values:
        if v in s:
            continue
        s.add(v)
        seen.append(v)
        if len(seen) >= cap:
            break
    return seen


def main(paths):
    os.makedirs(OUT_ROOT, exist_ok=True)
    report = {}
    for path in paths:
        name = os.path.basename(path)
        entry = {"path": path, "size": os.path.getsize(path)}
        with open(path, "rb") as f:
            data = f.read()
        entry["sha256"] = hashlib.sha256(data).hexdigest()

        pe = pefile.PE(path, fast_load=False)
        entry["machine"] = hex(pe.FILE_HEADER.Machine)
        entry["timestamp"] = pe.FILE_HEADER.TimeDateStamp
        entry["characteristics"] = hex(pe.FILE_HEADER.Characteristics)
        entry["subsystem"] = pe.OPTIONAL_HEADER.Subsystem
        entry["dll"] = bool(pe.FILE_HEADER.Characteristics & 0x2000)
        entry["image_base"] = hex(pe.OPTIONAL_HEADER.ImageBase)

        sections = []
        for s in pe.sections:
            sname = s.Name.rstrip(b"\x00").decode("latin-1", "replace")
            sdata = s.get_data()
            sections.append(
                {
                    "name": sname,
                    "va": hex(s.VirtualAddress),
                    "vsize": s.Misc_VirtualSize,
                    "rawsize": s.SizeOfRawData,
                    "entropy": round(entropy(sdata), 3),
                    "flags": hex(s.Characteristics),
                }
            )
        entry["sections"] = sections

        imports = {}
        if hasattr(pe, "DIRECTORY_ENTRY_IMPORT"):
            for imp in pe.DIRECTORY_ENTRY_IMPORT:
                dll = imp.dll.decode("latin-1", "replace")
                names = []
                for sym in imp.imports[:400]:
                    if sym.name:
                        names.append(sym.name.decode("latin-1", "replace"))
                imports[dll] = names
        entry["imports"] = imports

        exports = []
        if hasattr(pe, "DIRECTORY_ENTRY_EXPORT"):
            for exp in pe.DIRECTORY_ENTRY_EXPORT.symbols:
                exports.append(
                    {
                        "ordinal": exp.ordinal,
                        "name": (exp.name.decode("latin-1", "replace") if exp.name else None),
                        "rva": hex(exp.address),
                    }
                )
        entry["exports"] = exports

        version = {}
        if hasattr(pe, "FileInfo"):
            for fileinfo_list in pe.FileInfo:
                for fi in fileinfo_list:
                    if hasattr(fi, "StringTable"):
                        for st in fi.StringTable:
                            for k, v in st.entries.items():
                                version[k.decode("latin-1", "replace")] = v.decode("latin-1", "replace")
        entry["version_info"] = version

        entry["has_vmp_section"] = any(".vmp" in s["name"].lower() or s["name"].lower().startswith(".vl") for s in sections)
        entry["imports_vmprotect"] = any("vmprotect" in d.lower() for d in imports)
        entry["imports_chilkat"] = [d for d in imports if "chilkat" in d.lower()]
        entry["imports_grpc"] = [d for d in imports if "grpc" in d.lower()]

        ascii_strings = [m.group().decode("latin-1", "replace") for m in ASCII_RE.finditer(data)]
        utf16_strings = [m.group().decode("utf-16-le", "replace") for m in UTF16_RE.finditer(data)]

        def matches(regex, strings):
            out = []
            for s in strings:
                out.extend(m.group().decode("latin-1", "replace") if isinstance(m.group(), bytes) else m.group() for m in regex.finditer(s.encode("latin-1", "replace")))
            return unique_cap(out, 1500)

        # Run regexes on raw bytes for correctness (UTF-16 handled separately).
        entry["hosts"] = unique_cap(m.group().decode("latin-1", "replace") for m in HOST_RE.finditer(data))
        entry["urls"] = unique_cap(m.group().decode("latin-1", "replace") for m in URL_RE.finditer(data))
        entry["grpc_paths"] = unique_cap(m.group().decode("latin-1", "replace") for m in GRPC_PATH_RE.finditer(data))
        entry["grpc_headers"] = unique_cap(m.group().decode("latin-1", "replace") for m in GRPC_HDR_RE.finditer(data))
        entry["env_vars"] = unique_cap(m.group().decode("latin-1", "replace") for m in ENV_RE.finditer(data))
        entry["keywords"] = unique_cap(
            (m.group().decode("latin-1", "replace") for m in KEYWORD_RE.finditer(data)), 800
        )

        # UTF-16 hosts/urls
        entry["utf16_hosts"] = unique_cap(m.group().decode("utf-16-le", "replace") for m in HOST_RE.finditer(data))
        entry["utf16_urls"] = unique_cap(m.group().decode("utf-16-le", "replace") for m in URL_RE.finditer(data))

        outdir = os.path.join(OUT_ROOT, name)
        os.makedirs(outdir, exist_ok=True)
        with open(os.path.join(outdir, "report.json"), "w", encoding="utf-8") as f:
            json.dump(entry, f, indent=1, ensure_ascii=False)
        with open(os.path.join(outdir, "strings-ascii.txt"), "w", encoding="utf-8", errors="replace") as f:
            f.write("\n".join(sorted(set(ascii_strings))))
        with open(os.path.join(outdir, "strings-utf16.txt"), "w", encoding="utf-8", errors="replace") as f:
            f.write("\n".join(sorted(set(utf16_strings))))

        report[name] = {
            "size": entry["size"],
            "sha256": entry["sha256"],
            "sections": [(s["name"], s["vsize"], s["entropy"]) for s in sections],
            "exports": len(exports),
            "imports": {d: len(v) for d, v in imports.items()},
            "has_vmp_section": entry["has_vmp_section"],
            "imports_vmprotect": entry["imports_vmprotect"],
            "hosts": entry["hosts"][:40],
            "urls": entry["urls"][:30],
            "grpc_paths": entry["grpc_paths"][:20],
            "env_vars": entry["env_vars"][:20],
        }

    with open(os.path.join(OUT_ROOT, "summary.json"), "w", encoding="utf-8") as f:
        json.dump(report, f, indent=1, ensure_ascii=False)
    print(json.dumps(report, indent=1, ensure_ascii=False))


if __name__ == "__main__":
    main(sys.argv[1:])
