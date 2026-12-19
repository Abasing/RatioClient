import json
import os
import re
import sys

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from rename_illegal import tokenize

ROOT = r'D:\Projects\WingClient\analysis\work\stage3'
MAP_PATH = r'D:\Projects\WingClient\analysis\work\stage3-nested-renames.json'

# target binary name, source class chain, new innermost simple name, files referencing target
COLLISIONS = [
    ('net/badlion/a/aGx$a$a', ['aGx', 'a', 'a'], 'aR', ['s01762/aGx.java']),
    ('net/badlion/a/aIL$a$a', ['aIL', 'a', 'a'], 'aR', ['s01830/aIL.java']),
    ('net/badlion/a/aJf$a$a', ['aJf', 'a', 'a'], 'aR', ['s01903/aJf.java']),
    ('net/badlion/a/aKv$a$a', ['aKv', 'a', 'a'], 'aR',
     ['s01972/aKv.java', 's01499/aBz.java', 's05316/I.java']),
    ('net/badlion/a/amy$a$a', ['amy', 'a', 'a'], 'aR', ['s03012/amy.java']),
    ('net/badlion/clientcommon/cef/WinTrustChecker$a$a',
     ['WinTrustChecker', 'a', 'a'], 'aR', ['s05047/WinTrustChecker.java']),
    ('net/badlion/clientcommon/cef/a$a', ['a', 'a'], 'aR', ['s05048/a.java']),
    ('net/badlion/clientcommon/manager/survey/a$a', ['a', 'a'], 'aR',
     ['s05131/a.java', 's04468/pW.java']),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/b$b',
     ['b', 'b'], 'bR',
     ['s05156/b.java', 's03054/ann.java', 's05149/I.java', 's05157/c.java']),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/fishing/c$c',
     ['c', 'c'], 'cR', ['s05164/c.java']),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/manager/o$c$a$a',
     ['o', 'c', 'a', 'a'], 'aR', ['s05185/o.java']),
    ('net/badlion/clientcommon/util/b$b', ['b', 'b'], 'bR',
     ['s05679/b.java', 's03014/an.java']),
]


def parse_declarations(text):
    """Return (class_stack, name_index, name) for every class/interface/enum declaration.

    class_stack is the list of enclosing declared type names (method blocks and
    anonymous blocks are not included).
    """
    toks = tokenize(text)
    # character offset of each token
    offs = []
    pos = 0
    for kind, val in toks:
        offs.append(pos)
        pos += len(val)
    if pos != len(text):
        raise RuntimeError('token offsets do not cover source')

    stack = []  # declared type names for braces, or None for other blocks
    pending = None
    seen_kw = False
    prev_sig = None
    decls = []
    for idx, (kind, val) in enumerate(toks):
        if kind in ('ws', 'comment'):
            continue
        is_class_kw = kind == 'id' and val in ('class', 'interface', 'enum')
        if is_class_kw and not (val == 'class' and prev_sig == '.'):
            seen_kw = True
            pending = '?'
            prev_sig = val
            continue
        if seen_kw and pending == '?':
            if kind == 'id':
                pending = val
                stack_names = [x for x in stack if x]
                decls.append((list(stack_names), idx, val))
            else:
                seen_kw = False
                pending = None
            prev_sig = val
            continue
        if val == '{':
            stack.append(pending if pending not in (None, '?') else None)
            pending = None
            seen_kw = False
        elif val == '}':
            if stack:
                stack.pop()
            pending = None
            seen_kw = False
        elif val == ';':
            pending = None
            seen_kw = False
        prev_sig = val
    return toks, offs, decls


def protected_spans(text):
    spans = []
    pos = 0
    for kind, val in tokenize(text):
        if kind in ('comment', 'str', 'char'):
            spans.append((pos, pos + len(val)))
        pos += len(val)
    return spans


def replace_outside_literals(text, rx, repl):
    spans = protected_spans(text)
    out = []
    last = 0
    count = 0
    for m in rx.finditer(text):
        s, e = m.span()
        if any(s < pe and e > ps for ps, pe in spans):
            continue
        out.append(text[last:s])
        out.append(repl(m))
        last = e
        count += 1
    out.append(text[last:])
    return ''.join(out), count


