import os, re, shutil, subprocess, sys, json

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work\merged-src'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'

shutil.rmtree(WORK, ignore_errors=True)
os.makedirs(WORK, exist_ok=True)

pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))

cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

files = []
for root in (DAT, BIN):
    for dp, dn, fn in os.walk(root):
        for f in fn:
            if f.endswith('.java'):
                files.append(os.path.join(dp, f))

for p in files:
    rel = os.path.relpath(p, DAT if p.startswith(DAT) else BIN).replace(os.sep, '/')
    dst = os.path.join(WORK, rel)
    os.makedirs(os.path.dirname(dst), exist_ok=True)
    if rel in err:
        base = os.path.basename(rel)[:-5]
        cands = cfr_by_base.get(base + '.java', [])
        if cands:
            text = open(cands[0], encoding='utf-8', errors='replace').read()
        else:
            text = open(p, encoding='utf-8', errors='replace').read()
    else:
        text = open(p, encoding='utf-8', errors='replace').read()
    open(dst, 'w', encoding='utf-8', newline='\n').write(text)

print('merged files', len(files))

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

CLS = r'D:\Projects\WingClient\analysis\work\merged-classes'
os.makedirs(CLS, exist_ok=True)
srcs = []
for dp, dn, fn in os.walk(WORK):
    for f in fn:
        if f.endswith('.java'):
            srcs.append(os.path.join(dp, f))
argfile = os.path.join(WORK, '..', 'sources.txt')
os.makedirs(os.path.dirname(argfile), exist_ok=True)
with open(argfile, 'w', encoding='utf-8') as f:
    for s in srcs:
        f.write(s + '\n')
cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-proc:none', '-implicit:none', '-d', CLS, '-cp', ';'.join(cp), '@' + argfile]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(os.path.join(os.path.dirname(argfile), 'javac.log'), 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit', r.returncode, 'error lines', len(errl))
for l in errl[:250]:
    print(l)
sys.exit(0)
