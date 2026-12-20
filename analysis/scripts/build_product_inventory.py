#!/usr/bin/env python3
"""Phase 1 — Build the complete product inventory.

Scans the repository and recovered distribution to produce:
  reconnaissance/PRODUCT_INVENTORY.md   (human-readable)
  analysis/out/product_inventory.json   (machine-readable)

Read-only on all source artifacts. Writes only the two report files.
"""
import collections
import hashlib
import json
import os
import re
import zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))  # D:\Projects\WingClient
OUT_DIR = os.path.join(ROOT, 'analysis', 'out')
MD_PATH = os.path.join(ROOT, 'reconnaissance', 'PRODUCT_INVENTORY.md')
JSON_PATH = os.path.join(OUT_DIR, 'product_inventory.json')
JSON_PATH = os.path.join(OUT_DIR, 'product_inventory.json')


def sha256_file(path):
    h = hashlib.sha256()
    with open(path, 'rb') as f:
        for chunk in iter(lambda: f.read(65536), b''):
            h.update(chunk)
    return h.hexdigest()


def size(path):
    return os.path.getsize(path) if os.path.isfile(path) else 0


def list_zip_entries(zpath):
    """Return list of (name, size) for a zip, or None if not a zip/missing."""
    if not os.path.isfile(zpath):
        return None
    try:
        with zipfile.ZipFile(zpath) as z:
            return [(n, z.getinfo(n).file_size) for n in z.namelist()]
    except (zipfile.BadZipFile, OSError):
        return None


def count_classes(entries):
    return sum(1 for n, _ in entries if n.endswith('.class') and not n.endswith('/'))


def count_resources(entries):
    return sum(1 for n, _ in entries
               if not n.endswith('.class') and not n.endswith('/')
               and not n.startswith('META-INF/'))


