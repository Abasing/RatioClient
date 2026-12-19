import struct, zipfile, traceback

src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
# take only the function definition
start = src.index('def parse(data):')
end = src.index("bad_classes = []")
ns = {'struct': struct}
exec(src[start:end], ns)
parse = ns['parse']

z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip')
for n in ['b$8.class', 'b$9.class', 'com/mlomb/freetypejni/Bitmap.class', 'net/badlion/a/A.class']:
    try:
        cn, members = parse(z.read(n))
        print(n, '->', cn, 'members', len(members))
    except Exception as e:
        print(n, 'FAIL', e)
        traceback.print_exc()
