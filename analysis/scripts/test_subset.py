import os, subprocess, json

WORK = r'D:\Projects\WingClient\analysis\work\stage3'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
OUT = r'D:\Projects\WingClient\analysis\work\stage3\sub-classes'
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
add(r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes')
add(r'D:\Projects\WingClient\analysis\work\stage3-extra-classes')

os.makedirs(OUT, exist_ok=True)
files = [l for l in open(r'D:\Projects\WingClient\analysis\out\tmp_subset.txt', encoding='utf-8').read().splitlines() if l.strip()]
print('files', len(files))
print('first', files[0], 'last', files[-1], 'has aJf', any('aJf' in f for f in files))
argfile = r'D:\Projects\WingClient\analysis\out\tmp_subset2.txt'
open(argfile, 'w', encoding='utf-8').write('\n'.join(files) + '\n')
cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn', '-Xmaxerrs', '100000',
       '-proc:none', '-implicit:none', '-d', OUT, '-cp', ';'.join(cp), '@' + argfile]
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
open(r'D:\Projects\WingClient\analysis\out\tmp_subset_javac.log', 'w', encoding='utf-8').write(out)
print('rc', r.returncode, 'log lines', len(out.splitlines()))
errs = [l for l in out.splitlines() if ': error:' in l]
print('errs', len(errs))
for l in errs[:25]:
    print(l)
print('...tail')
for l in out.splitlines()[-20:]:
    print(l)
print('compiled classes count', sum(len(f) for _, _, f in os.walk(OUT)))
