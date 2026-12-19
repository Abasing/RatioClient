import zipfile, os, subprocess, sys

OUT = r'D:\Projects\WingClient\analysis\work\kwscan'
os.makedirs(OUT, exist_ok=True)
KW = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())

zips = [
    r'D:\Projects\WingClient\analysis\out\client/BLClient-1.8.9.decrypted.zip',
    r'D:\Projects\WingClient\analysis\out\client/BLClient-1.8.9-bin.decrypted.zip',
]
names = {}
for path in zips:
    z = zipfile.ZipFile(path)
    for n in z.namelist():
        if n.endswith('.class'):
            names.setdefault(n[:-6], n)

for cn, n in names.items():
    data = zipfile.ZipFile(zips[0]).read(n) if n in zipfile.ZipFile(zips[0]).namelist() else None
    if data is None:
        continue
    fn = os.path.join(OUT, cn.replace('/', '_') + '.class')
    open(fn, 'wb').write(data)

javap = r'C:\Program Files\Java\jdk1.8.0_202\bin\javap.exe'
hits = {}
for fn in sorted(os.listdir(OUT)):
    if not fn.endswith('.class'):
        continue
    r = subprocess.run([javap, '-p', '-c', fn], capture_output=True, text=True)
    t = r.stdout
    for kw in sorted(KW):
        if re.search(r'\b' + kw + r'\b', t) and kw not in ('true', 'false', 'null'):
            hits.setdefault(kw, set()).add(fn)
import re
for kw, v in hits.items():
    print(kw, sorted(v)[:20], 'total', len(v))
