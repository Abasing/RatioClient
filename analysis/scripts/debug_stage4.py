import json, os, re

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))
for it in manifest:
    entry = it['entry']
    if entry in ('net/badlion/a/auX.java', 'net/badlion/a/aux.java'):
        rel = it['extracted']
        print(entry, 'rel=', rel, 'rel in err:', rel in err)
        print('  base:', entry.rsplit('/', 1)[-1][:-5])
        # check cfr
        cands = [f for dp, dn, fn in os.walk(r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined') for f in fn if f == entry.rsplit('/', 1)[-1][:-5] + '.java']
        print('  cfr cands:', cands)
