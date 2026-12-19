import os, subprocess, sys, json

DEC = r'D:\Projects\WingClient\analysis\out\decompiled/client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
WORK = r'D:\Projects\WingClient\analysis\work\javac-direct'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
CLS = os.path.join(WORK, 'classes')
os.makedirs(CLS, exist_ok=True)

files = []
for root in (DAT, BIN):
    for dp, dn, fn in os.walk(root):
        for f in fn:
            if f.endswith('.java'):
                files.append(os.path.join(dp, f))
print('files', len(files))

# classpath (same as trial_build)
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

# jetbrains annotations stub classes dir from previous run
stub = r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes'
if os.path.isdir(stub):
    cp.append(stub)

argfile = os.path.join(WORK, 'sources.txt')
os.makedirs(WORK, exist_ok=True)
with open(argfile, 'w', encoding='utf-8') as f:
    for s in files:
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
