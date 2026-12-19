import struct
import zipfile
import sys

sys.path.insert(0, r'D:\Projects\WingClient\analysis\scripts')
import importlib.util

spec = importlib.util.spec_from_file_location('scan', r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py')

# instead of importing (module runs at import), replicate with debug
data = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip').read('b$8.class')
print('len', len(data), data[:4])

pos = 8
(count,) = struct.unpack_from('>H', data, pos)
pos += 2
print('count', count)
i = 1
while i < count:
    tag = data[pos]
    pos += 1
    if tag == 1:
        (ln,) = struct.unpack_from('>H', data, pos)
        pos += 2 + ln
    elif tag in (7, 8, 16, 19, 20):
        pos += 2
    elif tag in (15,):
        pos += 3
    elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
        pos += 4
    elif tag in (5, 6):
        pos += 8
        i += 1
    else:
        print('BADTAG', tag, 'at', pos)
        break
    i += 1
print('pool end', pos, 'i', i)
print('access', struct.unpack_from('>H', data, pos)[0])
pos += 2
tc = struct.unpack_from('>H', data, pos)[0]
pos += 2
print('this', tc)
pos += 2
ic = struct.unpack_from('>H', data, pos)[0]
pos += 2
print('ic', ic)
pos += 2 * ic
nf = struct.unpack_from('>H', data, pos)[0]
print('fields', nf, 'at', pos)
