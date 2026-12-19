"""Static scan of the runtime-downloaded Badlion Java client.

Reads .minecraft/versions/BLClient/PRODUCTION4/1.8.9 (and 1.21.8) without
modifying it; writes a JSON report to analysis/out/java/.
"""

import collections
import hashlib
import json
import math
import os
import re
import zipfile
import zlib

ROOT = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4"
OUT = r"D:\Projects\WingClient\analysis\out\java"
ASCII_RE = re.compile(rb"[\x20-\x7e]{5,}")
HOST_RE = re.compile(rb"(?i)\b[a-z0-9][a-z0-9.-]{1,60}\.(?:badlion\.net|moonsworth\.[a-z]{2,10})\b")
URL_RE = re.compile(rb"https?://[\x21-\x7e]{4,160}")
VERSION_RE = re.compile(rb"\b\d+\.\d+\.\d+(?:[-+][A-Za-z0-9.]+)?\b")


def entropy(data):
    if not data:
        return 0.0
    counts = collections.Counter(data)
    n = len(data)
    return -sum((c / n) * math.log2(c / n) for c in counts.values())


def sha256(path):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def analyze_version(version):
    base = os.path.join(ROOT, version)
    out = {"version": version, "files": {}}
    for fn in ("BLClient.jar", "BLClient.dat", "BLClient.bin", "BLClient.json"):
        p = os.path.join(base, fn)
        if os.path.exists(p):
            out["files"][fn] = {"size": os.path.getsize(p), "sha256": sha256(p)}

    jp = os.path.join(base, "BLClient.json")
    if os.path.exists(jp):
        j = json.load(open(jp, encoding="utf-8"))
        out["json"] = {
            "keys": list(j.keys()),
            "id": j.get("id"),
            "type": j.get("type"),
            "mainClass": j.get("mainClass"),
            "assets": j.get("assets"),
            "assetIndex": j.get("assetIndex"),
            "minimumLauncherVersion": j.get("minimumLauncherVersion"),
            "releaseTime": j.get("releaseTime"),
            "time": j.get("time"),
            "downloads": j.get("downloads"),
            "minecraftArguments": j.get("minecraftArguments"),
            "logging": j.get("logging"),
        }
        libs = j.get("libraries", [])
        out["json"]["libraries_count"] = len(libs)
        custom = []
        for lib in libs:
            dl = lib.get("downloads") or {}
            art = dl.get("artifact") or {}
            url = art.get("url") or lib.get("url") or ""
            name = lib.get("name", "")
            if "badlion" in name.lower() or "badlion" in url.lower() or (url and "libraries.minecraft.net" not in url):
                custom.append({"name": name, "url": url, "path": art.get("path"), "sha1": art.get("sha1")})
        out["json"]["custom_libraries"] = custom

    jarp = os.path.join(base, "BLClient.jar")
    if os.path.exists(jarp):
        z = zipfile.ZipFile(jarp)
        names = z.namelist()
        classes = [n for n in names if n.endswith(".class")]
        out["jar"] = {"entries": len(names), "classes": len(classes)}
        pkgs = collections.Counter("/".join(n.split("/")[:3]) for n in classes if n.startswith("net/badlion/"))
        out["jar"]["badlion_packages"] = pkgs.most_common(40)
        top = collections.Counter(n.split("/")[0] for n in classes if "/" in n and not n.startswith("net/badlion/"))
        out["jar"]["other_top_packages"] = top.most_common(30)
        major = collections.Counter()
        for n in classes[:]:
            try:
                head = z.read(n)[:8]
            except Exception:
                continue
            if len(head) >= 8 and head[:4] == b"\xca\xfe\xba\xbe":
                major[int.from_bytes(head[6:8], "big")] += 1
        out["jar"]["class_major_versions"] = major.most_common()
        out["jar"]["meta_inf"] = [n for n in names if n.startswith("META-INF/")][:40]
        ext = collections.Counter(os.path.splitext(n)[1].lower() for n in names)
        out["jar"]["extensions"] = ext.most_common(20)
        # sample strings from client classes
        sample_classes = [n for n in classes if n.startswith("net/badlion/client/")][:12]
        samples = {}
        for n in sample_classes:
            data = z.read(n)
            strs = [s.decode("latin-1", "replace") for s in ASCII_RE.findall(data)]
            samples[n] = strs[:40]
        out["jar"]["client_class_strings"] = samples
        # scan decompressed payload for hosts/urls and version markers
        blob = b"".join(z.read(n) for n in classes)
        out["jar"]["hosts"] = sorted(set(m.group().decode("latin-1", "replace") for m in HOST_RE.finditer(blob)))[:100]
        out["jar"]["urls"] = sorted(set(m.group().decode("latin-1", "replace") for m in URL_RE.finditer(blob)))[:100]
        vers = collections.Counter(m.group().decode("latin-1", "replace") for m in VERSION_RE.finditer(blob))
        out["jar"]["version_strings_top"] = vers.most_common(40)
        badlion_str = [s.decode("latin-1", "replace") for s in ASCII_RE.findall(blob) if b"badlion" in s.lower()]
        out["jar"]["badlion_strings"] = sorted(set(badlion_str))[:120]
        out["jar"]["blob_entropy"] = round(entropy(blob), 3)

    for fn in ("BLClient.dat", "BLClient.bin"):
        p = os.path.join(base, fn)
        if not os.path.exists(p):
            continue
        data = open(p, "rb").read()
        info = {"magic": data[:16].hex(), "entropy": round(entropy(data), 3), "size": len(data)}
        info["zip_headers"] = data.count(b"PK\x03\x04")
        info["has_badlion_ascii"] = b"badlion" in data.lower()
        info["has_class_magic"] = data.count(b"\xca\xfe\xba\xbe")
        try:
            z = zipfile.ZipFile(p)
            info["is_zip"] = True
            info["zip_entries"] = len(z.namelist())
            info["zip_sample"] = z.namelist()[:20]
        except Exception as e:
            info["is_zip"] = False
            info["zip_error"] = repr(e)[:120]
        # try zlib at offsets
        for off in (0, 4, 8, 16):
            try:
                d = zlib.decompressobj().decompress(data[off:off + 1 << 20])
                info[f"zlib_at_{off}"] = len(d)
            except Exception:
                pass
        out[fn] = info

    return out


def main():
    os.makedirs(OUT, exist_ok=True)
    report = {}
    for ver in ("1.8.9", "1.21.8"):
        if os.path.isdir(os.path.join(ROOT, ver)):
            report[ver] = analyze_version(ver)
    with open(os.path.join(OUT, "report.json"), "w", encoding="utf-8") as f:
        json.dump(report, f, indent=1, ensure_ascii=False)
    print(json.dumps(report, indent=1, ensure_ascii=False)[:20000])


if __name__ == "__main__":
    main()
