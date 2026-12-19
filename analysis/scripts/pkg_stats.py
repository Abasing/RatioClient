import zipfile, collections, re

DAT = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
BIN = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip"
OBF_RE = re.compile(r"^[A-Za-z]{1,2}(\$.*)?$|^[A-Za-z]\$[A-Za-z0-9$]+$")

for tag, path in [("DAT", DAT), ("BIN", BIN)]:
    z = zipfile.ZipFile(path)
    names = sorted(n[:-6] for n in z.namelist() if n.endswith(".class"))
    print(f"===== {tag} {len(names)} =====")
    groups = collections.defaultdict(list)
    for n in names:
        parts = n.split("/")
        pkg = "/".join(parts[:-1]) if len(parts) > 1 else "(default)"
        groups[pkg].append((parts[-1], n))
    for pkg in sorted(groups):
        if pkg.startswith("net/badlion/a") or pkg == "(default)" or pkg.startswith("net/optifine") or pkg.startswith("net/minecraft") or pkg.startswith("com/") or pkg.startswith("org/"):
            continue
        items = groups[pkg]
        base_classes = [c for c in items if "$" not in c[0]]
        obf = [c for c in base_classes if OBF_RE.match(c[0])]
        clean = [c for c in base_classes if not OBF_RE.match(c[0])]
        print(f"{pkg:70s} base={len(base_classes):3d} obf={len(obf):3d} clean={len(clean):3d}")
        if pkg in ("net/badlion/clientcommon/mods/render", "net/badlion/clientcommon/mods/misc", "net/badlion/clientcommon/util", "net/badlion/clientcommon/manager", "net/badlion/clientcommon/type"):
            print("     clean:", ", ".join(c[0] for c in clean[:60]))
            print("     obf:", ", ".join(c[0] for c in obf[:40]))
