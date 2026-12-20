#!/usr/bin/env python3
"""Phase 2B: Bytecode integrity verification.

For all classes using original bytecode fallbacks:
- Compare original and reconstructed class bytes.
- Calculate SHA-256 hashes.
- Identify exact matches vs differences.

For successfully recompiled classes, compare structural characteristics
(fields, methods, descriptors, access modifiers, superclasses, interfaces)
via javap where practical.
"""
import hashlib
import json
import os
import re
import subprocess
import sys
import zipfile

JAR = r'reconstructed/java-client/target/wing-client-java-4.5.12.jar'
DAT = r'analysis/out/client/BLClient-1.8.9.decrypted.zip'
BIN = r'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip'
JAVAP = r'C:\Program Files\Java\jdk1.8.0_202\bin\javap.exe'
OUT = r'analysis/out/verification/bytecode_integrity.json'


def read_entries(zpath):
    """Return dict internal_name -> bytes for class entries."""
    data = {}
    if not os.path.isfile(zpath):
        return data
    with zipfile.ZipFile(zpath) as z:
        for n in z.namelist():
            if n.endswith('.class') and not n.startswith('META-INF/'):
                data[n[:-6]] = z.read(n)
    return data


def jar_entries(jar_path):
    data = {}
    with zipfile.ZipFile(jar_path) as z:
        for n in z.namelist():
            if n.endswith('.class') and not n.startswith('META-INF/'):
                data[n[:-6]] = z.read(n)
    return data


def sha256(b):
    return hashlib.sha256(b).hexdigest()


def javap_structure(class_bytes):
    """Return structural summary of a class via javap, or None on failure."""
    import tempfile
    tmp = tempfile.mkdtemp()
    path = os.path.join(tmp, 'cls.class')
    try:
        with open(path, 'wb') as f:
            f.write(class_bytes)
        r = subprocess.run([JAVAP, '-p', '-c', path], capture_output=True, text=True, timeout=30)
        if r.returncode != 0:
            return None
        out = r.stdout
        # Extract header line (class declaration)
        header = ''
        for line in out.splitlines():
            if line.startswith('Compiled from'):
                continue
            if re.match(r'^(public|protected|private|static|final|abstract|strictfp|class|interface|enum)\s', line) or line.startswith('class '):
                header = line
                break
        return {'header': header, 'full': out}
    except Exception:
        return None
    finally:
        import shutil
        shutil.rmtree(tmp, ignore_errors=True)


def main():
    os.makedirs(os.path.dirname(OUT), exist_ok=True)

    dat = read_entries(DAT)
    binz = read_entries(BIN)
    # Original: dat wins collisions
    orig = {}
    for k, v in binz.items():
        orig[k] = v
    for k, v in dat.items():
        orig[k] = v  # dat overwrites bin

    recon = jar_entries(JAR)

    print('original classes:', len(orig))
    print('reconstructed classes:', len(recon))

    identical = 0
    different = 0
    missing_orig = 0
    missing_recon = 0
    hash_map = {}  # internal_name -> {'orig': sha, 'recon': sha, 'identical': bool}

    for name in sorted(orig.keys()):
        if name not in recon:
            missing_recon += 1
            continue
        ob = orig[name]
        rb = recon[name]
        if ob == rb:
            identical += 1
            hash_map[name] = {'orig': sha256(ob), 'recon': sha256(rb), 'identical': True}
        else:
            different += 1
            hash_map[name] = {'orig': sha256(ob), 'recon': sha256(rb), 'identical': False}

    for name in sorted(recon.keys()):
        if name not in orig:
            missing_orig += 1

    print()
    print('=== byte-level comparison ===')
    print('identical bytes   :', identical)
    print('different bytes   :', different)
    print('missing in recon  :', missing_recon)
    print('extra in recon    :', missing_orig)

    # Structural comparison for recompiled (different bytes) classes
    print()
    print('=== structural comparison for recompiled classes (sample) ===')
    different_names = [n for n, v in hash_map.items() if not v['identical']]
    print('recompiled classes count:', len(different_names))

    structural_ok = 0
    structural_diff = 0
    structural_fail = 0
    samples = []
    for name in different_names[:40]:
        ob = orig.get(name)
        rb = recon.get(name)
        so = javap_structure(ob) if ob else None
        sr = javap_structure(rb) if rb else None
        if so is None or sr is None:
            structural_fail += 1
            continue
        if so['full'] == sr['full']:
            structural_ok += 1
        else:
            structural_diff += 1
            if len(samples) < 10:
                samples.append({
                    'name': name,
                    'orig_header': so['header'],
                    'recon_header': sr['header'],
                })

    print('javap structural match :', structural_ok)
    print('javap structural diff  :', structural_diff)
    print('javap failed           :', structural_fail)
    for s in samples:
        print('  ', s['name'])
        print('    orig:', s['orig_header'][:100])
        print('    recon:', s['recon_header'][:100])

    report = {
        'original_count': len(orig),
        'reconstructed_count': len(recon),
        'identical_bytes': identical,
        'different_bytes': different,
        'missing_in_reconstructed': missing_recon,
        'extra_in_reconstructed': missing_orig,
        'recompiled_count': len(different_names),
        'structural_match_sample': structural_ok,
        'structural_diff_sample': structural_diff,
        'structural_fail': structural_fail,
        'hash_map_count': len(hash_map),
    }
    with open(OUT, 'w', encoding='utf-8') as f:
        json.dump(report, f, indent=2)
    print()
    print('report written to', OUT)


if __name__ == '__main__':
    main()
