import os

p = r'D:\\Projects\\WingClient\\analysis\\work\\aux-test\\aux.java'
try:
    f = open(p, 'rb')
    print('open ok', f.read(20))
except Exception as e:
    print('open failed', e)
print('path repr', repr(p))
print('listdir', os.listdir(os.path.dirname(p)))
