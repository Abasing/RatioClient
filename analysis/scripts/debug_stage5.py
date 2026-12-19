import json, os

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
for it in manifest:
    entry = it['entry']
    if entry in ('net/badlion/a/auX.java', 'net/badlion/a/aux.java'):
        print('found', repr(entry), 'endswith', entry.endswith('.java'))
        rel = it['extracted']
        print('rel', repr(rel))
        if not entry.endswith('.java'):
            print('SKIP1')
            continue
        print('not skipped')
        break
