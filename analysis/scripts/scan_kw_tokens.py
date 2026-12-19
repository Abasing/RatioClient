import os, sys, collections
sys.path.insert(0, r'D:\Projects\WingClient\analysis\scripts')
from rename_illegal import tokenize

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
hits = collections.Counter()
files = collections.defaultdict(list)
for tree in ('dat-src', 'bin-src'):
    for dp, dn, fn in os.walk(os.path.join(DEC, tree)):
        for f in fn:
            if not f.endswith('.java'):
                continue
            p = os.path.join(dp, f)
            t = open(p, encoding='utf-8', errors='replace').read()
            toks = tokenize(t)
            c_do = sum(1 for k, v in toks if k == 'id' and v == 'do')
            c_if = sum(1 for k, v in toks if k == 'id' and v == 'if')
            c_do_ = sum(1 for k, v in toks if k == 'id' and v in ('_do', 'do_'))
            c_if_ = sum(1 for k, v in toks if k == 'id' and v in ('_if', 'if_'))
            if c_do or c_do_ or c_if_:
                files[f].append((tree, c_do, c_if, c_do_, c_if_))
for f, rows in sorted(files.items()):
    print(f, rows)
print('files with do/_do/_if tokens:', len(files))
