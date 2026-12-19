import os

paths = [
    r'D:\\Projects\\WingClient\\analysis\\work\\stage3\\s03431\\aux.java',
    r'D:\\Projects\\WingClient\\analysis\\work\\stage3\\s03435\\aux.java',
    r'D:\\Projects\\WingClient\\analysis\\work\\stage3\\s03437\\aux.java',
]
for p in paths:
    try:
        f = open(p, 'rb')
        print('ok', p)
        f.close()
    except Exception as e:
        print('fail', p, e)
