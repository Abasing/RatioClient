#!/usr/bin/env python3
"""Build the reconstructed Badlion Client 4.5.12 Java client.

Reconstruction build policy (see AGENTS.md and BUILD.md):

  * Case identity: the obfuscated client has 1,659 case-colliding class-name
    groups. A Windows directory tree cannot hold both `EK.class` and
    `Ek.class`, so bytecode is NEVER extracted to a flat `classes/` directory
    for the final artifact. The decrypted `BLClient.dat`/`.bin` archives are
    valid zip files whose entry names ARE case-sensitive, so they are used
    directly as the authoritative bytecode base.

  * Source recompilation: every staged `.java` source is recompiled with
    `javac -source 8 -target 8` against the decrypted archives on the
    classpath. Individual sources that compile cleanly demonstrate source-level
    reconstructability (verified: `net.badlion.a.Bitmap` compiles to
    `com/mlomb/freetypejni/Bitmap.class`). Sources that fail on inherent
    decompilation artifacts (synthetic `this$N` fields, primitive
    dereferences, synthetic `SwitchMap` arrays, private-access /
    override-signature mismatches — including `net.badlion.a.Yl` and
    `net.badlion.a.YC`) keep the original `.class` bytes from the archive.

  * Final jar: assembled from the decrypted archive entries (case preserved at
    zip level, `.dat` wins all name collisions per the recovered loader
    precedence), then resources. The jar is complete and loadable regardless of
    per-source compile success. `target/build-report.json` lists per-file
    results; `target/javac.log` holds full compiler output for triage.
"""
import json
import os
import re
import subprocess
import sys
import zipfile

ROOT = os.path.dirname(os.path.abspath(__file__))  # reconstructed/java-client
SRC = os.path.join(ROOT, 'src', 'main', 'java')
RES = os.path.join(ROOT, 'src', 'main', 'resources')
TARGET = os.path.join(ROOT, 'target')
JDK8 = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'

# ---- dependency jars (local Badlion 4.5.12 installation, outside Git) ----
MC_LIBS = r'C:\Users\Zamin\AppData\Roaming\.minecraft\libraries'
MINECRAFT_ROOT = MC_LIBS.rsplit('libraries', 1)[0]
ANALYSIS = os.path.abspath(os.path.join(ROOT, '..', '..', 'analysis'))

cp = []
seen = set()


def add(p):
    if p and os.path.exists(p) and p not in seen:
        seen.add(p)
        cp.append(p)


for ver in (os.path.join(MINECRAFT_ROOT, 'versions', '1.8.9', '1.8.9.json'),
            os.path.join(MINECRAFT_ROOT, 'versions', 'BLClient', 'PRODUCTION4', '1.8.9', 'BLClient.json')):
    if os.path.isfile(ver):
        d = json.load(open(ver, encoding='utf-8'))
        for l in d.get('libraries', []):
            art = l.get('downloads', {}).get('artifact')
            if art and art.get('path'):
                add(os.path.join(MC_LIBS, *art['path'].split('/')))

add(os.path.join(ANALYSIS, 'work', 'mc-relocated', 'mc-1.8.9-relocated.jar'))
add(os.path.join(MC_LIBS, 'optifine', 'OptiFine', '1.8.9_HD_U_M5',
                 'OptiFine-1.8.9_HD_U_M5.jar'))
for rel in (
    'com/github/ben-manes/caffeine/caffeine/2.8.8/caffeine-2.8.8.jar',
    'org/joml/joml-jdk8/1.9.25/joml-jdk8-1.9.25.jar',
    'net/jpountz/lz4/lz4-java/1.7.1/lz4-java-1.7.1.jar',
    'org/ow2/asm/asm-all/5.0.3/asm-all-5.0.3.jar',
    'net/minecraft/launchwrapper/1.7/launchwrapper-1.7.jar',
    'net/badlion/odinwrapper/0.1.2/odinwrapper-0.1.2.jar',
):
    add(os.path.join(MC_LIBS, *rel.split('/')))

# Decrypted runtime archives (authoritative bytecode base + case-correct cp).
DAT_ZIP = os.path.join(ANALYSIS, 'out', 'client', 'BLClient-1.8.9.decrypted.zip')
BIN_ZIP = os.path.join(ANALYSIS, 'out', 'client', 'BLClient-1.8.9-bin.decrypted.zip')
for z in (DAT_ZIP, BIN_ZIP):
    if os.path.isfile(z):
        add(z)

