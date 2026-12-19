import re
import collections
import sys

path = sys.argv[1] if len(sys.argv) > 1 else r'D:\Projects\WingClient\analysis\out\patched_javac.log'
t = open(path, encoding='utf-8', errors='replace').read().splitlines()
errs = [l for l in t if ': error:' in l]
print('lines', len(t), 'errs', len(errs))
msgs = collections.Counter()
for l in errs:
    m = re.search(r': error: (.*)', l)
    msg = m.group(1) if m else l
    msg = re.sub(r'net\.badlion\.[\w.$]+', 'PKG', msg)
    msg = re.sub(r'\b[A-Za-z_$][\w$]*\b', lambda mm: mm.group(0), msg)
    msgs[msg] += 1
for k, v in msgs.most_common(40):
    print(v, k[:180])
print('--- first 60 errors')
for l in errs[:60]:
    print(l[:220])
