import struct, zipfile

data = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip').read('b$8.class')

def trace(data, label):
    pos = 8
    (count,) = struct.unpack_from('>H', data, pos)
    pos += 2
    i = 1
    out = []
    while i < count:
        start = pos
        tag = data[pos]
        pos += 1
        if tag == 1:
            (ln,) = struct.unpack_from('>H', data, pos)
            pos += 2
            pos += ln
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
            out.append(('BADTAG', tag, start))
            break
        out.append((i, tag, start, pos))
        i += 1
    print(label, 'count', count, 'end', pos, 'iters', len(out))
    return out

a = trace(data, 'plain')
print(a[-5:])
