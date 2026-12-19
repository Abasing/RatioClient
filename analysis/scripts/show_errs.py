import re
import sys

path = sys.argv[1] if len(sys.argv) > 1 else r'D:\Projects\WingClient\analysis\out\patched_javac.log'
needle = sys.argv[2] if len(sys.argv) > 2 else 'non-static variable'
limit = int(sys.argv[3]) if len(sys.argv) > 3 else 10
lines = open(path, encoding='utf-8', errors='replace').read().splitlines()
shown = 0
for i, l in enumerate(lines):
    if ': error:' in l and needle in l:
        print(l)
        j = i + 1
        while j < len(lines) and lines[j].startswith('  '):
            print(lines[j])
            j += 1
        shown += 1
        if shown >= limit:
            break
print('shown', shown)