def main():
    mapping = []
    for binary, chain, new_name, rel_files in COLLISIONS:
        pkg = binary.rsplit('/', 1)[0].replace('/', '.')
        # choose reference pattern:
        # 3+ chain: match the relative chain (also covers fully-qualified suffix)
        # 2-segment direct nested collision: match only fully-qualified name
        if len(chain) >= 3:
            prefix = '.'.join(chain[:-1])
        else:
            prefix = pkg + '.' + chain[0]
        old_inner = chain[-1]
        rx = re.compile(r'(?<![\w$])(?P<prefix>' + re.escape(prefix) + r')\.' + re.escape(old_inner) + r'(?![\w$])')

        # rename declaration and constructor declarations inside its body
        decl_rel = rel_files[0]
        decl_path = os.path.join(ROOT, decl_rel)
        text = open(decl_path, encoding='utf-8', errors='replace').read()
        toks, offs, decls = parse_declarations(text)
        target_stack = chain[:-1]
        matches = [(st, idx, val) for (st, idx, val) in decls if st == target_stack and val == old_inner]
        if len(matches) != 1:
            raise RuntimeError('%s: expected 1 declaration for %s, found %r' % (binary, chain, matches))
        st, idx, val = matches[0]
        rename_indices = [idx]

        # locate class body braces and direct member-level constructors
        open_idx = None
        p = idx + 1
        while p < len(toks):
            if toks[p][1] == '{':
                open_idx = p
                break
            p += 1
        if open_idx is None:
            raise RuntimeError('no class body for ' + binary)
        depth = 0
        close_idx = None
        for p in range(open_idx, len(toks)):
            v = toks[p][1]
            if v == '{':
                depth += 1
            elif v == '}':
                depth -= 1
                if depth == 0:
                    close_idx = p
                    break
        if close_idx is None:
            raise RuntimeError('unclosed class body for ' + binary)

        # significant tokens at direct member depth
        depth = 0
        sig = []
        for p in range(open_idx + 1, close_idx):
            k, v = toks[p]
            if k in ('ws', 'comment'):
                continue
            if v == '{':
                if depth == 0:
                    sig.append((p, v))
                depth += 1
                continue
            if v == '}':
                depth -= 1
                if depth == 0:
                    sig.append((p, v))
                continue
            if depth == 0:
                sig.append((p, v))
        member_mods = {'public', 'private', 'protected', 'static', 'final', 'abstract',
                       'synchronized', 'native', 'strictfp', '{', '}', ';'}
        for j, (p, v) in enumerate(sig):
            if toks[p][0] != 'id' or v != old_inner:
                continue
            if j + 1 >= len(sig) or sig[j + 1][1] != '(':
                continue
            if j == 0 or sig[j - 1][1] not in member_mods:
                continue
            rename_indices.append(p)
        if len(rename_indices) == 0:
            raise RuntimeError('no rename indices for ' + binary)

        # apply in reverse offset order
        for ti in sorted(rename_indices, key=lambda x: offs[x], reverse=True):
            start = offs[ti]
            end = start + len(toks[ti][1])
            text = text[:start] + new_name + text[end:]
        open(decl_path, 'w', encoding='utf-8', newline='').write(text)

        # replace references in all referencing files
        total_refs = 0
        per_file = {}
        for rel in rel_files:
            path = os.path.join(ROOT, rel)
            t = open(path, encoding='utf-8', errors='replace').read()
            t, n = replace_outside_literals(t, rx, lambda m: m.group('prefix') + '.' + new_name)
            if n:
                open(path, 'w', encoding='utf-8', newline='').write(t)
                per_file[rel] = n
                total_refs += n
        mapping.append({
            'binary': binary,
            'chain': chain,
            'old_inner': old_inner,
            'new_inner': new_name,
            'source_file': decl_rel,
            'ref_files': per_file,
            'ref_count': total_refs,
        })
        print('%s -> %s (%s), refs %d %r' % (binary, new_name, ','.join(chain), total_refs, per_file))

    with open(MAP_PATH, 'w', encoding='utf-8') as f:
        json.dump(mapping, f, indent=2)
    print('wrote', MAP_PATH)


if __name__ == '__main__':
    main()
