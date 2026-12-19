import os

base = r'D:\\Projects\\WingClient'
bad = []
count = 0
for dp, dn, fn in os.walk(base):
    for f in fn:
        p = os.path.join(dp, f)
        count += 1
        try:
            with open(p, 'rb') as fh:
                fh.read(1)
        except Exception:
            bad.append(p)
print('total files', count)
print('unreadable files', len(bad))
for b in bad[:100]:
    print(b)
