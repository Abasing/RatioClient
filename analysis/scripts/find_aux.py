import os

base = r'D:\\Projects\\WingClient'


def main():
    for dp, dn, fn in os.walk(base):
        for d in dn:
            if 'aux' in d.lower():
                print('dir', os.path.join(dp, d))
        for f in fn:
            if f.lower() in ('aux.java', 'aux', 'con.java', 'nul.java'):
                print('file', os.path.join(dp, f))


if __name__ == '__main__':
    main()
