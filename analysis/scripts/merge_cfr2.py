import json, os, re, shutil, subprocess, sys

DEC = r'D:\Projects\WingClient\analysis\out\decompiled/client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out/cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work/merged2'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'

shutil.rmtree(WORK, ignore_errors=True)
os.makedirs(WORK, exist_ok=True)

# 1. err set from parse log (lines: <path>:LINE: message)
pc = open(r'D:\Projects\WingClient\analysis\out/decompiled/pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.match(r'^(.*?):(\d+): ', l)
    if m:
        path = m.group(1)
        if path.startswith(DAT):
            rel = path[len(DAT) + 1:].replace('\\', '/')
            err.add(rel)

# 2. CFR files by basename
cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))

merged = {}  # base -> text
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    if rel in err:
        cands = cfr_by_base.get(base + '.java', [])
        if not cands:
            continue  # Yl, YC: no CFR output
        text = open(cands[0], encoding='utf-8', errors='replace').read()
    else:
        text = open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read()
    if base not in merged:
        merged[base] = text

print('merged bases', len(merged))

# also bin sources
for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if not f.endswith('.java'):
            continue
        base = os.path.basename(f)[:-5]
        if base not in merged:
            merged[base] = open(os.path.join(dp, f), encoding='utf-8', errors='replace').read()

# write merged files
srcs = []
for base, text in merged.items():
    p = os.path.join(WORK, base + '.java')
    open(p, 'w', encoding='utf-8', newline='\n').write(text)
    srcs.append(p)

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
stub = r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes'
if os.path.isdir(stub):
    cp.append(stub)

CLS = r'D:\Projects\WingClient\analysis\work\merged2-classes'
os.makedirs(CLS, exist_ok=True)
argfile = os.path.join(WORK, 'sources.txt')
with open(argfile, 'w', encoding='utf-8') as f:
    for s in srcs:
        f.write(s + '\n')
cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-proc:none', '-implicit:none', '-d', CLS, '-cp', ';'.join(cp), '@' + argfile]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(os.path.join(WORK, 'javac.log'), 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit', r.returncode, 'error lines', len(errl))
for l in errl[:250]:
    print(l)
sys.exit(0)
