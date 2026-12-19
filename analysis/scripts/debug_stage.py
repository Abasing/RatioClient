import json, os, re

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))
print('err size', len(err))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
targets = {'net/badlion/a/auX.java', 'net/badlion/a/aux.java', 'net/badlion/a/do.java', 'net/badlion/a/if.java'}
for it in manifest:
    entry = it['entry']
    if entry in targets:
        rel = it['extracted']
        print(entry, 'rel=', rel, 'in err=', rel in err)
