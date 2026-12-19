import zipfile, re

KW = set('abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null'.split())

zips = [
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip', 'dat'),
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip', 'bin'),
]
kw_classes = set()
for path, label in zips:
    z = zipfile.ZipFile(path)
    for n in z.namelist():
        if not n.endswith('.class'):
            continue
        simple = n.rsplit('/', 1)[-1][:-6]
        if simple in KW or '$' in simple and any(p in KW for p in simple.split('$')):
            kw_classes.add((label, n))
print('keyword class names:')
for c in sorted(kw_classes):
    print(c)
