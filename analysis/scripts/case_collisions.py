import zipfile, collections, sys

def scan(path):
    z = zipfile.ZipFile(path)
    names = [n for n in z.namelist() if n.endswith(".class")]
    bylow = collections.defaultdict(list)
    for n in names:
        bylow[n.lower()].append(n)
    coll = {k: v for k, v in bylow.items() if len(v) > 1}
    print(path)
    print("  classes:", len(names), "case-colliding groups:", len(coll), "classes involved:", sum(len(v) for v in coll.values()))
    for k, v in list(coll.items())[:40]:
        print("   ", v)
    return coll

scan(r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip")
scan(r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip")
scan(r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.jar")
