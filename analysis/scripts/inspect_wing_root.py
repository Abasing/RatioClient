import os

base = r'D:\\Projects\\WingClient'
RESERVED = {'aux', 'con', 'prn', 'nul', 'com1', 'com2', 'com3', 'com4', 'com5', 'com6', 'com7', 'com8', 'com9',
            'lpt1', 'lpt2', 'lpt3', 'lpt4', 'lpt5', 'lpt6', 'lpt7', 'lpt8', 'lpt9'}


def rel(p):
    b = base + '\\'
    s = p
    if s.startswith(b):
        s = s[len(b):]
    return s.replace('\\', '/')


def main():
    files = []
    total = 0
    big = []
    for dp, dn, fn in os.walk(base):
        dn[:] = [d for d in dn if d != '.git' and d not in RESERVED]
        for f in fn:
            p = os.path.join(dp, f)
            if f in RESERVED:
                continue
            try:
                sz = os.path.getsize(p)
            except Exception:
                continue
            r = rel(p)
            files.append(r)
            total += sz
            if sz > 500000:
                big.append((sz, r))
    print('total files', len(files))
    print('total bytes', total)
    print('big files:')
    for sz, r in sorted(big, reverse=True)[:60]:
        print(sz, r)
    print('top-level:')
    for e in sorted(os.listdir(base)):
        p = os.path.join(base, e)
        print(' ', e, 'dir' if os.path.isdir(p) else 'file')


if __name__ == '__main__':
    main()
