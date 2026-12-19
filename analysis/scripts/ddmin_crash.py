import os, json, subprocess, sys, shutil, time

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
add(r'D:\Projects\WingClient\analysis\work\stage3-extra-classes')
add(r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes')
CP = ';'.join(cp)

ALL = open(os.path.join(WORK, 'sources.txt'), encoding='utf-8').read().splitlines()
TMP = r'D:\Projects\WingClient\analysis\work\stage3\ddmin'
shutil.rmtree(TMP, ignore_errors=True)
os.makedirs(TMP, exist_ok=True)
runs = [0]


def crashes(files):
    runs[0] += 1
    tag = 'r%d' % runs[0]
    af = os.path.join(TMP, tag + '.txt')
    with open(af, 'w', encoding='utf-8') as fh:
        fh.write('\n'.join(files) + '\n')
    outdir = os.path.join(TMP, 'cls')
    os.makedirs(outdir, exist_ok=True)
    logf = os.path.join(TMP, tag + '.log')
    with open(logf, 'wb') as lf:
        subprocess.run([JDK8, '-J-Xmx4g', '-encoding', 'UTF-8', '-source', '8', '-target', '8',
                        '-nowarn', '-Xmaxerrs', '100000', '-XDdev', '-proc:none', '-implicit:none',
                        '-d', outdir, '-cp', CP, '@' + af],
                       stdout=lf, stderr=subprocess.STDOUT)
    t = open(logf, 'rb').read().decode('utf-8', 'replace')
    has = ('AssertionError' in t) or ('An exception has occurred' in t)
    errs = t.count(': error:')
    try:
        os.remove(logf)
    except OSError:
        pass
    return has, errs


def ddmin(files):
    n = 2
    while len(files) >= 2:
        chunk = max(1, len(files) // n)
        reduced = False
        for i in range(0, len(files), chunk):
            comp = files[:i] + files[i + chunk:]
            if not comp:
                continue
            t0 = time.time()
            c, errs = crashes(comp)
            print('  try len=%d (remove %d..%d) crashes=%s errs=%d %.1fs' % (
                len(comp), i, min(i + chunk, len(files)), c, errs, time.time() - t0), flush=True)
            if c:
                files = comp
                n = max(n - 1, 2)
                reduced = True
                break
        if not reduced:
            if n >= len(files):
                break
            n = min(len(files), n * 2)
    return files


base = ALL[0:400]
c, errs = crashes(base)
print('base crashes', c, errs, flush=True)
res = ddmin(base)
print('minimal set size', len(res))
for f in res:
    print(' ', f)
