import struct, zipfile

src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
start = src.index('def parse(data):')
end = src.index('bad_classes = []')
body = src[start:end]
body = body.replace("            pool[i] = data[pos:pos + ln].decode('utf-8', 'replace')",
                    "            print('TAG1', i, 'ln', ln, 'pos', pos, repr(data[pos:pos+ln])[:40])\n            pool[i] = data[pos:pos + ln].decode('utf-8', 'replace')")
ns = {'struct': struct}
exec(body, ns)
parse = ns['parse']

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
try:
    parse(z.read('b$8.class'))
except Exception as e:
    print('FAIL', e)
