import os, sys, collections
sys.path.insert(0, r'D:\Projects\WingClient\analysis\scripts')
from rename_illegal import tokenize

root = r'D:\Projects\WingClient\analysis\work\stage3'
MODS = {'public', 'protected', 'private', 'static', 'abstract', 'final', 'strictfp', 'native', 'synchronized', 'transient', 'volatile', 'default'}
ALLOWED = {'public', 'abstract', 'final', 'strictfp'}

bad = []
for s in open(os.path.join(root, 'sources.txt'), encoding='utf-8').read().splitlines():
    src = open(s, encoding='utf-8', errors='replace').read()
    toks = [(k, t) for k, t in tokenize(src) if k not in ('ws', 'comment')]
    depth = 0
    i = 0
    in_annotation = False
    while i < len(toks):
        k, t = toks[i]
        if t == '{':
            depth += 1
        elif t == '}':
            depth -= 1
        elif depth == 0 and k == 'id' and t in ('class', 'interface', 'enum'):
            # collect modifiers backwards until ; } { or start
            j = i - 1
            mods = []
            while j >= 0 and toks[j][1] not in (';', '{', '}', ')', '('):
                kk, tt = toks[j]
                if kk == 'id' and tt in MODS:
                    mods.append(tt)
                if tt in ('class', 'interface', 'enum'):
                    # could be `new interface` etc; stop
                    pass
                j -= 1
            illegal = [m for m in mods if m not in ALLOWED]
            if illegal:
                bad.append((s, t, illegal, ' '.join(x[1] for x in toks[max(0, j+1):i+2])))
                break
        i += 1
print('files with illegal top-level modifiers:', len(bad))
for b in bad:
    print(b[0], b[2], '|', b[3][:120])
