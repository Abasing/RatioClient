import os

paths = [
    r'D:\\Projects\\WingClient\\analysis\\work\\aux-test',
    r'D:\\Projects\\WingClient\\analysis\\work\\aux-test\\aux.java',
    r'D:\\Projects\\WingClient\\analysis\\work\\stage3\\s03431\\aux.java',
]
for p in paths:
    print(p, 'exists=', os.path.exists(p), 'isfile=', os.path.isfile(p), 'islink=', os.path.islink(p))


def main():
    pass


if __name__ == '__main__':
    for p in paths:
        print(p, os.path.exists(p), os.path.isfile(p), os.path.islink(p))
