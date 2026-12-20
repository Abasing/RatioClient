#!/usr/bin/env python3
"""Phase 2A: Class inventory verification.

Compare the original recovered distribution (decrypted BLClient.dat / .bin)
against the reconstructed JAR. Verify every expected class exists, none omitted,
none added, package/capitalization preserved, case-colliding classes
distinguishable, inner/synthetic classes accounted for.
"""
import collections
import json
import os
import sys
import zipfile

JAR = r'reconstructed/java-client/target/wing-client-java-4.5.12.jar'
DAT = r'analysis/out/client/BLClient-1.8.9.decrypted.zip'
BIN = r'analysis/out/client/BLClient-1.8.9-bin.decrypted.zip'
OUT = r'analysis/out/verification/class_inventory_comparison.json'


def class_names(zip_path):
    names = set()
    if not os.path.isfile(zip_path):
        return names
    with zipfile.ZipFile(zip_path) as z:
        for n in z.namelist():
            if n.endswith('.class') and not n.endswith('/'):
                names.add(n[:-6])
    return names


def jar_classes(jar_path):
    names = set()
    with zipfile.ZipFile(jar_path) as z:
        for n in z.namelist():
            if n.endswith('.class') and not n.startswith('META-INF/'):
                names.add(n[:-6])  # keep internal slash form
    return names


def pkg_of(cls):
    if '/' in cls:
        return cls.rsplit('/', 1)[0]
    return ''


def main():
    os.makedirs(os.path.dirname(OUT), exist_ok=True)

    orig_dat = class_names(DAT)
    orig_bin = class_names(BIN)
    orig_union = orig_dat | orig_bin
    orig_dat_only = orig_dat - orig_bin
    orig_bin_only = orig_bin - orig_dat
    orig_overlap = orig_dat & orig_bin

    recon = jar_classes(JAR)

    print('=== counts ===')
    print('orig dat classes :', len(orig_dat))
    print('orig bin classes :', len(orig_bin))
    print('orig union       :', len(orig_union))
    print('orig overlap     :', len(orig_overlap))
    print('reconstructed    :', len(recon))

    missing = orig_union - recon
    extra = recon - orig_union

    print()
    print('=== missing (in original, not in jar) ===')
    print(len(missing))
    for c in sorted(missing)[:50]:
        print(' ', c)

    print()
    print('=== extra (in jar, not in original) ===')
    print(len(extra))
    for c in sorted(extra)[:50]:
        print(' ', c)

    # case-sensitive check: classes differing only by case
    print()
    print('=== case-collision preservation ===')
    by_lower = collections.defaultdict(set)
    for c in orig_union:
        by_lower[c.lower()].add(c)
    collisions = {k: v for k, v in by_lower.items() if len(v) > 1}
    print('original case-collision groups:', len(collisions))
    recon_lower = collections.defaultdict(set)
    for c in recon:
        recon_lower[c.lower()].add(c)
    recon_collisions = {k: v for k, v in recon_lower.items() if len(v) > 1}
    print('reconstructed case-collision groups:', len(recon_collisions))

    # package distribution
    print()
    print('=== top packages (reconstructed) ===')
    pkgs = collections.Counter(pkg_of(c) for c in recon)
    for p, c in pkgs.most_common(15):
        print(' ', p or '<default>', c)

    report = {
        'orig_dat_count': len(orig_dat),
        'orig_bin_count': len(orig_bin),
        'orig_union_count': len(orig_union),
        'orig_overlap_count': len(orig_overlap),
        'reconstructed_count': len(recon),
        'missing_count': len(missing),
        'missing': sorted(missing),
        'extra_count': len(extra),
        'extra': sorted(extra),
        'orig_case_collision_groups': len(collisions),
        'recon_case_collision_groups': len(recon_collisions),
        'top_packages': pkgs.most_common(20),
    }
    with open(OUT, 'w', encoding='utf-8') as f:
        json.dump(report, f, indent=2)
    print()
    print('report written to', OUT)


if __name__ == '__main__':
    main()
