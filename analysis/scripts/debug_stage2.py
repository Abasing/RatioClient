import json, os

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
for it in manifest:
    entry = it['entry']
    if entry in ('net/badlion/a/auX.java', 'net/badlion/a/aux.java'):
        rel = it['extracted']
        print(entry, 'rel=', rel)
        p = os.path.join(DAT, rel)
        print('  exists:', os.path.exists(p))
        if os.path.exists(p):
            print('  size:', os.path.getsize(p))
