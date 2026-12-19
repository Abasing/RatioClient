import struct, zipfile

src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
start = src.index('def parse(data):')
end = src.index('bad_classes = []')
body = src[start:end]
# instrument: replace the ic read with a print
body = body.replace("    (ic,) = struct.unpack_from('>H', data, pos)",
                    "    print('DBG pool_end', pos)\n    (ic,) = struct.unpack_from('>H', data, pos)")
ns = {'struct': struct, 'print': print}
exec(body, ns)
parse = ns['parse']

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
try:
    print(parse(z.read('b$8.class'))[0])
except Exception as e:
    print('FAIL', e)