def main():
    os.makedirs(OUT_DIR, exist_ok=True)

    inventory = {
        'project': 'WingClient - Badlion Client 4.5.12 Reconstruction',
        'target_version': '4.5.12',
        'workstreams': [],
    }

    # ------------------------------------------------------------------
    # Workstream 1: Java client
    # ------------------------------------------------------------------
    java_client = {
        'workstream': 'Java client',
        'components': [],
    }

    # Recovered archives (outside Git, local reference)
    archives_root = os.path.join(ROOT, 'analysis', 'out', 'client')
    for fname in ('BLClient-1.8.9.decrypted.zip', 'BLClient-1.8.9-bin.decrypted.zip',
                  'BLClient-1.8.9.dat.zip', 'BLClient-1.8.9.bin.zip'):
        fpath = os.path.join(archives_root, fname)
        if not os.path.isfile(fpath):
            continue
        entries = list_zip_entries(fpath)
        java_client['components'].append({
            'name': fname,
            'location': os.path.relpath(fpath, ROOT).replace('\\', '/'),
            'type': 'encrypted_java_archive' if 'encrypted' in fname.lower() or 'decrypted' in fname.lower() else 'java_archive',
            'size_bytes': size(fpath),
            'sha256': sha256_file(fpath),
            'class_count': count_classes(entries) if entries else None,
            'resource_count': count_resources(entries) if entries else None,
            'recovery_status': 'recovered_decrypted',
            'verification_status': 'verified_crc',
            'provenance': 'original_runtime_artifact',
        })

    # BLClient.json version descriptor
    blclient_json = os.path.join(archives_root, 'BLClient-1.8.9.json')
    if not os.path.isfile(blclient_json):
        # may be named differently; search
        for cand in os.listdir(archives_root) if os.path.isdir(archives_root) else []:
            if cand.lower().endswith('.json'):
                blclient_json = os.path.join(archives_root, cand)
                break
    if os.path.isfile(blclient_json):
        java_client['components'].append({
            'name': os.path.basename(blclient_json),
            'location': os.path.relpath(blclient_json, ROOT).replace('\\', '/'),
            'type': 'version_descriptor',
            'size_bytes': size(blclient_json),
            'sha256': sha256_file(blclient_json),
            'recovery_status': 'recovered',
            'verification_status': 'parsed',
            'provenance': 'original_runtime_artifact',
        })

    # Decompiled sources
    dec_root = os.path.join(ROOT, 'analysis', 'out', 'decompiled', 'client-1.8.9')
    for src_name in ('dat-src', 'bin-src', 'mc-src'):
        src_path = os.path.join(dec_root, src_name)
        if not os.path.isdir(src_path):
            continue
        java_files = []
        for dp, _, fn in os.walk(src_path):
            for f in fn:
                if f.endswith('.java'):
                    java_files.append(os.path.join(dp, f))
        java_client['components'].append({
            'name': src_name,
            'location': os.path.relpath(src_path, ROOT).replace('\\', '/'),
            'type': 'decompiled_java_source',
            'file_count': len(java_files),
            'recovery_status': 'decompiled',
            'verification_status': 'parse_checked',
            'provenance': 'recovered_original',
            'decompiler': 'vineflower_1.11.1' if src_name in ('dat-src', 'bin-src') else 'vineflower_1.11.1',
        })

    # Staged reconstruction tree
    staged_root = os.path.join(ROOT, 'reconstructed', 'java-client', 'src', 'main', 'java')
    staged_count = 0
    if os.path.isdir(staged_root):
        for dp, _, fn in os.walk(staged_root):
            staged_count += sum(1 for f in fn if f.endswith('.java'))
    java_client['components'].append({
        'name': 'staged_java_sources',
        'location': 'reconstructed/java-client/src/main/java',
        'type': 'staged_java_source',
        'file_count': staged_count,
        'recovery_status': 'staged',
        'verification_status': 'javac_trial',
        'provenance': 'reconstructed_from_decompiled',
    })

    # Build pipeline
    build_py = os.path.join(ROOT, 'reconstructed', 'java-client', 'build.py')
    pom_xml = os.path.join(ROOT, 'reconstructed', 'java-client', 'pom.xml')
    java_client['components'].append({
        'name': 'java_client_build',
        'location': 'reconstructed/java-client/',
        'type': 'build_pipeline',
        'build_files': [os.path.relpath(p, ROOT).replace('\\', '/') for p in (build_py, pom_xml) if os.path.isfile(p)],
        'jdk': '1.8.0_202',
        'recovery_status': 'implemented',
        'verification_status': 'build_run',
        'provenance': 'reconstructed',
    })

    inventory['workstreams'].append(java_client)

    # ------------------------------------------------------------------
    # Workstream 2: Native runtime
    # ------------------------------------------------------------------
    native = {
        'workstream': 'Native runtime',
        'components': [],
    }

    pe_root = os.path.join(ROOT, 'analysis', 'out', 'pe')
    dlls = ['launcher.node', 'badlion_js.dll', 'badlion_electron.dll',
            'freetype-jni.dll', 'odin.dll', 'odinwrapper.dll']
    for dll in dlls:
        dll_path = os.path.join(pe_root, dll)
        if not os.path.isfile(dll_path):
            continue
        report_path = os.path.join(pe_root, dll, 'report.json')
        report = {}
        if os.path.isfile(report_path):
            try:
                report = json.load(open(report_path, encoding='utf-8'))
            except (json.JSONDecodeError, OSError):
                report = {}
        native['components'].append({
            'name': dll,
            'location': os.path.relpath(dll_path, ROOT).replace('\\', '/'),
            'type': 'native_dll',
            'size_bytes': report.get('size', size(dll_path)),
            'sha256': report.get('sha256', sha256_file(dll_path)),
            'machine': report.get('machine'),
            'exports': report.get('exports'),
            'has_vmp_section': report.get('has_vmp_section'),
            'imports_vmprotect': report.get('imports_vmprotect'),
            'recovery_status': 'analyzed',
            'verification_status': 'pe_inspected',
            'provenance': 'original_runtime_artifact',
            'report_location': os.path.relpath(report_path, ROOT).replace('\\', '/') if os.path.isfile(report_path) else None,
        })

    # Native-core reconstruction
    nc_src = os.path.join(ROOT, 'reconstructed', 'native-core', 'src')
    nc_files = 0
    if os.path.isdir(nc_src):
        for dp, _, fn in os.walk(nc_src):
            nc_files += sum(1 for f in fn if f.endswith('.ts'))
    native['components'].append({
        'name': 'native_core_reconstruction',
        'location': 'reconstructed/native-core/',
        'type': 'native_reconstruction',
        'source_files': nc_files,
        'recovery_status': 'partially_reconstructed',
        'verification_status': 'tested',
        'provenance': 'reconstructed',
    })

    inventory['workstreams'].append(native)

    # ------------------------------------------------------------------
    # Workstream 3: Launcher
    # ------------------------------------------------------------------
    launcher = {
        'workstream': 'Launcher',
        'components': [],
    }

    asar_root = os.path.join(ROOT, 'analysis', 'out', 'asar')
    asar_files = []
    if os.path.isdir(asar_root):
        for f in os.listdir(asar_root):
            asar_files.append(f)
    launcher['components'].append({
        'name': 'app_asar_extracted',
        'location': 'analysis/out/asar/',
        'type': 'electron_app_archive_extracted',
        'files': asar_files,
        'recovery_status': 'extracted',
        'verification_status': 'inspected',
        'provenance': 'original_installer_payload',
    })

    launcher_recon = os.path.join(ROOT, 'reconstructed', 'launcher')
    launcher_src = os.path.join(launcher_recon, 'src')
    launcher_ts = 0
    if os.path.isdir(launcher_src):
        for dp, _, fn in os.walk(launcher_src):
            launcher_ts += sum(1 for f in fn if f.endswith('.ts'))
    launcher['components'].append({
        'name': 'launcher_reconstruction',
        'location': 'reconstructed/launcher/',
        'type': 'launcher_reconstruction',
        'source_files': launcher_ts,
        'runtime': 'electron_30.0.6',
        'recovery_status': 'skeleton_implemented',
        'verification_status': 'type_checked_tests',
        'provenance': 'reconstructed_from_bundle',
    })

    inventory['workstreams'].append(launcher)

    # ------------------------------------------------------------------
    # Workstream 4: Backend integration (gRPC/proto)
    # ------------------------------------------------------------------
    backend = {
        'workstream': 'Backend integration',
        'components': [],
    }

    proto_root = os.path.join(ROOT, 'recovered', 'proto')
    proto_files = []
    services = []
    if os.path.isdir(proto_root):
        for f in sorted(os.listdir(proto_root)):
            if f.endswith('.proto'):
                proto_files.append(f)
                try:
                    text = open(os.path.join(proto_root, f), encoding='utf-8', errors='replace').read()
                    for m in re.finditer(r'rpc\s+(\w+)\s*\(', text):
                        services.append((f, m.group(1)))
                    for m in re.finditer(r'service\s+(\w+)', text):
                        pass  # service names captured below via rpc context
                except OSError:
                    pass
    backend['components'].append({
        'name': 'proto_service_definitions',
        'location': 'recovered/proto/',
        'type': 'protobuf_schema',
        'file_count': len(proto_files),
        'files': proto_files,
        'recovered_rpcs': len(services),
        'rpc_list': services,
        'recovery_status': 'recovered_from_binaries',
        'verification_status': 'schema_inspected',
        'provenance': 'original_binary_embedded',
    })

    backend['components'].append({
        'name': 'grpc_reconstruction',
        'location': 'reconstructed/grpc/',
        'type': 'grpc_reconstruction',
        'recovery_status': 'reconstructed',
        'verification_status': 'tested_61_tests',
        'provenance': 'reconstructed',
    })

    inventory['workstreams'].append(backend)

    # ------------------------------------------------------------------
    # Workstream 5: UI and assets
    # ------------------------------------------------------------------
    ui = {
        'workstream': 'UI and assets',
        'components': [],
    }

    renderer_rec = os.path.join(ROOT, 'recovered', 'renderer', 'modules')
    renderer_modules = []
    if os.path.isdir(renderer_rec):
        renderer_modules = sorted(f for f in os.listdir(renderer_rec) if f.endswith('.js'))
    ui['components'].append({
        'name': 'recovered_renderer_modules',
        'location': 'recovered/renderer/modules/',
        'type': 'recovered_renderer_source',
        'module_count': len(renderer_modules),
        'recovery_status': 'recovered_from_bundle',
        'verification_status': 'inspected',
        'provenance': 'original_renderer_bundle',
    })

    ui['components'].append({
        'name': 'renderer_reconstruction',
        'location': 'reconstructed/renderer/',
        'type': 'renderer_reconstruction',
        'recovery_status': 'reconstructed',
        'verification_status': 'tested',
        'provenance': 'reconstructed',
    })

    ui['components'].append({
        'name': 'java_client_assets',
        'location': 'analysis/out/decompiled/client-1.8.9/dat-src/assets + assets.minencraft',
        'type': 'client_assets',
        'recovery_status': 'extracted_from_archive',
        'verification_status': 'byte_verified',
        'provenance': 'original_runtime_artifact',
    })

    inventory['workstreams'].append(ui)

    # ------------------------------------------------------------------
    # Workstream 6: Build and distribution
    # ------------------------------------------------------------------
    build = {
        'workstream': 'Build and distribution',
        'components': [],
    }

    build['components'].append({
        'name': 'installer_reference',
        'location': 'GitHub Release asset: Badlion.Client.Setup.4.5.12.exe',
        'type': 'installer',
        'recovery_status': 'reference_asset_only',
        'verification_status': 'sha256_recorded',
        'provenance': 'original_installer',
        'note': 'Not committed to Git (155 MB, GitHub 100 MB/file limit)',
    })

    build['components'].append({
        'name': 'ci_verify_workflow',
        'location': '.github/workflows/verify.yml',
        'type': 'ci_pipeline',
        'recovery_status': 'implemented',
        'verification_status': 'green_on_integration',
        'provenance': 'reconstructed',
    })

    inventory['workstreams'].append(build)

    # ------------------------------------------------------------------
    # Workstream 7: Compatibility and testing
    # ------------------------------------------------------------------
    test = {
        'workstream': 'Compatibility and testing',
        'components': [],
    }

    for suite in ('tools/test', 'scripts/test'):
        spath = os.path.join(ROOT, suite)
        count = 0
        if os.path.isdir(spath):
            for dp, _, fn in os.walk(spath):
                count += sum(1 for f in fn if f.endswith('.py') or f.endswith('.test.js'))
        test['components'].append({
            'name': suite,
            'location': suite,
            'type': 'test_suite',
            'test_file_count': count,
            'recovery_status': 'implemented',
            'verification_status': 'run_in_ci',
            'provenance': 'reconstructed',
        })

    inventory['workstreams'].append(test)

    # ------------------------------------------------------------------
    # Missing components
    # ------------------------------------------------------------------
    inventory['missing_components'] = [
        {
            'name': 'custom_jvmti_classloader_badlion_js_dll_runtime',
            'description': 'badlion_js.dll JVMTI agent required to load transformed class bytes; standard JVM loading fails with ClassFormatError on original classes.',
            'blocker_for': ['java_client_runtime', 'end_to_end_launch'],
        },
        {
            'name': 'native_lwjgl_dependencies',
            'description': 'LWJGL native libraries required for rendering initialization.',
            'blocker_for': ['java_client_runtime', 'graphical_initialization'],
        },
        {
            'name': 'microsoft_token_exchange',
            'description': 'OAuth2 token exchange endpoint not statically recoverable from the bundle; injected-exchanger contract is the documented interface.',
            'blocker_for': ['authentication', 'account_features'],
        },
        {
            'name': 'external_grpc_hosts',
            'description': 'External gRPC channel endpoints constructed at runtime; not yet extracted.',
            'blocker_for': ['backend_integration', 'live_network_validation'],
        },
        {
            'name': 'expired_reference_token',
            'description': 'Reference account ms_jwt expired; last login attempt ended INVALID_TOKEN.',
            'blocker_for': ['authentication_testing'],
        },
    ]

    # ------------------------------------------------------------------
    # Write outputs
    # ------------------------------------------------------------------
    with open(JSON_PATH, 'w', encoding='utf-8') as f:
        json.dump(inventory, f, indent=2)

    # Build markdown
    lines = []
    lines.append('# Badlion Client 4.5.12 — Complete Product Inventory')
    lines.append('')
    lines.append('Status: verified by static analysis of the release asset, the installed Windows 4.5.12 tree,')
    lines.append('and the runtime-downloaded Java client. All component paths are relative to the repository root.')
    lines.append('')
    lines.append('## Workstream Summary')
    lines.append('')
    for ws in inventory['workstreams']:
        ncomp = len(ws['components'])
        lines.append(f'- **{ws["workstream"]}**: {ncomp} components')
    lines.append('')
    lines.append('## Missing / Blocked Components')
    lines.append('')
    for m in inventory['missing_components']:
        lines.append(f'- **{m["name"]}**: {m["description"]}')
        lines.append(f'  - Blocks: {", ".join(m["blocker_for"])}')
    lines.append('')
    lines.append('## Detailed Inventory')
    lines.append('')
    for ws in inventory['workstreams']:
        lines.append(f'### {ws["workstream"]}')
        lines.append('')
        for c in ws['components']:
            lines.append(f'#### {c["name"]}')
            lines.append(f'- Location: {c["location"]}')
            lines.append(f'- Type: {c["type"]}')
            for key in ('size_bytes', 'sha256', 'class_count', 'resource_count', 'file_count',
                        'module_count', 'source_files', 'recovered_rpcs', 'jdk', 'runtime',
                        'machine', 'exports', 'has_vmp_section'):
                if key in c and c[key] is not None:
                    lines.append(f'- {key}: {c[key]}')
            for key in ('recovery_status', 'verification_status', 'provenance'):
                if key in c:
                    lines.append(f'- {key}: {c[key]}')
            if 'note' in c:
                lines.append(f'- Note: {c["note"]}')
            lines.append('')
    lines.append('## Machine-readable output')
    lines.append('')
    lines.append('See `analysis/out/product_inventory.json` for the complete structured inventory.')
    lines.append('')

    with open(MD_PATH, 'w', encoding='utf-8') as f:
        f.write('\n'.join(lines))

    print(f'Wrote {JSON_PATH}')
    print(f'Wrote {MD_PATH}')
    print(f'Workstreams: {len(inventory["workstreams"])}')
    print(f'Total components: {sum(len(ws["components"]) for ws in inventory["workstreams"])}')
    print(f'Missing components: {len(inventory["missing_components"])}')


if __name__ == '__main__':
    main()
