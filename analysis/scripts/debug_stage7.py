import json, os, re

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))
cfr_files = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_files.setdefault(f, []).append(os.path.join(dp, f))
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
items = []
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    if rel in err:
        cands = cfr_files.get(base + '.java', [])
        if not cands:
            continue
        text = open(cands[0], encoding='utf-8', errors='replace').read()
    else:
        text = open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read()
    items.append((base, text))
for i, (base, text) in enumerate(items, 1):
    if base in ('auX', 'aux'):
        print('item index', i, 'base', base, 'stage', os.path.join(r'D:\Projects\WingClient\analysis\work\javac-trial\src', 's%05d' % i, base + '.java'))
print('total items', len(items))
