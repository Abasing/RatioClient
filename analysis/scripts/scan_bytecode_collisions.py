import zipfile
z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
hits = []
for n in z.namelist():
    if not n.endswith('.class'):
        continue
    base = n[:-6]
    parts = base.split('/')
    cls = parts[-1]
    if '$' not in cls:
        continue
    segs = cls.split('$')
    outer = segs[0]
    names = [outer]
    for s in segs[1:]:
        if s and not s[0].isdigit():
            if s in names:
                hits.append((base, list(names), s))
            names.append(s)
print('total collisions', len(hits))
for h in hits:
    print(h)
