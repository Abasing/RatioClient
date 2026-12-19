import zipfile, hashlib, collections, json, os

JAR = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.jar"
DAT = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
BIN = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip"

zj = zipfile.ZipFile(JAR)
zd = zipfile.ZipFile(DAT)
zb = zipfile.ZipFile(BIN)

jclasses = {n: zj.read(n) for n in zj.namelist() if n.endswith(".class")}
dclasses = {n: zd.read(n) for n in zd.namelist() if n.endswith(".class")}
bclasses = {n: zb.read(n) for n in zb.namelist() if n.endswith(".class")}

print("counts: jar", len(jclasses), "dat", len(dclasses), "bin", len(bclasses))

# Compare bytes where names overlap
same = 0
diff = []
for n, d in dclasses.items():
    if n in jclasses:
        if jclasses[n] == d:
            same += 1
        else:
            diff.append((n, len(jclasses[n]), len(d)))
print("dat vs jar identical:", same, "different:", len(diff))
print("sample diff:", diff[:15])

same_b = 0
diff_b = []
for n, d in bclasses.items():
    if n in jclasses:
        if jclasses[n] == d:
            same_b += 1
        else:
            diff_b.append((n, len(jclasses[n]), len(d)))
print("bin vs jar identical:", same_b, "different:", len(diff_b))
print("sample diff bin:", diff_b[:10])

# jar extra classes by package
extra = sorted(set(jclasses) - set(dclasses) - set(bclasses))
pkg = collections.Counter(n.rsplit("/", 1)[0] if "/" in n else "(default)" for n in extra)
print("jar-only classes:", len(extra))
print("jar-only by package:", pkg.most_common(30))

# dat extra
print("jar net/badlion/a not in dat:", sorted(set(n for n in jclasses if n.startswith("net/badlion/a/")) - set(dclasses))[:20])

# sizes of jar-only
sizes = [len(jclasses[n]) for n in extra]
print("jar-only size min/max/avg:", min(sizes), max(sizes), sum(sizes)/len(sizes))
# how many jar-only are tiny (<100 bytes)
print("jar-only <=100b:", sum(1 for s in sizes if s <= 100), "<=500b:", sum(1 for s in sizes if s <= 500))

# Non-class resources in jar
res = [n for n in zj.namelist() if not n.endswith(".class")]
rpk = collections.Counter(n.split("/",1)[0] if "/" in n else "(root)" for n in res)
print("jar resources:", len(res), rpk.most_common(20))
print("jar root files:", [n for n in res if "/" not in n][:30])
