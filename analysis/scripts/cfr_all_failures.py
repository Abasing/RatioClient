import os
import re
import subprocess
import zipfile

ROOT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
ZIP = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
WORK = r'D:\Projects\WingClient\analysis\out\cfr-fallback'
JDK = r'C:\Users\Zamin\wing-ghidra-re\jdk25\jdk-25.0.5.1\bin\java.exe'
CFR = r'C:\Users\Zamin\wing-ghidra-re\tools\cfr-0.152.jar'

import json
manifest = json.load(open(os.path.join(ROOT, '_manifest.json'), encoding='utf-8'))
ext2src = {it['extracted']: it['entry'] for it in manifest}

raw = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-all.txt', 'rb').read().decode('utf-16')
rel_files = []
seen = set()
for l in raw.splitlines():
    mm = re.match(r'^(.*?\.java):(\d+): ', l)
    if not mm:
        continue
    rel = os.path.relpath(mm.group(1), ROOT).replace(os.sep, '/')
    if rel in seen:
        continue
    seen.add(rel)
    src = ext2src.get(rel, rel)
    rel_files.append((rel, src))

print('error files', len(rel_files))
z = zipfile.ZipFile(ZIP)
zip_names = set(z.namelist())
outdir = os.path.join(WORK, 'out')
clsdir = os.path.join(WORK, 'classes')
for rel, src in rel_files:
    class_entry = src[:-5] + '.class'
    if class_entry not in zip_names:
        print('MISSING CLASS', rel, class_entry)
        continue
    dst = os.path.join(clsdir, class_entry)
    os.makedirs(os.path.dirname(dst), exist_ok=True)
    with open(dst, 'wb') as f:
        f.write(z.read(class_entry))
    r = subprocess.run([JDK, '-jar', CFR, dst, '--renameillegalidents', 'true',
                        '--outputdir', outdir, '--silent', 'true'],
                       capture_output=True, text=True)
    if r.returncode != 0 or r.stderr.strip():
        print('CFR', class_entry, r.returncode, r.stderr.strip()[:300])
