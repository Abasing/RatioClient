import json, os, subprocess, sys, zipfile

WORK = r'D:\Projects\WingClient\analysis\work\stage3'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
CLS = r'D:\Projects\WingClient\analysis\work\stage3-classes'
EXTRA = r'D:\Projects\WingClient\analysis\work\stage3-extra-classes'

lib = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries'
cp = []
seen = set()


def add(p):
    if p and os.path.exists(p) and p not in seen:
        seen.add(p)
        cp.append(p)


for ver in (r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\1.8.9\1.8.9.json',
            r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.json'):
    d = json.load(open(ver, encoding='utf-8'))
    for l in d.get('libraries', []):
        art = l.get('downloads', {}).get('artifact')
        if art and art.get('path'):
            add(os.path.join(lib, *art['path'].split('/')))
add(r'D:\Projects\WingClient\analysis\work\mc-relocated\mc-1.8.9-relocated.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcef-api\jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100\jcef-api-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100-signed.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcefmaven\jcefmaven-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100.jar')
for rel in (
    'com/github/ben-manes/caffeine/caffeine/2.8.8/caffeine-2.8.8.jar',
    'org/joml/joml-jdk8/1.9.25/joml-jdk8-1.9.25.jar',
    'net/jpountz/lz4/lz4-java/1.7.1/lz4-java-1.7.1.jar',
    'org/ow2/asm/asm-all/5.0.3/asm-all-5.0.3.jar',
    'net/minecraft/launchwrapper/1.7/launchwrapper-1.7.jar',
    'net/badlion/odinwrapper/0.1.2/odinwrapper-0.1.2.jar',
):
    add(os.path.join(lib, *rel.split('/')))

# extract bytecode-fallback classes (Yl, YC) into a class dir
os.makedirs(EXTRA, exist_ok=True)
z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
for name in ('net/badlion/a/Yl.class', 'net/badlion/a/YC.class'):
    dest = os.path.join(EXTRA, name.replace('/', os.sep))
    os.makedirs(os.path.dirname(dest), exist_ok=True)
    open(dest, 'wb').write(z.read(name))
cp.append(EXTRA)

stub = r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes'
if os.path.isdir(stub):
    cp.append(stub)

print('classpath entries', len(cp))
print('missing cp', [p for p in cp if not os.path.exists(p)])

os.makedirs(CLS, exist_ok=True)
argfile = os.path.join(WORK, 'sources.txt')
cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn', '-Xmaxerrs', '100000',
       '-proc:none', '-implicit:none', '-d', CLS, '-cp', ';'.join(cp), '@' + argfile]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(os.path.join(WORK, 'javac.log'), 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit', r.returncode, 'error lines', len(errl))
for l in errl[:60]:
    print(l)
