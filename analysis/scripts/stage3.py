import collections
import json
import os
import re
import shutil
import struct
import sys
import zipfile

sys.path.insert(0, r'D:\Projects\WingClient\analysis\scripts')
from rename_illegal import rename_source, tokenize as _tokenize

ROOT = r'D:\Projects\WingClient'
DEC = os.path.join(ROOT, r'analysis\out\decompiled\client-1.8.9')
DAT = os.path.join(DEC, 'dat-src')
BIN = os.path.join(DEC, 'bin-src')
CFRROOT = os.path.join(ROOT, r'analysis\out\cfr-fallback-combined')
WORK = os.path.join(ROOT, r'analysis\work\stage3')
DAT_CLASSES = os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9.decrypted.zip')
BIN_CLASSES = os.path.join(ROOT, r'analysis\out\client\BLClient-1.8.9-bin.decrypted.zip')

RESERVED = {'con', 'prn', 'aux', 'nul', 'com1', 'com2', 'com3', 'com4', 'com5', 'com6', 'com7', 'com8', 'com9',
            'lpt1', 'lpt2', 'lpt3', 'lpt4', 'lpt5', 'lpt6', 'lpt7', 'lpt8', 'lpt9'}
shutil.rmtree(WORK, ignore_errors=True)
shutil.rmtree(WORK + '-classes', ignore_errors=True)
os.makedirs(WORK, exist_ok=True)


def parse_cp_refs(b):
    """Return the set of referenced class internal names (arrays normalized)."""
    if b[:4] != b'\xca\xfe\xba\xbe':
        return set()
    cnt = struct.unpack_from('>H', b, 8)[0]
    i = 1
    o = 10
    cp = [None] * cnt
    utf = {}
    while i < cnt:
        t = b[o]
        o += 1
        if t == 1:
            l = struct.unpack_from('>H', b, o)[0]
            s = b[o + 2:o + 2 + l].decode('utf-8', 'replace')
            cp[i] = (t, s)
            utf[i] = s
            o += 2 + l
        elif t in (7, 8, 16, 19, 20):
            cp[i] = (t, struct.unpack_from('>H', b, o)[0])
            o += 2
        elif t == 15:
            cp[i] = (t, b[o], struct.unpack_from('>H', b, o + 1)[0])
            o += 3
        elif t in (3, 4, 9, 10, 11, 12, 17, 18):
            cp[i] = (t, struct.unpack_from('>I', b, o)[0])
            o += 4
        elif t in (5, 6):
            cp[i] = (t, struct.unpack_from('>Q', b, o)[0])
            o += 8
            i += 1
        else:
            break
        i += 1
    refs = set()
    for x in cp:
        if not x or x[0] != 7:
            continue
        s = utf.get(x[1])
        if not s:
            continue
        while s.startswith('['):
            s = s[1:]
        if s.startswith('L') and s.endswith(';'):
            s = s[1:-1]
        elif len(s) == 1 and s in 'ZBCSIJFD':
            continue
        if s and not s.startswith('['):
            refs.add(s)
    return refs


# Load bytecode class metadata (union, dat wins) plus relocated jar classes.
class_bytes = {}
for zpath in (DAT_CLASSES, BIN_CLASSES):
    z = zipfile.ZipFile(zpath)
    for n in z.namelist():
        if n.endswith('.class'):
            key = n[:-6]
            if key not in class_bytes:
                class_bytes[key] = z.read(n)
multi_pkgs = collections.defaultdict(set)
for _name in class_bytes:
    if '/' in _name:
        p, b = _name.rsplit('/', 1)
        multi_pkgs[p].add(b)
class_refs = {name: parse_cp_refs(data) for name, data in class_bytes.items()}

# Jar default-package classes (mc-real.jar holds the unrelocated jar-only classes).
JAR_REAL = os.path.join(DEC, 'mc-real.jar')
default_binary_names = {n for n in class_bytes if '/' not in n}
if os.path.isfile(JAR_REAL):
    zj = zipfile.ZipFile(JAR_REAL)
    for n in zj.namelist():
        if n.endswith('.class'):
            rest = n[:-6]
            if '/' not in rest:
                default_binary_names.add(rest)
default_top_names = {n.split('$', 1)[0] for n in default_binary_names}
print('bytecode classes', len(class_bytes), 'default binary', len(default_binary_names), 'default top', len(default_top_names))