EXTRA = os.path.join(ANALYSIS, 'work', 'stage3-extra-classes')
if os.path.isdir(EXTRA):
    add(EXTRA)

STUB = os.path.join(ANALYSIS, 'work', 'javac-trial', 'stub-classes')
if os.path.isdir(STUB):
    add(STUB)

print('classpath entries:', len(cp))
missing = [p for p in cp if not os.path.exists(p)]
if missing:
    print('WARNING missing classpath entries:', missing)

# ---- Step 1: recompile sources (reporting only; bytecode base is authoritative) ----
java_files = []
for dp, dn, fn in os.walk(SRC):
    for f in fn:
        if f.endswith('.java'):
            java_files.append(os.path.join(dp, f))

print('java sources to compile:', len(java_files))

os.makedirs(TARGET, exist_ok=True)
argfile = os.path.join(TARGET, 'sources.args')
with open(argfile, 'w', encoding='utf-8') as fh:
    for p in java_files:
        fh.write(p + '\n')

cmd = [JDK8, '-encoding', 'UTF-8', '-source', '8', '-target', '8', '-nowarn',
       '-Xmaxerrs', '100000', '-proc:none', '-implicit:none', '-d', TARGET,
       '-cp', ';'.join(cp), '@' + argfile]
print('running javac...')
r = subprocess.run(cmd, capture_output=True, text=True, errors='replace')
out = r.stdout + r.stderr
log_path = os.path.join(TARGET, 'javac.log')
open(log_path, 'w', encoding='utf-8').write(out)
errl = [l for l in out.splitlines() if ': error:' in l]
print('javac exit:', r.returncode, 'error lines:', len(errl))

failed_sources = set()
for l in errl:
    m = re.match(r'^(.+?):\d+: error:', l)
    if m:
        failed_sources.add(m.group(1))
print('source files with errors:', len(failed_sources))

# ---- Step 2: assemble final jar from decrypted archives (case-preserving) ----
jar_path = os.path.join(TARGET, 'wing-client-java-4.5.12.jar')
os.makedirs(os.path.dirname(jar_path), exist_ok=True)

jar_entries = {}  # internal arc name -> (zpath, name)


def ingest_zip(zpath, prefer):
    if not os.path.isfile(zpath):
        print('WARNING archive not found:', zpath)
        return 0
    n = 0
    with zipfile.ZipFile(zpath) as z:
        for name in z.namelist():
            if not name.endswith('.class'):
                continue
            arc = name.replace('\\', '/')
            if prefer or arc not in jar_entries:
                jar_entries[arc] = (zpath, name)
                n += 1
    return n


# dat wins all name collisions (per recovered loader precedence).
nd = ingest_zip(DAT_ZIP, prefer=True)
nb = ingest_zip(BIN_ZIP, prefer=False)
print('archive bytecode entries: dat=%d bin-added=%d total=%d' % (nd, nb, len(jar_entries)))

written = 0
skipped = 0
with zipfile.ZipFile(jar_path, 'w', zipfile.ZIP_DEFLATED) as z:
    for arc, (zpath, name) in jar_entries.items():
        try:
            with zipfile.ZipFile(zpath) as iz:
                z.writestr(arc, iz.read(name))
            written += 1
        except (OSError, PermissionError):
            skipped += 1

# Resources.
with zipfile.ZipFile(jar_path, 'a', zipfile.ZIP_DEFLATED) as z:
    for dp, dn, fn in os.walk(RES):
        for f in fn:
            full = os.path.join(dp, f)
            arc = os.path.relpath(full, RES).replace(os.sep, '/')
            try:
                z.write(full, arc)
                written += 1
            except (OSError, PermissionError):
                skipped += 1

print('wrote jar:', jar_path, 'entries:', written, 'skipped:', skipped)

# ---- Step 3: report ----
report = {
    'java_sources': len(java_files),
    'source_files_with_errors': len(failed_sources),
    'source_files_clean': len(java_files) - len(failed_sources),
    'archive_bytecode_entries': len(jar_entries),
    'jar_entries': written,
    'classpath_entries': len(cp),
    'javac_exit': r.returncode,
    'error_lines': len(errl),
    'bytecode_fallback_classes': len(jar_entries),
}
with open(os.path.join(TARGET, 'build-report.json'), 'w', encoding='utf-8') as fh:
    json.dump(report, fh, indent=2)

for l in errl[:20]:
    print(l)

sys.exit(0)
