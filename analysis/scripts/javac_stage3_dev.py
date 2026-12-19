import os, json, subprocess

WORK = r'D:\Projects\WingClient\analysis\work\stage3'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
CLS = WORK + r'\dev-classes'
os.makedirs(CLS, exist_ok=True)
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
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\1.8.9\1.8.9.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\optifine\OptiFine\1.8.9_HD_U_M5\OptiFine-1.8.9_HD_U_M5.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcef-api\jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100\jcef-api-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100-signed.jar')
add(r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\me\friwi\jcefmaven\jcefmaven-jcef-3583e1f%2Bcef-127.3.1%2Bg6cbb30e%2Bchromium-127.0.6533.100.jar')
add(r'D:\Projects\WingClient\analysis\work\stage3-extra-classes')
add(r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes')

cmd = [JDK8, '-J-Xmx4g', '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-Xmaxerrs', '100000', '-XDdev', '-proc:none', '-implicit:none',
       '-d', CLS, '-cp', ';'.join(cp), '@' + os.path.join(WORK, 'sources.txt')]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(r'D:\Projects\WingClient\analysis\out\stage3_dev.log', 'w', encoding='utf-8').write(out)
print('rc', r.returncode, 'lines', len(out.splitlines()), 'errors', out.count(': error:'))
lines = out.splitlines()
print('\n'.join(lines[-60:]))
