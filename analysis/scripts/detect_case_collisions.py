import os
import collections

base = r'D:\\Projects\\WingClient'
basep = base + '\\'


def rel(p):
    s = p
    if s.startswith(basep):
        s = s[len(basep):]
    return s.replace('\\', '/')


def main():
    seen = {}
    collisions = collections.defaultdict(list)
    for dp, dn, fn in os.walk(base):
        for f in fn:
            p = os.path.join(dp, f)
            try:
                sz = os.path.getsize(p)
            except Exception:
                continue
            r = rel(p)
            low = r.lower()
            if low in seen:
                collisions[low].append((seen[low], r))
            else:
                seen[low] = r
    print('case-insensitive collisions:')
    for k, v in collisions.items():
        print(k)
        for a, b in v:
            print('   ', a, '==', b)


if __name__ == '__main__':
    main()
