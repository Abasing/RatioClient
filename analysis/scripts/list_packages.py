import zipfile, collections, sys
sys.stdout = open(r"D:\Projects\WingClient\analysis\out\java\client_packages.txt", "w", encoding="utf-8")

DAT = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip"
BIN = r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip"

for tag, path in [("DAT", DAT), ("BIN", BIN)]:
    z = zipfile.ZipFile(path)
    names = sorted(n[:-6] for n in z.namelist() if n.endswith(".class"))
    print(f"===== {tag} classes={len(names)} =====")
    pk = collections.Counter("/".join(n.split("/")[:3]) for n in names)
    for k, v in pk.most_common():
        print(f"{v:5d} {k}")
    if tag == "DAT":
        other = [n for n in names if not n.startswith("net/badlion/a/") and "/" in n]
        print("--- named packages deeper counts (non net/badlion/a) ---")
        pk4 = collections.Counter("/".join(n.split("/")[:5]) if n.count("/") >= 4 else "/".join(n.split("/")[:-1]) for n in other)
        for k, v in sorted(pk4.items()):
            print(f"{v:5d} {k}")
        print("--- net/badlion/client files ---")
        for n in names:
            if n.startswith("net/badlion/client/"):
                print(" ", n)
        print("--- clientcommon/hooks/main/redirect/event/manager files ---")
        for n in names:
            if any(n.startswith(p) for p in ("net/badlion/clientcommon/hooks/","net/badlion/clientcommon/main/","net/badlion/clientcommon/redirect/","net/badlion/clientcommon/event/","net/badlion/clientcommon/manager/")):
                print(" ", n)
        print("--- clientcommon/mods files ---")
        for n in names:
            if n.startswith("net/badlion/clientcommon/mods/"):
                print(" ", n)
