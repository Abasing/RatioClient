import struct, zipfile

src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
start = src.index('def parse(data):')
end = src.index('bad_classes = []')
body = src[start:end]
body = body.replace("        tag = data[pos]",
                    "        tag = data[pos]\n        print('ITER', i, tag, pos)")
ns = {'struct': struct}
exec(body, ns)
parse = ns['parse']

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
try:
    parse(z.read('b$8.class'))
except Exception as e:
    print('FAIL', e)
