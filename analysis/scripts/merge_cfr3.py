import json, os, re, shutil

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work\merged3'
shutil.rmtree(WORK, ignore_errors=True)
os.makedirs(WORK, exist_ok=True)

pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'(\S+\.java)', l)
    if m:
        path = m.group(1)
        if path.startswith(DAT):
            rel = path[len(DAT) + 1:].replace('\\', '/')
            err.add(rel)
print('err count', len(err))

cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
merged = {}
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    if rel in err:
        cands = cfr_by_base.get(base + '.java', [])
        if not cands:
            continue
        text = open(cands[0], encoding='utf-8', errors='replace').read()
    else:
        text = open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read()
    if base not in merged:
        merged[base] = text

for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if not f.endswith('.java'):
            continue
        base = os.path.basename(f)[:-5]
        if base not in merged:
            merged[base] = open(os.path.join(dp, f), encoding='utf-8', errors='replace').read()

print('merged bases', len(merged))
for base, text in merged.items():
    open(os.path.join(WORK, base + '.java'), 'w', encoding='utf-8', newline='\n').write(text)
