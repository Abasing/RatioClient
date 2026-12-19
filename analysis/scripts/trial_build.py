import json, os, re, shutil, subprocess, sys

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work\javac-trial2'
STAGE = os.path.join(WORK, 'src')
CLS = os.path.join(WORK, 'classes')
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'

shutil.rmtree(WORK, ignore_errors=True)
os.makedirs(STAGE, exist_ok=True)

# 1. dat error files (from parse log)
pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))

# 2. CFR file lookup by basename
cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))

items_map = {}  # base -> text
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
    if base not in items_map:
        items_map[base] = text
items = list(items_map.items())

# bin sources
for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if not f.endswith('.java'):
            continue
        base = os.path.basename(f)[:-5]
        text = open(os.path.join(dp, f), encoding='utf-8', errors='replace').read()
        items.append((base, text))

print('items', len(items))

# stage: one dir per item
sources = []
for i, (base, text) in enumerate(items, 1):
    d = os.path.join(STAGE, 's%05d' % i)
    os.makedirs(d, exist_ok=True)
    p = os.path.join(d, base + '.java')
    open(p, 'w', encoding='utf-8', newline='\n').write(text)
    sources.append(p)

missing = [s for s in sources if not os.path.isfile(s)]
for s in missing:
    print('MISSING', s)

# classpath
lib = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries'
d = json.load(open(r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions/BLClient/PRODUCTION4/1.8.9/BLClient.json', encoding='utf-8'))
cp = []
seen = set()


def add(p):
    if p and os.path.exists(p) and p not in seen:
        seen.add(p)
        cp.append(p)


for l in d['libraries']:
    art = l.get('downloads', {}).get('artifact')
    if art and art.get('path'):
        p = os.path.join(lib, *art['path'].split('/'))
        add(p)
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\1.8.9\1.8.9.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcef-api\jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100\jcef-api-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100-signed.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcefmaven\jcefmaven-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100.jar')

# jetbrains annotations stub
stub_src = os.path.join(WORK, 'stubs')
os.makedirs(os.path.join(stub_src, 'org/jetbrains/annotations'), exist_ok=True)
open(os.path.join(stub_src, 'org/jetbrains/annotations/Nullable.java'), 'w').write('package org.jetbrains.annotations; public @interface Nullable { }\n')
open(os.path.join(stub_src, 'org/jetbrains/annotations/NotNull.java'), 'w').write('package org.jetbrains.annotations; public @interface NotNull { }\n')
stub_cls = os.path.join(WORK, 'stub-classes')
os.makedirs(stub_cls, exist_ok=True)
subprocess.run([JDK8, '-d', stub_cls,
                os.path.join(stub_src, 'org/jetbrains/annotations/Nullable.java'),
                os.path.join(stub_src, 'org/jetbrains/annotations/NotNull.java')], check=True)
cp.append(stub_cls)

os.makedirs(CLS, exist_ok=True)
argfile = os.path.join(WORK, 'sources.txt')
with open(argfile, 'w', encoding='utf-8') as f:
    for s in sources:
        f.write(s + '\n')
cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-proc:none', '-implicit:none', '-d', CLS, '-cp', ';'.join(cp), '@' + argfile]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(os.path.join(WORK, 'javac.log'), 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit', r.returncode, 'error lines', len(errl))
for l in errl[:200]:
    print(l)
sys.exit(0)
