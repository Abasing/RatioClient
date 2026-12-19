import struct, zipfile

src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
start = src.index('def parse(data):')
end = src.index('bad_classes = []')
body = src[start:end]
body = body.replace("    pos += 2 + 2 * ic",
                    "    print('IC', ic, 'at', pos)\n    pos += 2 + 2 * ic\n    print('AFTER IC pos', pos)")
body = body.replace("        (n,) = struct.unpack_from('>H', data, pos)",
                    "        (n,) = struct.unpack_from('>H', data, pos)\n        print('COUNT', kind, n, 'at', pos)")
ns = {'struct': struct}
exec(body, ns)
parse = ns['parse']

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
try:
    parse(z.read('b$8.class'))
except Exception as e:
    print('FAIL', e)
