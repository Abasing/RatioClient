import os

base = r'D:\\Projects\\WingClient'
RESERVED = {'aux', 'con', 'prn', 'nul', 'com1', 'com2', 'com3', 'com4', 'com5', 'com6', 'com7', 'com8', 'com9',
            'lpt1', 'lpt2', 'lpt3', 'lpt4', 'lpt5', 'lpt6', 'lpt7', 'lpt8', 'lpt9'}


def main():
    bad = []
    for dp, dn, fn in os.walk(base):
        for d in dn:
            if d in RESERVED:
                bad.append(('dir', os.path.join(dp, d)))
        for f in fn:
            if f in RESERVED:
                bad.append(('file', os.path.join(dp, f)))
    print('reserved entries:', len(bad))
    for b in bad[:50]:
        print(b)


if __name__ == '__main__':
    main()
