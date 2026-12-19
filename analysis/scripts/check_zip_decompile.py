import zipfile, collections, re

SRC = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
OUT = r"D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src.zip"

zs = zipfile.ZipFile(SRC)
zo = zipfile.ZipFile(OUT)
src = [n[:-6].replace("/", ".") for n in zs.namelist() if n.endswith(".class")]
java = set(n[:-5].replace("/", ".") for n in zo.namelist() if n.endswith(".java"))
print("src classes", len(src), "java files", len(java))
missing = sorted(set(src) - java)
extra = sorted(java - set(src))
print("classes without own .java:", len(missing), "extra java:", len(extra))
outer_missing = [m for m in missing if "$" not in m]
print("top-level missing:", len(outer_missing), outer_missing[:30])
# suffix pattern of missing inner classes
suf = collections.Counter(m.split("$",1)[1] for m in missing)
print("missing inner suffix samples:", suf.most_common(20))
# check that outer file exists for all missing, or is itself missing?
orphans = []
for m in missing:
    base = m.split("$",1)[0]
    if base not in java:
        orphans.append(m)
print("missing whose outer is also missing:", len(orphans), orphans[:20])
# count inner classes present as separate files
inner_present = [j for j in java if "$" in j]
print("inner classes present as separate files:", len(inner_present), inner_present[:10])

# check log categories
log = open(r"D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-vineflower-zip.log", encoding="utf-8", errors="replace").read().splitlines()
print("log lines", len(log))
print("warn lines", sum(1 for l in log if l.startswith("WARN")))
print("error lines", sum(1 for l in log if l.startswith("ERROR")))
print("other lines", sum(1 for l in log if not l.startswith(("WARN","ERROR"))))
for l in log:
    if not l.startswith(("ERROR: Unable to simplify switch on enum",)):
        print("LOG:", l)

# show sizes of some extracted java entries
for name in ["net/badlion/client/Wrapper.java", "net/badlion/a/IN.java", "net/badlion/a/in.java", "net/badlion/a/azi.java", "net/badlion/a/azI.java"]:
    if name in zo.namelist():
        b = zo.read(name)
        print("ENTRY", name, len(b), b.splitlines()[0][:100] if b else b"")
    else:
        print("MISSING ENTRY", name)
