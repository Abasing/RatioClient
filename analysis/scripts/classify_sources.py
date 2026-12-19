import collections
import os
import re
import sys

ROOT = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'

decl_re = re.compile(r'^(?:public\s+|protected\s+|private\s+|abstract\s+|final\s+|static\s+|strictfp\s+)*'
                     r'(class|interface|enum)\s+([A-Za-z_$][\w$]*)(?:<[^>]*>)?'
                     r'(?:\s+extends\s+([A-Za-z_$][\w.$]*)(?:<[^>]*>)?)?'
                     r'(?:\s+implements\s+([^\{]+))?')
pkg_re = re.compile(r'^package\s+([\w.]+);')

files = []
for dp, dn, fn in os.walk(ROOT):
    for f in fn:
        if f.endswith('.java'):
            files.append(os.path.join(dp, f))

files.sort()
print('java files', len(files))

pkgs = collections.Counter()
kinds = collections.Counter()
supers = collections.Counter()
super_by_pkg = collections.Counter()
first_decl = {}

for p in files:
    rel = os.path.relpath(p, ROOT).replace('\\', '/')
    text = open(p, encoding='utf-8', errors='replace').read()
    pkg = ''
    m = pkg_re.search(text)
    if m:
        pkg = m.group(1)
    pkgs[pkg] += 1
    if rel not in first_decl:
        pass
    kind = None
    sup = None
    for line in text.splitlines():
        line = line.strip()
        if not line or line.startswith('import ') or line.startswith('package ') or line.startswith('@') or line.startswith('//') or line.startswith('/*') or line.startswith('*') or line.startswith('*/'):
            continue
        m = decl_re.match(line)
        if m:
            kind = m.group(1)
            sup = m.group(3)
            break
    kinds[kind] += 1
    if pkg == 'net.badlion.a':
        supers[sup or '(none)'] += 1
    else:
        super_by_pkg[(pkg, sup or '(none)')] += 1

print('\npackages:')
for p, c in pkgs.most_common():
    print('%5d %s' % (c, p or '(default)'))

print('\nkinds:', kinds)

print('\nnet.badlion.a superclass histogram (top 60):')
for s, c in supers.most_common(60):
    print('%4d %s' % (c, s))

print('\nnamed package declarations (non-net.badlion.a, non-default):')
for p in sorted(pkgs):
    if p and p != 'net.badlion.a':
        print('=== package', p, pkgs[p])
