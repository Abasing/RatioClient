import re
pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'dat-src\\([^:]+\.java)', l)
    if m:
        err.add(m.group(1).replace('\\', '/'))
print('auX rel in err:', 'net/badlion/a/au^X.java' in err)
print('aux rel in err:', 'net/badlion/a/_aux.java' in err)
print('I rel in err:', 'net/badlion/a/^I.java' in err)
for e in sorted(err):
    if 'au' in e or 'aux' in e:
        print('err entry:', repr(e))
