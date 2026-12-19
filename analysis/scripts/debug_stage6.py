import json, os

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
for it in manifest:
    entry = it['entry']
    if entry in ('net/badlion/a/auX.java', 'net/badlion/a/aux.java'):
        rel = it['extracted']
        print('entry', entry)
        print('rel', rel)
        base = entry.rsplit('/', 1)[-1][:-5]
        print('base', repr(base))
        p = os.path.join(DAT, rel)
        print('dat path exists:', os.path.exists(p))
        if os.path.exists(p):
            t = open(p, encoding='utf-8', errors='replace').read()
            print('text len', len(t))
