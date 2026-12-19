import json, os, shutil

DAT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
STAGE = r'D:\Projects\WingClient\analysis\work\stage-mini'
shutil.rmtree(STAGE, ignore_errors=True)
os.makedirs(STAGE, exist_ok=True)
manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
for it in manifest:
    entry = it['entry']
    if entry in ('net/badlion/a/auX.java', 'net/badlion/a/aux.java'):
        rel = it['extracted']
        base = entry.rsplit('/', 1)[-1][:-5]
        text = open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read()
        stage = os.path.join(STAGE, base + '.java')
        open(stage, 'w', encoding='utf-8', newline='\n').write(text)
        print('wrote', stage, os.path.exists(stage))
