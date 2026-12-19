import zipfile, os
jar_path = r"C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.jar"
out = r"D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\mc-real.jar"
dat = set(n for n in zipfile.ZipFile(r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip").namelist() if n.endswith(".class"))
bn = set(n for n in zipfile.ZipFile(r"D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip").namelist() if n.endswith(".class"))
ov = dat | bn
z = zipfile.ZipFile(jar_path)
with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as zo:
    n = 0
    for name in z.namelist():
        if not name.endswith(".class"):
            continue
        sz = z.getinfo(name).file_size
        real = (name not in ov) or (sz > 100)
        if real:
            zo.writestr(name, z.read(name))
            n += 1
print("wrote", n, "real jar classes to", out)
