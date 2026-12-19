import os, sys, re
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from rename_illegal import tokenize, ID

root = r'D:\Projects\WingClient\analysis\work\stage3'
files = [
 r's01393\a.java', r's01762\aGx.java', r's01830\aIL.java', r's01903\aJf.java',
 r's01972\aKv.java', r's03012\amy.java', r's03240\arN.java', r's05047\WinTrustChecker.java',
 r's05131\a.java', r's05156\b.java', r's05164\c.java', r's05185\o.java',
 r's05276\l.java', r's05280\p.java', r's05679\b.java']
for f in files:
    p = os.path.join(root, f)
    text = open(p, encoding='utf-8', errors='replace').read()
    toks = tokenize(text)
    # reconstruct with offsets by walking tokens
    offs = []
    i = 0
    for k, v in toks:
        offs.append(i)
        i += len(v)
    stack = []
    pending = None
    seen = False
    print('=====', f, 'lines', text.count('\n') + 1)
    for idx, (kind, val) in enumerate(toks):
        if kind == 'id' and val in ('class', 'interface', 'enum'):
            seen = True
            pending = '?'
            continue
        if seen and pending == '?':
            if kind == 'id':
                pending = val
                encl = [x for x in stack if x]
                if val in encl:
                    pos = offs[idx]
                    line = text.count('\n', 0, pos) + 1
                    lines = text.splitlines()
                    print('  match class %s at line %d, encl=%s, scope_depth=%d' % (val, line, encl, len(stack)))
                    for ln in range(max(1, line - 2), min(len(lines), line + 1) + 1):
                        print('   ', ln, lines[ln - 1][:150])
            elif val in ('{', ';', '(', '<'):
                seen = False
                pending = None
            continue
        if val == '{':
            stack.append(pending if pending not in (None, '?') else None)
            pending = None
            seen = False
        elif val == '}':
            if stack:
                stack.pop()
            pending = None
            seen = False
        elif val == ';':
            pending = None
            seen = False
