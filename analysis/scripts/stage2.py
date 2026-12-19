import json, os, re, shutil

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work\stage2'
shutil.rmtree(WORK, ignore_errors=True)
os.makedirs(WORK, exist_ok=True)

pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'(\S+\.java)', l)
    if m and m.group(1).startswith(DAT):
        err.add(m.group(1)[len(DAT) + 1:].replace('\\', '/'))
print('err', len(err))

cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
items = []  # (base, text, source_desc)
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    if rel in err:
        cands = cfr_by_base.get(base + '.java', [])
        if not cands:
            print('SKIP (no cfr)', entry)
            continue
        items.append((base, open(cands[0], encoding='utf-8', errors='replace').read(), 'cfr'))
    else:
        items.append((base, open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read(), 'dat'))

for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if f.endswith('.java'):
            items.append((os.path.basename(f)[:-5], open(os.path.join(dp, f), encoding='utf-8', errors='replace').read(), 'bin'))

print('items', len(items))

paths = []
bad = 0
for i, (base, text, src) in enumerate(items, 1):
    d = os.path.join(WORK, 's%05d' % i)
    os.makedirs(d, exist_ok=True)
    p = os.path.join(d, base + '.java')
    with open(p, 'w', encoding='utf-8', newline='\n') as fh:
        fh.write(text)
    if not os.path.isfile(p):
        bad += 1
        print('FAIL', base, src, 'parent listing:', os.listdir(d))
    paths.append(p)

print('staged', len(paths), 'bad', bad)

# list any duplicated (package, base) that would be lost
seen = {}
dups = 0
for it in manifest:
    entry = it['entry']
    if entry.endswith('.java'):
        key = entry
        if key in seen:
            dups += 1
print('manifest java entries', sum(1 for it in manifest if it['entry'].endswith('.java')))

with open(os.path.join(WORK, 'sources.txt'), 'w', encoding='utf-8') as fh:
    for p in paths:
        fh.write(p + '\n')
print('wrote sources.txt')
