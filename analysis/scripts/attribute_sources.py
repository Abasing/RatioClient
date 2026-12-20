#!/usr/bin/env python3
"""Phase 4 - Source Attribution Investigation.

Classifies the reconstructed Badlion Client 4.5.12 Java sources into
attribution categories:

  A. Badlion-owned         - net.badlion.* custom implementation code
  B. Minecraft vanilla     - net.minecraft.* (byte-identical to MC 1.8.9)
  C. Third-party libraries - com.google.*, org.apache.*, io.netty.*, etc.
  D. Other mod ecosystems  - net.optifine.*, com.mlomb.freetypejni, org.cef.*
  E. Generated/synthetic   - inner/anonymous/synthetic classes ($), compiler artifacts
  F. Duplicated            - exact content duplicates (raw + unique volume)
  G. Unknown/unclassified  - default package with no clear signature

Methodology:
  - Inventory every .java file: path, package, class decl, physical LOC,
    nonblank LOC, comment LOC, estimated code LOC, SHA-256 content hash.
  - Classify by package prefix with confidence levels.
  - Detect exact duplicates by SHA-256 (raw volume vs unique volume).
  - Mark generated/synthetic by '$' in class name or synthetic markers.
  - Output machine-readable attribution.json and statistics.json.

Safety: read-only on the source tree. Writes reports only to
analysis/out/attribution/.
"""
import collections
import hashlib
import json
import os
import re
import sys

SRC_ROOT = r'reconstructed/java-client/src/main/java'
OUT_DIR = r'analysis/out/attribution'

# Confidence levels
HIGH = 'HIGH'
MEDIUM = 'MEDIUM'
LOW = 'LOW'
UNKNOWN = 'UNKNOWN'

# Package -> (category, confidence, evidence)
PACKAGE_RULES = [
    # A. Badlion-owned
    ('net.badlion.', 'Badlion-owned', HIGH, 'net.badlion.* namespace - Badlion custom implementation'),
    # B. Minecraft vanilla
    ('net.minecraft.', 'Minecraft vanilla', HIGH, 'net.minecraft.* - vanilla Minecraft 1.8.9 classes'),
    ('mc', 'Minecraft vanilla', HIGH, 'mc.* - default-package Minecraft 1.8.9 classes relocated by the client loader (byte-identical to MC 1.8.9)'),
    # C. Third-party libraries
    ('com.google.', 'Third-party libraries', HIGH, 'com.google.* - Guava/Gson/third-party'),
    ('org.apache.', 'Third-party libraries', HIGH, 'org.apache.* - Apache Commons/Log4j'),
    ('io.netty.', 'Third-party libraries', HIGH, 'io.netty.* - Netty networking'),
    ('com.mojang.', 'Third-party libraries', HIGH, 'com.mojang.* - Mojang authlib'),
    ('org.lwjgl.', 'Third-party libraries', HIGH, 'org.lwjgl.* - LWJGL'),
    ('org.joml.', 'Third-party libraries', HIGH, 'joml - Java OpenGL math'),
    ('org.objectweb.', 'Third-party libraries', HIGH, 'org.objectweb.* - ASM'),
    ('com.github.', 'Third-party libraries', HIGH, 'com.github.* - caffeine/third-party'),
    ('net.jpountz.', 'Third-party libraries', HIGH, 'net.jpountz.* - lz4-java'),
    ('com.sun.', 'Third-party libraries', MEDIUM, 'com.sun.* - JDK internal'),
    ('javax.', 'Third-party libraries', MEDIUM, 'javax.* - JDK standard extension'),
    ('java.', 'Third-party libraries', MEDIUM, 'java.* - JDK standard library'),
    ('org.eclipse.', 'Third-party libraries', MEDIUM, 'org.eclipse.* - third-party'),
    ('com.fasterxml.', 'Third-party libraries', MEDIUM, 'com.fasterxml.* - Jackson'),
    ('org.checkerframework.', 'Third-party libraries', MEDIUM, 'org.checkerframework.* - JetBrains annotations'),
    ('org.jetbrains.', 'Third-party libraries', MEDIUM, 'org.jetbrains.* - JetBrains annotations'),
    # D. Other mod ecosystems
    ('net.optifine.', 'Other mod ecosystems', HIGH, 'net.optifine.* - OptiFine mod'),
    ('com.mlomb.freetypejni', 'Other mod ecosystems', HIGH, 'com.mlomb.freetypejni - FreeType JNI bridge'),
    ('org.cef.', 'Other mod ecosystems', HIGH, 'org.cef.* - Chromium Embedded Framework'),
    ('net.hypixel.', 'Other mod ecosystems', HIGH, 'net.hypixel.* - Hypixel mod API'),
]


def classify(pkg):
    for prefix, category, confidence, evidence in PACKAGE_RULES:
        # normalize prefix to end with '.' for startswith matching
        pfx = prefix if prefix.endswith('.') else prefix + '.'
        if pkg == prefix.rstrip('.') or pkg.startswith(pfx):
            return category, confidence, evidence
    return 'Unknown/unclassified', UNKNOWN, 'No matching package signature'


