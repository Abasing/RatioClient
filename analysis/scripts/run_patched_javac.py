import json, os, subprocess, sys, zipfile

WORK = r'D:\Projects\WingClient\analysis\work\stage3'
PATCH = r'D:\Projects\WingClient\analysis\work\javac-patch\classes'
JDK = r'C:\Program Files\Java\jdk1.8.0_202'
JAVA = os.path.join(JDK, 'bin', 'java.exe')
TOOLS = os.path.join(JDK, 'lib', 'tools.jar')
CLS = r'D:\Projects\WingClient\analysis\work\stage3-classes'
EXTRA = r'D:\Projects\WingClient\analysis\work\stage3-extra-classes'
LOG = r'D:\Projects\WingClient\analysis\out\patched_javac.log'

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

os.makedirs(CLS, exist_ok=True)
argfile = os.path.join(WORK, 'sources.txt')
cmd = [JAVA, '-Xmx4g', '-cp', PATCH + ';' + TOOLS, 'com.sun.tools.javac.Main',
       '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn', '-Xmaxerrs', '100000',
       '-XDdev', '-proc:none', '-implicit:none', '-d', CLS, '-cp', ';'.join(cp), '@' + argfile]
print('running', len(cp), 'classpath entries')
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(LOG, 'w', encoding='utf-8').write(out)
print('exit', r.returncode, 'log', LOG, 'chars', len(out))
for l in out.splitlines():
    if 'CHECKFLAGS_DEFAULT' in l:
        print(l)
for l in out.splitlines():
    if ': error:' in l:
        pass
print('error lines', sum(1 for l in out.splitlines() if ': error:' in l))
