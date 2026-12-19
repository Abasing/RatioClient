import zipfile, collections, os

JAR = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.jar"
DAT = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
BIN = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip"
JSON = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.json"

zj = zipfile.ZipFile(JAR); zd = zipfile.ZipFile(DAT); zb = zipfile.ZipFile(BIN)
jn = [n for n in zj.namelist() if n.endswith(".class")]
dn = [n for n in zd.namelist() if n.endswith(".class")]
bn = [n for n in zb.namelist() if n.endswith(".class")]

print("== stub sample ==")
for n in ["b$8.class", "com/mlomb/freetypejni/Bitmap.class", "net/badlion/a/W.class", "net/badlion/client/Wrapper.class"]:
    if n in jn:
        b = zj.read(n)
        print(n, len(b), b.hex())
    else:
        print(n, "not in jar")

print("\n== bin class list ==")
for n in sorted(bn):
    print(n, len(zb.read(n)))

print("\n== dat top packages ==")
pk = collections.Counter("/".join(n.split("/")[:-1]) for n in dn)
for k, v in pk.most_common(40):
    print(v, k)

print("\n== net/badlion/* classes in dat (depth<=3) ==")
sub = collections.Counter()
for n in dn:
    p = n.split("/")
    if p[:2] == ["net", "badlion"]:
        sub["/".join(p[:4]) if len(p) > 4 else "/".join(p[:-1])] += 1
for k, v in sorted(sub.items()):
    print(v, k)

print("\n== overlap dat/bin ==")
ov = sorted(set(dn) & set(bn))
print(len(ov), ov)
for n in ov:
    a, b = zd.read(n), zb.read(n)
    print(n, "dat", len(a), "bin", len(b), "same", a == b)

print("\n== files in jar root/META-INF ==")
for n in zj.namelist():
    if "/" not in n or n.startswith("META-INF"):
        print(n, zj.getinfo(n).file_size)

print("\n== BLClient.json head ==")
with open(JSON, "r", encoding="utf-8", errors="replace") as f:
    print(f.read(3000))
