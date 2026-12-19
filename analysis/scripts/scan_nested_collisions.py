import os, sys, json
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from rename_illegal import tokenize, ID

root = r'D:\Projects\WingClient\analysis\work\stage3'
sources = open(os.path.join(root, 'sources.txt'), encoding='utf-8').read().splitlines()

findings = []
for s in sources:
    text = open(s, encoding='utf-8', errors='replace').read()
    toks = tokenize(text)
    stack = []  # class names or None for non-class blocks
    pending = None  # class/interface/enum pending '{'
    seen_type_kw = False
    in_annotation = False
    for idx, (kind, val) in enumerate(toks):
        if kind == 'id' and val in ('class', 'interface', 'enum'):
            if val == 'interface' and idx > 0 and toks[idx - 1][1] == '@':
                pass  # @interface is an annotation type declaration; still a class
            seen_type_kw = True
            pending = '?'
            continue
        if seen_type_kw and pending == '?':
            if kind == 'id':
                pending = val
                encl = [x for x in stack if x]
                if val in encl:
                    findings.append((s, val, encl, idx))
            elif val in ('{', ';', '(', '<'):
                seen_type_kw = False
                pending = None
            continue
        if val == '{':
            stack.append(pending if pending not in (None, '?') else None)
            pending = None
            seen_type_kw = False
        elif val == '}':
            if stack:
                stack.pop()
            pending = None
            seen_type_kw = False
        elif val == ';':
            pending = None
            seen_type_kw = False

print('findings', len(findings))
for s, name, encl, pos in findings:
    print(s, 'class', name, 'enclosing', encl)
