import os, re, zipfile, struct

root = r'D:\Projects\WingClient\analysis\work\stage3'
sources = open(os.path.join(root, 'sources.txt'), encoding='utf-8').read().splitlines()

pkg_re = re.compile(r'^\s*package\s+([\w.]+)\s*;', re.M)
# key (package, top-level file name) -> list of source paths
top_map = {}
for s in sources:
    b = s.replace('\\\\?\\', '')
    base = os.path.basename(b)
    name = base[:-5]
    t = open(s, encoding='utf-8', errors='replace').read()
    m = pkg_re.search(t)
    pkg = m.group(1) if m else ''
    top_map.setdefault((pkg, name), []).append(s)

collisions = [
    'net/badlion/a/aGx$a$a',
    'net/badlion/a/aIL$a$a',
    'net/badlion/a/aJf$a$a',
    'net/badlion/a/aKv$a$a',
    'net/badlion/a/amy$a$a',
    'net/badlion/clientcommon/cef/WinTrustChecker$a$a',
    'net/badlion/clientcommon/cef/a$a',
    'net/badlion/clientcommon/manager/survey/a$a',
    'net/badlion/clientcommon/mods/misc/skyblockaddons/manager/b$b',
    'net/badlion/clientcommon/mods/misc/skyblockaddons/manager/fishing/c$c',
    'net/badlion/clientcommon/mods/misc/skyblockaddons/manager/o$c$a$a',
    'net/badlion/clientcommon/util/b$b',
]

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
names = [n[:-6] for n in z.namelist() if n.endswith('.class')]
source_classes = []
for c in names:
    top = c.split('$', 1)[0]
    if '/' in top:
        pkg, simple = top.rsplit('/', 1)
    else:
        pkg, simple = '', top
    pkg = pkg.replace('/', '.')
    if (pkg, simple) in top_map:
        source_classes.append(c)
print('top_map', len(top_map), 'source_classes in jar', len(source_classes))


def cp_utf8(data):
    out = []
    if data[:4] != b'\xca\xfe\xba\xbe':
        return out
    count = struct.unpack('>H', data[8:10])[0]
    i = 10
    idx = 1
    while idx < count:
        tag = data[i]
        i += 1
        if tag == 1:
            ln = struct.unpack('>H', data[i:i + 2])[0]
            i += 2
            out.append(data[i:i + ln].decode('utf-8', 'replace'))
            i += ln
        elif tag in (3, 4):
            i += 4
        elif tag in (5, 6):
            i += 8
            idx += 1
        elif tag in (7, 8, 16, 19, 20):
            i += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            i += 4
        elif tag == 15:
            i += 3
        else:
            raise ValueError('bad tag %d at %d' % (tag, i - 1))
        idx += 1
    return out

cache = {}
def get_utf8(c):
    if c not in cache:
        cache[c] = cp_utf8(z.read(c + '.class'))
    return cache[c]

for target in collisions:
    refs = {}
    for c in source_classes:
        for u in get_utf8(c):
            if target in u:
                refs[c] = u
                break
    print('=' * 80)
    print('TARGET', target, 'referencing classes', len(refs))
    files = {}
    for r in refs:
        top = r.split('$', 1)[0]
        if '/' in top:
            pkg, simple = top.rsplit('/', 1)
        else:
            pkg, simple = '', top
        pkg = pkg.replace('/', '.')
        for sp in top_map.get((pkg, simple), []):
            files.setdefault(sp, []).append((r, refs[r]))
    for sp, cls in sorted(files.items(), key=lambda x: str(x[0])):
        print('  FILE', sp)
        for c, u in cls:
            print('     ', c, '   UTF8:', u[:180])
