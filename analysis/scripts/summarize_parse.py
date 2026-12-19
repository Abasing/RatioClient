import json
import os
import sys

path = sys.argv[1]
raw = open(path, 'rb').read()
if raw[:2] in (b'\xff\xfe', b'\xfe\xff'):
    txt = raw.decode('utf-16')
elif b'\x00' in raw[:100]:
    txt = raw.decode('utf-16-le')
else:
    txt = raw.decode('utf-8', errors='replace')
lines = txt.splitlines()
root = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
trees = {}
for l in lines:
    if l.startswith('ERROR_FILE'):
        parts = l.split(None, 2)
        if len(parts) < 3:
            continue
        c = int(parts[1])
        p = parts[2].strip()
        rel = None
        for t in ('dat-src', 'bin-src', 'mc-src-sanitized', 'mc-src'):
            marker = '\\' + t + '\\'
            if marker in p:
                rel = (t, p.split(marker, 1)[1].replace('\\', '/'))
                break
        if rel is None:
            rel = ('?', p)
        trees.setdefault(rel[0], []).append((rel[1], c))
for t, v in trees.items():
    print(t, 'error_files', len(v), 'errors', sum(c for _, c in v))
print('summary:', [l for l in lines if l.startswith('files=')])
if '--dat-detail' in sys.argv:
    m = json.load(open(root + r'\dat-src\_manifest.json', encoding='utf-8'))
    mp = {it['extracted']: it['entry'] for it in m}
    for rel, c in trees.get('dat-src', []):
        print('%4d %-52s -> %s' % (c, rel, mp.get(rel, '?')))
if '--errors' in sys.argv:
    for l in lines:
        if not l.startswith('ERROR_FILE') and not l.startswith('files=') and l.strip():
            print(l)
