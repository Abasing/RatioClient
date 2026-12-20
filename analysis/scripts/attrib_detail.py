import json, collections

data = json.load(open('analysis/out/attribution/attribution.json'))

bl = collections.defaultdict(lambda: {'files': 0, 'code': 0})
mc = collections.defaultdict(lambda: {'files': 0, 'code': 0})
other = collections.defaultdict(lambda: {'files': 0, 'code': 0})
for d in data:
    cat = d['classification']
    pkg = d['package']
    code = d['code_loc']
    if cat == 'Badlion-owned':
        parts = pkg.split('.')
        key = '.'.join(parts[:2]) if len(parts) >= 2 else pkg
        bl[key]['files'] += 1
        bl[key]['code'] += code
    elif cat == 'Minecraft vanilla':
        key = pkg.split('.')[0] if '.' in pkg else pkg
        mc[key]['files'] += 1
        mc[key]['code'] += code
    elif cat == 'Other mod ecosystems':
        parts = pkg.split('.')
        key = '.'.join(parts[:2]) if len(parts) >= 2 else pkg
        other[key]['files'] += 1
        other[key]['code'] += code

print('=== Badlion-owned sub-packages (top 15) ===')
for k, v in sorted(bl.items(), key=lambda x: -x[1]['code'])[:15]:
    print('  %-45s files=%5d codeLOC=%8d' % (k, v['files'], v['code']))

print()
print('=== Minecraft vanilla sub-packages ===')
for k, v in sorted(mc.items(), key=lambda x: -x[1]['code']):
    print('  %-45s files=%5d codeLOC=%8d' % (k, v['files'], v['code']))

print()
print('=== Other mod ecosystems ===')
for k, v in sorted(other.items(), key=lambda x: -x[1]['code']):
    print('  %-45s files=%5d codeLOC=%8d' % (k, v['files'], v['code']))
