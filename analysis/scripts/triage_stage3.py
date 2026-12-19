import collections, os, re

LOG = r'D:\Projects\WingClient\analysis\work\stage3\javac.log'
root = r'D:\Projects\WingClient\analysis\work\stage3'

lines = open(LOG, encoding='utf-8', errors='replace').read().splitlines()
errs = []
i = 0
while i < len(lines):
    m = re.match(r'^(.+?):(\d+): error: (.*)$', lines[i])
    if m:
        f, ln, msg = m.group(1), int(m.group(2)), m.group(3)
        detail = []
        j = i + 1
        while j < len(lines) and not re.match(r'^.+?:\d+: (error|warning):', lines[j]):
            if lines[j].strip().startswith('Note:') or lines[j].strip() == '':
                break
            detail.append(lines[j].strip())
            j += 1
        errs.append((f, ln, msg, detail))
        i = j
    else:
        i += 1

print('parsed errors', len(errs))


def pkg_of(text):
    m = re.search(r'^package\s+([\w.]+);', text, re.M)
    return m.group(1) if m else ''


ftext = {}
def get_text(f):
    if f not in ftext:
        try:
            ftext[f] = open(f, encoding='utf-8', errors='replace').read()
        except OSError:
            ftext[f] = ''
    return ftext[f]


by_pkg = collections.Counter()
for f, ln, msg, detail in errs:
    by_pkg[pkg_of(get_text(f)[:500])] += 1
print('\n== errors by package ==')
for p, c in by_pkg.most_common(25):
    print(c, p)

msgs = collections.Counter(m for _, _, m, _ in errs)
print('\n== messages ==')
for m, c in msgs.most_common(25):
    print(c, m)

print('\n== missing packages ==')
missing = collections.Counter()
for f, ln, msg, detail in errs:
    mm = re.match(r'package ([\w.]+) does not exist', msg)
    if mm:
        missing[mm.group(1)] += 1
for p, c in missing.most_common(40):
    print(c, p)

print('\n== duplicate/self-name class errors ==')
dups = [e for e in errs if 'is already defined' in e[2]]
print(len(dups))
for f, ln, msg, detail in dups[:40]:
    print(os.path.basename(f), ln, msg, '|', (detail[0] if detail else '')[:80])

print('\n== errors in clientcommon/util files ==')
for f, ln, msg, detail in errs:
    txt = get_text(f)[:500]
    if 'package net.badlion.clientcommon.util;' in txt:
        print(os.path.basename(f), ln, msg)
