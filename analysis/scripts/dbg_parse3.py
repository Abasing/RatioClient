src = open(r'D:\Projects\WingClient\analysis\scripts\scan_keyword_names.py', encoding='utf-8').read()
start = src.index('def parse(data):')
end = src.index('bad_classes = []')
print(src[start:end])
