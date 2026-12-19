import os, json, subprocess, sys, shutil

WORK = r'D:\Projects\WingClient\analysis\work\stage3'
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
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
CP = ';'.join(cp)

ALL = open(os.path.join(WORK, 'sources.txt'), encoding='utf-8').read().splitlines()
TMP = r'D:\Projects\WingClient\analysis\work\stage3\bisect'
shutil.rmtree(TMP, ignore_errors=True)
os.makedirs(TMP, exist_ok=True)


def crashes(files, tag='x'):
    af = os.path.join(TMP, 'args_%s.txt' % tag)
    with open(af, 'w', encoding='utf-8') as fh:
        fh.write('\n'.join(files) + '\n')
    outdir = os.path.join(TMP, 'cls')
    os.makedirs(outdir, exist_ok=True)
    cmd = [JDK8, '-J-Xmx4g', '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
           '-Xmaxerrs', '100000', '-XDdev', '-proc:none', '-implicit:none',
           '-d', outdir, '-cp', CP, '@' + af]
    r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
    out = r.stdout + r.stderr
    return ('AssertionError' in out) or ('An exception has occurred' in out), out


if __name__ == '__main__':
    lo, hi = 0, len(ALL)
    # verify full crashes
    c, _ = crashes(ALL, 'full')
    print('full crashes', c, flush=True)
    while hi - lo > 1:
        mid = (lo + hi) // 2
        c, out = crashes(ALL[lo:mid], 'p%d_%d' % (lo, mid))
        print('range', lo, mid, 'crashes', c, flush=True)
        if c:
            hi = mid
        else:
            lo = mid
    print('culprit index', lo, ALL[lo])
    # verify single file crashes
    c, out = crashes([ALL[lo]], 'single')
    print('single crashes', c)
    if c:
        print(out[:4000])