pc = open(os.path.join(ROOT, r'analysis\out\decompiled\pc-dat-src.txt'), 'rb').read().decode('utf-16')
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
items = []  # (base, text, origin, internal_name)
dat_entries = set()
for it in manifest:
    entry = it['entry']
    if not entry.endswith('.java'):
        continue
    dat_entries.add(entry[:-5])
    rel = it['extracted']
    base = entry.rsplit('/', 1)[-1][:-5]
    internal = entry[:-5]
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
        items.append((base, open(chosen, encoding='utf-8', errors='replace').read(), 'cfr', internal))
    else:
        items.append((base, open(os.path.join(DAT, rel), encoding='utf-8', errors='replace').read(), 'dat', internal))

# Bin classes that also exist in dat-src are duplicates; dat-src wins.
bin_manifest = json.load(open(os.path.join(BIN, '_manifest.json'), encoding='utf-8'))
bin_ext2entry = {it['extracted']: it['entry'] for it in bin_manifest}
bin_skipped = 0
for dp, dn, fn in os.walk(BIN):
    for f in fn:
        if not f.endswith('.java'):
            continue
        p = os.path.join(dp, f)
        rel = os.path.relpath(p, BIN).replace(os.sep, '/')
        entry = bin_ext2entry.get(rel)
        internal = (entry[:-5] if entry else rel[:-5])
        if entry is None and internal in dat_entries:
            bin_skipped += 1
            continue
        if internal in dat_entries:
            bin_skipped += 1
            continue
        items.append((os.path.basename(f)[:-5], open(p, encoding='utf-8', errors='replace').read(), 'bin', internal))
print('bin-src duplicates skipped', bin_skipped)
print('items', len(items))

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


PKG_RE = re.compile(r'(?m)^(\s*package\s+([A-Za-z_][\w.]*)\s*;)')


def add_relocation_imports(text, internal):
    """Relocate default-package classes into package mc without shadowing."""
    # Rewrite imports of nested types of default-package classes (e.g. adp.a -> mc.adp.a).
    import_re = re.compile(r'(?m)^(\s*import\s+(?:static\s+)?)([A-Za-z_$][\w$]*(?:\s*\.\s*[\w$]+)*)(\s*(?:\.\s*\*)?\s*;)')

    def repl_imp(im):
        static = 'static' in im.group(1)
        name = re.sub(r'\s+', '', im.group(2))
        segs = name.split('.')
        first = segs[0]
        if first == 'mc' or first not in default_top_names:
            return im.group(0)
        if len(segs) == 1:
            if first in default_binary_names and not static:
                return im.group(1) + 'mc.' + name + im.group(3)
            return im.group(0)
        nested = first + ''.join('$' + s for s in segs[1:])
        if nested in default_binary_names:
            return im.group(1) + 'mc.' + name + im.group(3)
        return im.group(0)

    text = import_re.sub(repl_imp, text)
    m = PKG_RE.search(text)
    pkg = m.group(2) if m else ''
    explicit = []
    if pkg and internal in class_refs:
        same_pkg = multi_pkgs.get(pkg.replace('.', '/'), set())
        for r in sorted(class_refs[internal]):
            if '/' in r or r.startswith('['):
                continue
            top = r.split('$', 1)[0]
            if top in default_top_names and top in same_pkg and top not in explicit:
                explicit.append(top)
    if not pkg:
        text = 'package mc;\n' + text
        return text
    imports = ['import mc.*;'] + ['import mc.%s;' % r for r in explicit]
    block = '\n' + '\n'.join(imports) + '\n'
    return text[:m.end()] + block + text[m.end():]


paths = []
staged_manifest = []
renamed_total = 0
renamed_files = []
name_changes = 0
for i, (base, text, origin, internal) in enumerate(items, 1):
    text = fix_top_level_modifiers(text)
    new_text, ch = rename_source(text)
    new_text = add_relocation_imports(new_text, internal)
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
    paths.append(wrote)
    staged_manifest.append({
        'internal': internal,
        'origin': origin,
        'declared': dn,
        'path': p,
        'base': base,
    })

print('staged', len(paths), 'renames', renamed_total, 'files renamed', len(renamed_files), 'type name changes', name_changes)
with open(os.path.join(WORK, 'sources.txt'), 'w', encoding='utf-8') as fh:
    for p in paths:
        fh.write(p + '\n')
with open(os.path.join(WORK, 'stage_manifest.json'), 'w', encoding='utf-8') as fh:
    json.dump(staged_manifest, fh, indent=1)
print('sources.txt written')
