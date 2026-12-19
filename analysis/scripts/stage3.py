import json, os, re, shutil, sys

sys.path.insert(0, r'D:\Projects\WingClient\analysis\scripts')
from rename_illegal import rename_source

DEC = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = r'D:\Projects\WingClient\analysis\out\cfr-fallback-combined'
WORK = r'D:\Projects\WingClient\analysis\work\stage3'
RESERVED = {'con', 'prn', 'aux', 'nul', 'com1', 'com2', 'com3', 'com4', 'com5', 'com6', 'com7', 'com8', 'com9',
            'lpt1', 'lpt2', 'lpt3', 'lpt4', 'lpt5', 'lpt6', 'lpt7', 'lpt8', 'lpt9'}
shutil.rmtree(WORK, ignore_errors=True)
shutil.rmtree(WORK + '-classes', ignore_errors=True)
os.makedirs(WORK, exist_ok=True)

pc = open(r'D:\Projects\WingClient\analysis\out\decompiled\pc-dat-src.txt', 'rb').read().decode('utf-16')
err = set()
for l in pc.splitlines():
    m = re.search(r'(\S+\.java)', l)
    if m and m.group(1).startswith(DAT):
        err.add(m.group(1)[len(DAT) + 1:].replace('\\', '/'))

cfr_by_base = {}
for dp, dn, fn in os.walk(CFRROOT):
    for f in fn:
        if f.endswith('.java'):
            cfr_by_base.setdefault(f, []).append(os.path.join(dp, f))

manifest = json.load(open(os.path.join(DAT, '_manifest.json'), encoding='utf-8'))
items = []  # (base, text, origin)
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    if rel in err:
        cands = cfr_by_base.get(base + '.java', [])
        if not cands:
            print('SKIP no-cfr', entry)
            continue
        if base in ('Yl', 'YC'):
            print('SKIP bytecode-fallback', entry)
            continue
        want_pkg = entry.rsplit('/', 1)[0].replace('/', '.') if '/' in entry else ''
        chosen = None
        for cp in cands:
            head = open(cp, encoding='utf-8', errors='replace').read()
            m = re.search(r'^package\s+([\w.]+);', head, re.M)
            got = m.group(1) if m else ''
            if got == want_pkg:
                chosen = cp
                break
        if chosen is None:
            print('SKIP ambiguous-cfr', entry, [os.path.relpath(c, CFRROOT) for c in cands])
            continue
        items.append((base, open(chosen, encoding='utf-8', errors='replace').read(), 'cfr'))
    else:
        items.append((base, open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read(), 'dat'))

dat_keys = set()
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    parts = entry.split('/')
    dat_keys.add(('.'.join(parts[:-1]), parts[-1][:-5]))

# Bin classes that also exist in dat-src are duplicates; dat-src wins.
bin_skipped = 0
for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if not f.endswith('.java'):
            continue
        p = os.path.join(dp, f)
        rel = os.path.relpath(p, BIN).replace(os.sep, '/')
        parts = rel.split('/')
        key = ('.'.join(parts[:-1]), parts[-1][:-5])
        if key in dat_keys:
            bin_skipped += 1
            continue
        items.append((os.path.basename(f)[:-5], open(p, encoding='utf-8', errors='replace').read(), 'bin'))
print('bin-src duplicates skipped', bin_skipped)

print('items', len(items))

from rename_illegal import tokenize as _tokenize

decl_re = re.compile(r'\b(?:class|interface|enum)\s+([A-Za-z_$][A-Za-z0-9_$]*)')
TOP_MODS = re.compile(r'(?m)^((?:(?:public|protected|private|static|final|abstract|strictfp)\s+)*)(?=(?:class|interface|enum|@interface)\b)')

def fix_top_level_modifiers(text):
    def repl(m):
        mods = [w for w in m.group(1).split() if w not in ('static', 'private', 'protected')]
        return (' '.join(mods) + ' ') if mods else ''
    return TOP_MODS.sub(repl, text)

def declared_name(text):
    stripped = ''.join(t for k, t in _tokenize(text) if k not in ('comment', 'str', 'char'))
    m = decl_re.search(stripped)
    return m.group(1) if m else None

PKG_RE = re.compile(r'(?m)^(\s*package\s+[A-Za-z_][\w.]*\s*;)')
IMPORT_RE = re.compile(r'(?m)^(\s*import\s+(?:static\s+)?)([A-Za-z_$][\w$]*)(?=\s*(?:\.|;))')

def load_relocated_names():
    import zipfile
    names = set()
    z = zipfile.ZipFile(r'D:\Projects\WingClient\analysis\work\mc-relocated\mc-1.8.9-relocated.jar')
    for n in z.namelist():
        if n.startswith('mc/') and n.endswith('.class'):
            simple = n[3:-6]
            names.add(simple.split('$', 1)[0])
    for base, text, origin in items:
        if not PKG_RE.search(text):
            names.add(base.split('$', 1)[0])
    return names

RELOCATED_NAMES = load_relocated_names()

def relocate_default_package(text):
    m = PKG_RE.search(text)
    if m:
        text = text[:m.end()] + '\nimport mc.*;' + text[m.end():]
    else:
        text = 'package mc;\n' + text

    def repl(im):
        if im.group(2) in RELOCATED_NAMES and im.group(2) != 'mc':
            return im.group(1) + 'mc.' + im.group(2)
        return im.group(0)

    return IMPORT_RE.sub(repl, text)

paths = []
renamed_total = 0
renamed_files = []
name_changes = 0
for i, (base, text, origin) in enumerate(items, 1):
    text = fix_top_level_modifiers(text)
    new_text, ch = rename_source(text)
    new_text = relocate_default_package(new_text)
    renamed_total += ch
    if ch:
        renamed_files.append((base, origin, ch))
    d = os.path.join(WORK, 's%05d' % i)
    os.makedirs(d, exist_ok=True)
    dn = declared_name(new_text)
    fname = (dn if dn else base) + '.java'
    if dn and dn != base:
        name_changes += 1
    p = os.path.join(d, fname)
    wrote = None
    try:
        if fname[:-5].lower() in RESERVED:
            raise OSError('reserved')
        with open(p, 'w', encoding='utf-8', newline='\n') as fh:
            fh.write(new_text)
        wrote = p
    except OSError:
        ext = '\\\\?\\' + p
        with open(ext, 'w', encoding='utf-8', newline='\n') as fh:
            fh.write(new_text)
        wrote = ext
    if not os.path.exists('\\\\?\\' + p if wrote.startswith('\\\\?\\') else wrote):
        print('FAIL WRITE', p)
    paths.append(wrote)

print('staged', len(paths), 'renames', renamed_total, 'files renamed', len(renamed_files), 'type name changes', name_changes)
for r in renamed_files[:60]:
    print('  REN', r)

with open(os.path.join(WORK, 'sources.txt'), 'w', encoding='utf-8') as fh:
    for p in paths:
        fh.write(p + '\n')
print('sources.txt written')
