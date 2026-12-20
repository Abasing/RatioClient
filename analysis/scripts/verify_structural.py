#!/usr/bin/env python3
"""Phase 2B (extended): Structural verification of recompiled classes.

Compares javap output (ignoring the 'Compiled from' source attribute, which
legitimately differs between original and recompiled classes) for a sample of
decompiled sources that recompile cleanly, against the original archive bytes.
"""
import json
import os
import re
import subprocess
import zipfile
import tempfile
import shutil

DAT = r'analysis/out/client/BLClient-1.8.9.decrypted.zip'
BIN = r'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip'
SRC_ROOT = r'reconstructed/java-client/src/main/java'
JAVAC = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
JAVAP = r'C:\Program Files\Java\jdk1.8.0_202\bin\javap.exe'
CP = ';'.join([
    DAT, BIN,
    r'analysis/work/mc-relocated/mc-1.8.9-relocated.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\com\google\code\gson\gson\2.2.4\gson-2.2.4.jar',
    r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries\com\google\guava\guava\17.0\guava-17.0.jar',
])
OUT = r'analysis/out/verification/structural_comparison.json'


def archive_bytes(zpath, internal_name):
    with zipfile.ZipFile(zpath) as z:
        try:
            return z.read(internal_name + '.class')
        except KeyError:
            return None


def normalize_javap(text):
    """Remove 'Compiled from' lines and blank lines."""
    lines = []
    for line in text.splitlines():
        if line.startswith('Compiled from'):
            continue
        if line.strip():
            lines.append(line)
    return '\n'.join(lines)


def javap_full(class_bytes):
    tmp = tempfile.mkdtemp()
    path = os.path.join(tmp, 'cls.class')
    try:
        with open(path, 'wb') as f:
            f.write(class_bytes)
        r = subprocess.run([JAVAP, '-p', path], capture_output=True, text=True, timeout=30)
        if r.returncode != 0:
            return None
        return normalize_javap(r.stdout)
    finally:
        shutil.rmtree(tmp, ignore_errors=True)


def main():
    os.makedirs(os.path.dirname(OUT), exist_ok=True)

    # Parse javac.log error files (use basename+parent for matching)
    log_path = r'reconstructed/java-client/target/javac.log'
    error_keys = set()
    if os.path.isfile(log_path):
        with open(log_path, encoding='utf-8', errors='replace') as f:
            for line in f:
                m = re.match(r'^(.+?):\d+: error:', line)
                if m:
                    p = m.group(1).replace('\\', '/')
                    # keep last two components: sXXXXX/File.java
                    parts = p.split('/')
                    if len(parts) >= 2:
                        error_keys.add(parts[-2] + '/' + parts[-1])

    all_sources = []
    for dp, dn, fn in os.walk(SRC_ROOT):
        for f in fn:
            if f.endswith('.java'):
                all_sources.append(os.path.join(dp, f))

    def src_key(s):
        p = s.replace('\\', '/')
        parts = p.split('/')
        if len(parts) >= 2:
            return parts[-2] + '/' + parts[-1]
        return p

    clean_sources = [s for s in all_sources if src_key(s) not in error_keys]
    print('total sources:', len(all_sources))
    print('clean sources  :', len(clean_sources))

    sample = clean_sources[:30]
    matched = 0
    mismatched = 0
    failed = 0
    details = []

    for src in sample:
        tmpout = tempfile.mkdtemp()
        try:
            r = subprocess.run(
                [JAVAC, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
                 '-proc:none', '-implicit:none', '-d', tmpout, '-cp', CP, src],
                capture_output=True, text=True, timeout=60)
            if r.returncode != 0:
                failed += 1
                details.append({'source': src, 'status': 'compile_failed'})
                continue

            produced = []
            for dp, dn, fn in os.walk(tmpout):
                for f in fn:
                    if f.endswith('.class'):
                        produced.append(os.path.join(dp, f))

            for pclass in produced:
                with open(pclass, 'rb') as f:
                    cb = f.read()
                rel = os.path.relpath(pclass, tmpout).replace(os.sep, '/')
                internal = rel[:-6]

                ob = archive_bytes(DAT, internal)
                if ob is None:
                    ob = archive_bytes(BIN, internal)
                if ob is None:
                    details.append({'source': src, 'class': internal, 'status': 'no_original'})
                    continue

                so = javap_full(ob)
                sr = javap_full(cb)
                if so is None or sr is None:
                    failed += 1
                    details.append({'source': src, 'class': internal, 'status': 'javap_failed'})
                    continue
                if so == sr:
                    matched += 1
                    details.append({'source': src, 'class': internal, 'status': 'structural_match'})
                else:
                    mismatched += 1
                    details.append({
                        'source': src, 'class': internal, 'status': 'structural_mismatch',
                        'orig': so.splitlines()[0][:120] if so else '',
                        'recon': sr.splitlines()[0][:120] if sr else '',
                    })
        finally:
            shutil.rmtree(tmpout, ignore_errors=True)

    print()
    print('structural match:', matched)
    print('structural mismatch:', mismatched)
    print('failed:', failed)
    for d in details[:20]:
        print(' ', d)

    report = {
        'total_sources': len(all_sources),
        'clean_sources': len(clean_sources),
        'sample_size': len(sample),
        'structural_match': matched,
        'structural_mismatch': mismatched,
        'failed': failed,
        'note': 'javap comparison ignores Compiled-from source attribute',
        'details': details,
    }
    with open(OUT, 'w', encoding='utf-8') as f:
        json.dump(report, f, indent=2)
    print()
    print('report written to', OUT)


if __name__ == '__main__':
    main()
