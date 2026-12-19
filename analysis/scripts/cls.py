import json, os, sys

ROOT = r"D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9"
archive = sys.argv[1]
name = sys.argv[2].replace(".", "/")
mode = sys.argv[3] if len(sys.argv) > 3 else "path"

man = json.load(open(os.path.join(ROOT, archive + "-src", "_manifest.json"), encoding="utf-8"))
by_entry = {m["entry"]: m["extracted"] for m in man}

candidates = []
if name.endswith(".class"):
    name = name[:-6]
candidates.append(name + ".java")
# walk outer classes if inner class was folded
parts = name.split("$")
for i in range(len(parts) - 1, 0, -1):
    candidates.append("$".join(parts[:i]) + ".java")

entry = None
for c in candidates:
    if c in by_entry:
        entry = c
        break
if entry is None:
    print("NOT FOUND", name)
    sys.exit(1)
dst = os.path.join(ROOT, archive + "-src", by_entry[entry].replace("/", os.sep))
print(by_entry[entry])
if mode == "cat":
    sys.stdout.reconfigure(encoding="utf-8")
    print(open(dst, encoding="utf-8", errors="replace").read())
elif mode == "head":
    n = int(sys.argv[4]) if len(sys.argv) > 4 else 80
    sys.stdout.reconfigure(encoding="utf-8")
    for i, line in enumerate(open(dst, encoding="utf-8", errors="replace")):
        if i >= n:
            break
        print(line, end="")
