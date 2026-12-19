import os, re

root = r'D:\Projects\WingClient\analysis\work\stage3'
sources = open(os.path.join(root, 'sources.txt'), encoding='utf-8').read().splitlines()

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

for binary, chain, rel in collisions:
    pkg = binary.rsplit('/', 1)[0].replace('/', '.')
    fqn = pkg + '.' + '.'.join(chain)
    print('=' * 90)
    print('COLLISION', fqn, 'file', rel)
    # patterns
    pats = [re.escape(fqn)]
    if len(chain) >= 3:
        pats.append(r'(?<![\w.$])' + re.escape('.'.join(chain)) + r'(?![\w$])')
    # references in all sources
    rx = re.compile('|'.join(pats))
    hits = []
    for s in sources:
        t = open(s, encoding='utf-8', errors='replace').read()
        if fqn in t or (len(chain) >= 3 and '.'.join(chain) in t):
            for m in rx.finditer(t):
                ln = t.count('\n', 0, m.start()) + 1
                line = t.splitlines()[ln - 1].strip()
                hits.append((os.path.basename(os.path.dirname(s)) + '/' + os.path.basename(s), ln, m.group(0), line[:200]))
    print('  exact/qualified hits:', len(hits))
    for h in hits:
        print('   ', h)
    # within declaring file, print lines with nested class name tokens near relevant declarations or references
    pp = os.path.join(root, rel)
    lines = open(pp, encoding='utf-8', errors='replace').read().splitlines()
    print('  -- declaring file lines with likely type refs / decls --')
    # print all declaration lines and lines containing chain suffix or package.outer
    decl_re = re.compile(r'(?<![\w.$])(class|interface|enum)\s+(\w+)')
    for i, l in enumerate(lines, 1):
        if decl_re.search(l):
            print('   DECL %4d: %s' % (i, l.strip()[:200]))
