import os
import sys

root = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9\dat-src'
fails = {
    'h^X.java': [162, 165, 167, 174, 180],
    'c^D.java': [8, 15, 18, 24],
    'bln.java': [181, 182, 183, 184],
    'an^N.java': [24, 30],
    'aw^R.java': [4, 7],
    'a^K.java': [50],
    'a^P^R.java': [38],
    'dl.java': [9, 14],
    'dn.java': [70, 71],
    'do.java': [9, 13, 19, 21],
    'd^E.java': [672],
    'bgu.java': [27],
}
for name, lines in fails.items():
    matches = []
    for dp, dn, fn in os.walk(root):
        if name in fn:
            matches.append(os.path.join(dp, name))
    for p in matches:
        print('=====', name, p)
        src = open(p, encoding='utf-8').read().splitlines()
        for ln in lines:
            text = src[ln - 1] if ln <= len(src) else '<eof>'
            print('%d: %s' % (ln, text))
