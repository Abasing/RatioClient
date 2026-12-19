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
add(r'D:\Projects\WingClient\analysis\work\stage3-extra-classes')
add(r'D:\Projects\WingClient\analysis\work\javac-trial\stub-classes')
CP = ';'.join(cp)

ALL = open(os.path.join(WORK, 'sources.txt'), encoding='utf-8').read().splitlines()
TMP = r'D:\Projects\WingClient\analysis\work\stage3\bisect2'
shutil.rmtree(TMP, ignore_errors=True)
os.makedirs(TMP, exist_ok=True)
cnt = [0]


def enter_crash(files):
    cnt[0] += 1
    tag = 'r%d' % cnt[0]
    af = os.path.join(TMP, tag + '.txt')
    open(af, 'w', encoding='utf-8').write('\n'.join(files) + '\n')
    outdir = os.path.join(TMP, 'cls')
    os.makedirs(outdir, exist_ok=True)
    logf = os.path.join(TMP, tag + '.log')
    with open(logf, 'wb') as lf:
        subprocess.run([JDK8, '-J-Xmx4g', '-encoding', 'UTF-8', '-source', '8', '-target', '8',
                        '-nowarn', '-Xmaxerrs', '100000', '-XDdev', '-proc:none', '-implicit:none',
                        '-d', outdir, '-cp', CP, '@' + af],
                       stdout=lf, stderr=subprocess.STDOUT)
    t = open(logf, 'rb').read().decode('utf-8', 'replace')
    has = ('Check.checkFlags' in t) and ('Enter.visitClassDef' in t)
    if has:
        shutil.copy(logf, os.path.join(TMP, 'crash_%s.log' % tag))
    try:
        os.remove(logf)
    except OSError:
        pass
    return has, t


if __name__ == '__main__':
    lo, hi = 0, len(ALL)
    c, _ = enter_crash(ALL)
    print('full enter crash', c, flush=True)
    while hi - lo > 1:
        mid = (lo + hi) // 2
        c, t = enter_crash(ALL[lo:mid])
        print('range', lo, mid, 'enter_crash', c, 'other_crash', ('AssertionError' in t), flush=True)
        if c:
            hi = mid
        else:
            lo = mid
    print('culprit index', lo, ALL[lo])
    c, t = enter_crash([ALL[lo]])
    print('single enter crash', c)
    # print last part of single output
    print('\n'.join(t.splitlines()[-45:]))
