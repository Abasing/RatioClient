import json
import os
import re
import shutil
import subprocess
import zipfile

ROOT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
ZIP = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
WORK = r'D:\Projects\WingClient\analysis\out\cfr-fallback-single'
JDK = r'C:\Users\Zamin\wing-ghidra-re\jdk25\jdk-25.0.5.1\bin\java.exe'
CFR = r'C:\Users\Zamin\wing-ghidra-re\tools\cfr-0.152.jar'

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
    rel_files.append((rel, ext2src.get(rel, rel)))

if os.path.exists(WORK):
    shutil.rmtree(WORK)
z = zipfile.ZipFile(ZIP)
for i, (rel, src) in enumerate(rel_files):
    class_entry = src[:-5] + '.class'
    if class_entry not in z.namelist():
        print('MISSING CLASS', rel, class_entry)
        continue
    clsdir = os.path.join(WORK, 'classes', str(i))
    outdir = os.path.join(WORK, 'out', str(i))
    os.makedirs(clsdir, exist_ok=True)
    os.makedirs(outdir, exist_ok=True)
    dst = os.path.join(clsdir, os.path.basename(class_entry))
    with open(dst, 'wb') as f:
        f.write(z.read(class_entry))
    r = subprocess.run([JDK, '-jar', CFR, dst, '--renameillegalidents', 'true',
                        '--outputdir', outdir, '--silent', 'true'],
                       capture_output=True, text=True)
    outs = []
    for dp, dn, fn in os.walk(outdir):
        for f in fn:
            if f.endswith('.java'):
                outs.append(os.path.join(dp, f))
    print(i, rel, '->', len(outs), 'files', ('STDERR ' + r.stderr.strip()[:120]) if r.stderr.strip() else '')
