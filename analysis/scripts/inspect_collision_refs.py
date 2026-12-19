import os, re, sys

root = r'D:\Projects\WingClient\analysis\work\stage3'
sources = open(os.path.join(root, 'sources.txt'), encoding='utf-8').read().splitlines()

# Collisions: binary name, chain of simple names
collisions = [
    ('net/badlion/a/aGx$a$a', ['aGx', 'a', 'a'], r's01762\aGx.java'),
    ('net/badlion/a/aIL$a$a', ['aIL', 'a', 'a'], r's01830\aIL.java'),
    ('net/badlion/a/aJf$a$a', ['aJf', 'a', 'a'], r's01903\aJf.java'),
    ('net/badlion/a/aKv$a$a', ['aKv', 'a', 'a'], r's01972\aKv.java'),
    ('net/badlion/a/amy$a$a', ['amy', 'a', 'a'], r's03012\amy.java'),
    ('net/badlion/clientcommon/cef/WinTrustChecker$a$a', ['WinTrustChecker', 'a', 'a'], r's05047\WinTrustChecker.java'),
    ('net/badlion/clientcommon/cef/a$a', ['a', 'a'], r's05048\a.java'),
    ('net/badlion/clientcommon/manager/survey/a$a', ['a', 'a'], r's05131\a.java'),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/b$b', ['b', 'b'], r's05156\b.java'),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/fishing/c$c', ['c', 'c'], r's05164\c.java'),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/o$c$a$a', ['o', 'c', 'a', 'a'], r's05185\o.java'),
    ('net/badlion/clientcommon/util/b$b', ['b', 'b'], r's05679\b.java'),
]

decl_re = re.compile(r'(?<![\w.$])(class|interface|enum)\s+(\w+)')
for binary, chain, rel in collisions:
    p = os.path.join(root, rel)
    print('=' * 100)
    print('COLLISION', binary, 'chain', chain, 'file', rel, 'exists', os.path.exists(p))
    if not os.path.exists(p):
        continue
    lines = open(p, encoding='utf-8', errors='replace').read().splitlines()
    for i, l in enumerate(lines, 1):
        if decl_re.search(l):
            print('  DECL %4d: %s' % (i, l.strip()[:160]))
    # cross-file qualified references
    pkg = binary.rsplit('/', 1)[0].replace('/', '.')
    tail = '.'.join(chain[-2:])
    pats = []
    # full simple chain with outer names at least last 2 or 3 segments
    if len(chain) >= 3:
        pats.append(r'\b' + re.escape('.'.join(chain)) + r'\b')
        pats.append(r'\b' + re.escape('.'.join(chain[1:])) + r'\b')
    else:
        pats.append(r'\b' + re.escape(chain[0] + '.' + chain[1]) + r'\b')
    pats.append(re.escape(pkg + '.' + '.'.join(chain)))
    pats.append(r'import\s+(?:static\s+)?' + re.escape(pkg + '.' + '.'.join(chain)) + r'\s*;')
    rx = re.compile('|'.join(pats))
    hits = []
    for s in sources:
        t = open(s, encoding='utf-8', errors='replace').read()
        for m in rx.finditer(t):
            ln = t.count('\n', 0, m.start()) + 1
            line = t.splitlines()[ln - 1].strip()
            hits.append((os.path.basename(os.path.dirname(s)) + '/' + os.path.basename(s), ln, m.group(0), line[:170]))
    print('  qualified-pattern hits:', len(hits))
    for h in hits[:80]:
        print('   ', h)
