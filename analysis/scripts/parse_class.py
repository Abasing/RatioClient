import zipfile, struct

dat = zipfile.ZipFile(r'analysis/out/client/BLClient-1.8.9.decrypted.zip')
b = dat.read('net/badlion/a/ek.class')

def parse(b):
    if b[:4] != b'\xca\xfe\xba\xbe':
        return 'bad magic'
    minor, major = struct.unpack_from('>HH', b, 4)
    cp_count = struct.unpack_from('>H', b, 8)[0]
    o = 10
    # walk constant pool
    i = 1
    while i < cp_count:
        tag = b[o]; o += 1
        if tag == 1:
            ln = struct.unpack_from('>H', b, o)[0]; o += 2 + ln
        elif tag in (7, 8, 16, 19, 20):
            o += 2
        elif tag == 15:
            o += 3
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            o += 4
        elif tag in (5, 6):
            o += 8; i += 1
        else:
            return f'unknown tag {tag} at offset {o-1}, i={i}'
        i += 1
    return ('pool_end_offset', o, 'file_size', len(b), 'trailing', len(b) - o, 'minor', minor, 'major', major)

print(parse(b))
