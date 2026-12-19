"""Scan the decrypted client payloads for class/field/method names that are Java keywords."""
import struct
import zipfile
import collections

KW = set('''abstract assert boolean break byte case catch char class const continue default do double else enum
extends final finally float for goto if implements import instanceof int interface long native new package private
protected public return short static strictfp super switch synchronized this throw throws transient try void
volatile while true false null _'''.split())

ZIPS = [
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip', 'dat'),
    (r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip', 'bin'),
]


def parse(data):
    """Return (this_class_name, [(kind, name, desc)])."""
    if data[:4] != b'\xca\xfe\xba\xbe':
        return None, []
    pos = 8
    (count,) = struct.unpack_from('>H', data, pos)
    pos += 2
    pool = [None] * count
    i = 1
    while i < count:
        tag = data[pos]
        pos += 1
        if tag == 1:
            (ln,) = struct.unpack_from('>H', data, pos)
            pos += 2
            pool[i] = data[pos:pos + ln].decode('utf-8', 'replace')
            pos += ln
        elif tag in (7, 8, 16, 19, 20):
            pool[i] = ('ref', struct.unpack_from('>H', data, pos)[0])
            pos += 2
        elif tag in (15,):
            pos += 3
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            pos += 4
        elif tag in (5, 6):
            pos += 8
            i += 1
        else:
            raise ValueError('tag %d at %d' % (tag, pos))
        i += 1
    pos += 2  # access flags
    this_class = struct.unpack_from('>H', data, pos)[0]
    pos += 2
    pos += 2  # super
    (ic,) = struct.unpack_from('>H', data, pos)
    pos += 2 + 2 * ic

    def cname(idx):
        e = pool[idx]
        if isinstance(e, tuple):
            return pool[e[1]]
        return e

    members = []
    for kind in ('field', 'method'):
        (n,) = struct.unpack_from('>H', data, pos)
        pos += 2
        for _ in range(n):
            acc, ni, di = struct.unpack_from('>HHH', data, pos)
            pos += 6
            (ac,) = struct.unpack_from('>H', data, pos)
            pos += 2
            for _ in range(ac):
                pos += 2  # attribute_name_index
                (alen,) = struct.unpack_from('>I', data, pos)
                pos += 4 + alen
            members.append((kind, pool[ni], pool[di]))
    return cname(this_class), members


bad_classes = []
bad_members = collections.defaultdict(list)
total = 0
for path, label in ZIPS:
    z = zipfile.ZipFile(path)
    for n in z.namelist():
        if not n.endswith('.class'):
            continue
        total += 1
        try:
            cn, members = parse(z.read(n))
        except Exception as e:
            print('PARSE FAIL', label, n, type(e).__name__, e)
            continue
        if cn is None:
            continue
        parts = cn.split('/')
        if any(p in KW for p in parts):
            bad_classes.append((label, cn))
        for kind, name, desc in members:
            if name in KW:
                bad_members[cn].append((kind, name, desc))

print('classes scanned', total)
print('classes with keyword name segment:', len(bad_classes))
for c in sorted(set(bad_classes)):
    print('  CLASS', c)
print('classes with keyword members:', len(bad_members))
for cn in sorted(bad_members):
    print('  MEMBER', cn, bad_members[cn][:8], '...' if len(bad_members[cn]) > 8 else '')
