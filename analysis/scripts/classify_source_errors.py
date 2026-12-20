#!/usr/bin/env python3
"""Phase 2.2 — Classify the 3,014 non-compiling sources by error cause.

Reads javac.log, categorizes each error into:
  A. synthetic_field      - this$N, bHW, DB, ea, etc. (decompiler-generated)
  B. primitive_deref      - float/int/boolean/double cannot be dereferenced
  C. missing_class        - referenced class not in source set
  D. missing_var          - referenced field not declared
  E. missing_method       - referenced method not declared
  F. private_access       - accessing private member
  G. static_context       - non-static from static context
  H. override_mismatch    - method does not override
  I. type_erasure         - Object cannot be converted to X
  J. ambiguous_ref        - case-collision ambiguous reference
  K. constructor_mismatch - constructor cannot be applied
  L. other

Also identifies priority failing classes (entry points, core systems, rendering,
networking, configuration) for potential source recovery.

Read-only on javac.log. Writes analysis/out/verification/source_recovery_classification.json
"""
import collections
import json
import os
import re

LOG = 'analysis/work/stage3/javac.log'
OUT = 'analysis/out/verification/source_recovery_classification.json'

# Priority keywords: classes that are entry points / core systems / rendering /
# networking / configuration / feature registration.
PRIORITY_HINTS = (
    'Launch', 'Wrapper', 'Tweaker', 'EncryptionHooks', 'GLTweaker', 'db',
    'Client', 'Main', 'Config', 'Render', 'Network', 'Packet', 'Session',
    'Auth', 'Login', 'Profile', 'Mod', 'Module', 'HUD', 'Cosmetic', 'Emote',
    'Settings', 'Keybind', 'Update', 'Download', 'Jar', 'ClassLoader',
    'Hook', 'Transformer', 'Redirect', 'Buffer', 'Texture', 'Shader',
    'Event', 'Listener', 'Dispatcher', 'Manager', 'Registry', 'Factory',
)


def classify(msg, detail):
    if msg == 'cannot find symbol':
        sym = ''
        loc = ''
        for x in detail:
            if x.startswith('symbol:'):
                sym = x[7:].strip()
            elif x.startswith('location:'):
                loc = x[9:].strip()
        if sym.startswith('class ') or sym.startswith('interface '):
            return 'missing_class'
        if sym.startswith('variable '):
            v = sym.split()[-1]
            if v.startswith('this$'):
                return 'synthetic_field'
            return 'missing_var'
        if sym.startswith('method '):
            return 'missing_method'
        return 'missing_other'
    if 'cannot be dereferenced' in msg:
        return 'primitive_deref'
    if 'private access' in msg:
        return 'private_access'
    if 'cannot be referenced from a static context' in msg:
        return 'static_context'
    if 'does not override' in msg:
        return 'override_mismatch'
    if 'cannot be converted' in msg:
        return 'type_erasure'
    if 'is ambiguous' in msg:
        return 'ambiguous_ref'
    if 'cannot be applied to given types' in msg:
        return 'constructor_mismatch'
    if 'incompatible types' in msg:
        return 'type_mismatch'
    if 'illegal start of type' in msg:
        return 'syntax_artifact'
    if 'bad return type' in msg:
        return 'type_mismatch'
    if 'unexpected type' in msg:
        return 'type_mismatch'
    if 'bad operand types' in msg:
        return 'type_mismatch'
    if 'constructor' in msg and 'in class' in msg:
        return 'constructor_mismatch'
    return 'other:' + msg.split(';')[0][:40]


def is_priority(path):
    base = os.path.basename(path)
    for h in PRIORITY_HINTS:
        if h.lower() in base.lower():
            return True
    # Also check package path for core system indicators
    pl = path.lower()
    for h in ('launch', 'wrapper', 'client.', 'config', 'render', 'network',
              'packet', 'auth', 'login', 'mod', 'hud', 'cosmetic', 'emote',
              'setting', 'update', 'jar', 'hook', 'transformer', 'event',
              'manager', 'registry'):
        if '/' + h + '/' in pl or '\\' + h + '\\' in pl:
            return True
    return False


def main():
    os.makedirs(os.path.dirname(OUT), exist_ok=True)

    log = open(LOG, encoding='utf-8', errors='replace').read().splitlines()
    errs = []
    i = 0
    while i < len(log):
        m = re.match(r'^(.+?):(\d+): error: (.*)$', log[i])
        if m:
            d = []
            j = i + 1
            while j < len(log) and not re.match(r'^.+?:\d+: (error|warning):', log[j]):
                if log[j].strip().startswith('Note:') or log[j].strip() == '':
                    break
                d.append(log[j].strip())
                j += 1
            errs.append((m.group(1), int(m.group(2)), m.group(3), d))
            i = j
        else:
            i += 1

    byfile = collections.defaultdict(list)
    for f, ln, msg, d in errs:
        byfile[f].append((ln, msg, d))

    file_cats = {}
    for f, elist in byfile.items():
        cats = collections.Counter(classify(msg, d) for _, msg, d in elist)
        file_cats[f] = {
            'error_count': len(elist),
            'categories': dict(cats),
            'primary': cats.most_common(1)[0][0] if cats else 'none',
            'priority': is_priority(f),
        }

    # Aggregate
    agg = collections.Counter()
    priority_failing = []
    for f, info in file_cats.items():
        for c, n in info['categories'].items():
            agg[c] += n
        if info['priority']:
            priority_failing.append({
                'file': f,
                'error_count': info['error_count'],
                'primary_category': info['primary'],
                'categories': info['categories'],
            })

    priority_failing.sort(key=lambda x: -x['error_count'])

    print('total failing files:', len(byfile))
    print('total errors:', sum(len(v) for v in byfile.values()))
    print()
    print('=== error categories (aggregate) ===')
    for c, n in agg.most_common():
        print(f'{n:6d}  {c}')
    print()
    print('=== priority failing classes (top 25 by error count) ===')
    for p in priority_failing[:25]:
        print(f"{p['error_count']:4d}  {p['primary_category']:20}  {p['file']}")

    report = {
        'total_failing_files': len(byfile),
        'total_errors': sum(len(v) for v in byfile.values()),
        'categories': dict(agg),
        'priority_failing_count': len(priority_failing),
        'priority_failing': priority_failing[:50],
        'file_details': {
            f: info for f, info in sorted(file_cats.items(), key=lambda x: -x[1]['error_count'])[:100]
        },
    }
    with open(OUT, 'w', encoding='utf-8') as fh:
        json.dump(report, fh, indent=2)
    print()
    print(f'Wrote {OUT}')


if __name__ == '__main__':
    main()