def count_loc(text):
    lines = text.splitlines()
    physical = len(lines)
    nonblank = sum(1 for l in lines if l.strip())
    comments = sum(1 for l in lines if l.strip().startswith('//') or l.strip().startswith('/*') or l.strip().startswith('*'))
    code = max(0, nonblank - comments)
    return physical, nonblank, comments, code


def main():
    os.makedirs(OUT_DIR, exist_ok=True)

    files = []
    for dp, dn, fn in os.walk(SRC_ROOT):
        for f in sorted(fn):
            if not f.endswith('.java'):
                continue
            path = os.path.join(dp, f)
            rel = os.path.relpath(path, SRC_ROOT)
            try:
                text = open(path, encoding='utf-8', errors='replace').read()
            except OSError:
                text = ''
            physical, nonblank, comments, code = count_loc(text)

            # Package declaration
            m = re.search(r'^\s*package\s+([\w.]+)\s*;', text, re.M)
            pkg = m.group(1) if m else '<default>'

            # Class declaration(s)
            decls = re.findall(r'\b(?:public|protected|private|static|final|abstract|strictfp|\s)*(?:class|interface|enum|@interface)\s+([A-Za-z_$][A-Za-z0-9_$]*)', text)
            base = f[:-5]
            is_synthetic = '$' in base or '<' in base or '>' in base

            category, confidence, evidence = classify(pkg)

            files.append({
                'path': rel,
                'package': pkg,
                'declared_types': decls[:5],
                'declared_type_count': len(decls),
                'base_name': base,
                'is_synthetic': is_synthetic,
                'physical_loc': physical,
                'nonblank_loc': nonblank,
                'comment_loc': comments,
                'code_loc': code,
                'sha256': hashlib.sha256(text.encode('utf-8', 'replace')).hexdigest(),
                'classification': category,
                'confidence': confidence,
                'evidence': evidence,
            })

    print('total files:', len(files))
    total_physical = sum(f['physical_loc'] for f in files)
    total_nonblank = sum(f['nonblank_loc'] for f in files)
    total_code = sum(f['code_loc'] for f in files)
    print('total physical LOC:', total_physical)
    print('total nonblank LOC:', total_nonblank)
    print('total code LOC:', total_code)

    # Classification counts
    cat_files = collections.Counter(f['classification'] for f in files)
    cat_code = collections.Counter()
    for f in files:
        cat_code[f['classification']] += f['code_loc']
    print()
    print('=== classification (files / code LOC) ===')
    for c in cat_files:
        print(f'  {c:35} files={cat_files[c]:5d} codeLOC={cat_code[c]:8d}')

    # Duplicate detection by SHA-256
    hash_groups = collections.defaultdict(list)
    for f in files:
        hash_groups[f['sha256']].append(f['path'])
    dup_groups = {h: p for h, p in hash_groups.items() if len(p) > 1}
    print()
    print('duplicate content groups:', len(dup_groups))
    dup_raw = sum(len(p) for p in dup_groups.values())
    dup_unique = len(dup_groups)
    print(f'  raw duplicate volume: {dup_raw} files')
    print(f'  unique duplicate volume: {dup_unique} files')
    print(f'  unique files (deduped): {len(files) - dup_raw + dup_unique}')

    # Synthetic count
    synth = [f for f in files if f['is_synthetic']]
    print()
    print('synthetic/generated ($ in name):', len(synth))

    # Confidence distribution
    conf = collections.Counter(f['confidence'] for f in files)
    print('confidence distribution:', dict(conf))

    # Primary attribution (mutually exclusive, using classification)
    primary = {}
    for f in files:
        primary[f['classification']] = primary.get(f['classification'], 0) + f['code_loc']
    print()
    print('=== primary attribution (code LOC, mutually exclusive) ===')
    for c, loc in sorted(primary.items(), key=lambda x: -x[1]):
        pct = loc / total_code * 100 if total_code else 0
        print(f'  {c:35} {loc:9d} ({pct:5.1f}%)')

    # Write attribution.json (file-level)
    attribution_path = os.path.join(OUT_DIR, 'attribution.json')
    with open(attribution_path, 'w', encoding='utf-8') as fh:
        json.dump(files, fh, indent=2)

    # Write statistics.json (aggregate)
    stats = {
        'total_files': len(files),
        'total_physical_loc': total_physical,
        'total_nonblank_loc': total_nonblank,
        'total_code_loc': total_code,
        'classification_files': dict(cat_files),
        'classification_code_loc': dict(cat_code),
        'primary_attribution_code_loc': primary,
        'duplicate_groups': len(dup_groups),
        'duplicate_raw_files': dup_raw,
        'duplicate_unique_files': dup_unique,
        'unique_files_deduped': len(files) - dup_raw + dup_unique,
        'synthetic_files': len(synth),
        'confidence_distribution': dict(conf),
    }
    stats_path = os.path.join(OUT_DIR, 'statistics.json')
    with open(stats_path, 'w', encoding='utf-8') as fh:
        json.dump(stats, fh, indent=2)

    print()
    print('attribution.json ->', attribution_path)
    print('statistics.json ->', stats_path)


if __name__ == '__main__':
    main()
