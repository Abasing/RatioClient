import os
import re

base = r'D:\\Projects\\WingClient'


def main():
    zw = os.path.join(base, '.zwork')
    hits = []
    total = 0
    n = 0
    for dp, dn, fn in os.walk(zw):
        for f in fn:
            p = os.path.join(dp, f)
            try:
                data = open(p, 'rb').read()
            except Exception:
                continue
            n += 1
            total += len(data)
            if re.search(rb'ghp_|github_pat_|token|password', data, re.I):
                hits.append(p)
    print('files', n, 'bytes', total)
    print('potential credential files', len(hits))
    for h in hits[:20]:
        print(h)


if __name__ == '__main__':
    main()
