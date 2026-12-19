import os

base = r'D:\\Projects\\WingClient'


def main():
    for dp, dn, fn in os.walk(base):
        for f in fn:
            if f == '.gitignore':
                print(os.path.join(dp, f))


if __name__ == '__main__':
    main()
