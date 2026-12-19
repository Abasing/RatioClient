import collections
import json
import os
import zipfile

DL = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
BL = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'
SRC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'

for tag, path in [('DAT', DL), ('BIN', BL)]:
    z = zipfile.ZipFile(path)
    names = [n[:-6] for n in z.namelist() if n.endswith('.class')]
    print('=====', tag, 'classes', len(names))


def pkg_of(name):
    return name.rsplit('/', 1)[0] if '/' in name else '(default)'


z = zipfile.ZipFile(DL)
dnames = [n[:-6] for n in z.namelist() if n.endswith('.class')]
counts = collections.Counter(pkg_of(n) for n in dnames)
# collapse net.badlion.a subpackages? check any
sub_a = sorted(p for p in counts if p.startswith('net/badlion/a/'))
print('net/badlion/a subpackages:', sub_a[:10], len(sub_a))
print('--- DAT packages >=1 (excluding default) ---')
for p, c in sorted(counts.items()):
    if p == '(default)':
        continue
    # show all; group deeply maybe full
    print('%4d %s' % (c, p))
print('--- BIN packages ---')
zb = zipfile.ZipFile(BL)
bnames = [n[:-6] for n in zb.namelist() if n.endswith('.class')]
bc = collections.Counter(pkg_of(n) for n in bnames)
for p, c in sorted(bc.items()):
    print('%4d %s' % (c, p))
# file counts in dat-src by directory
fc = collections.Counter()
for dp, dn, fn in os.walk(SRC):
    rel = os.path.relpath(dp, SRC).replace('\\', '/')
    fc[rel] += sum(1 for f in fn if f.endswith('.java'))
print('--- DAT source files by directory ---')
for p, c in sorted(fc.items()):
    print('%4d %s' % (c, p))
