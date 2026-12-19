import collections
import csv
import json
import os
import zipfile

BASE = r'D:\Projects\WingClient\analysis\out\decompiled\client-1.8.9'
DAT = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
BIN = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9-bin.decrypted.zip'
JAR = r'C:\Users\Zamin\AppData\Roaming\.minecraft\versions\BLClient\PRODUCTION4\1.8.9\BLClient.jar'

ROLE_RULES = [
    ('net/badlion/a/', 'obfuscated-core'),
    ('net/badlion/client/tweaker/', 'launchwrapper-tweaker'),
    ('net/badlion/client/mods/', 'client-mods'),
    ('net/badlion/client/', 'client-wrapper'),
    ('net/badlion/clientcommon/main/', 'bootstrap'),
    ('net/badlion/clientcommon/hooks/', 'classloading-hooks'),
    ('net/badlion/clientcommon/redirect/', 'gl-redirect-hooks'),
    ('net/badlion/clientcommon/type/transformer/', 'asm-transformers'),
    ('net/badlion/clientcommon/mods/render/', 'render-mods'),
    ('net/badlion/clientcommon/mods/misc/skyblockaddons/', 'skyblockaddons'),
    ('net/badlion/clientcommon/mods/importer/', 'mod-config-importer'),
    ('net/badlion/clientcommon/mods/misc/replay/', 'replay-effects'),
    ('net/badlion/clientcommon/emotes/', 'emotes'),
    ('net/badlion/clientcommon/type/cosmetics/', 'cosmetics-dto'),
    ('net/badlion/clientcommon/type/chat/', 'chat-message-attachments'),
    ('net/badlion/clientcommon/manager/buffer/', 'gl-buffer-manager'),
    ('net/badlion/clientcommon/manager/survey/', 'survey-tutorial'),
    ('net/badlion/clientcommon/cef/', 'cef-integration'),
    ('net/badlion/clientcommon/util/', 'utilities'),
    ('net/badlion/clientcommon/event/', 'event-model'),
    ('net/badlion/clientcommon/', 'clientcommon-other'),
    ('net/hypixel/modapi/', 'hypixel-modapi'),
    ('net/hypixel/data/', 'hypixel-data-types'),
    ('com/mlomb/freetypejni/', 'freetype-jni'),
    ('net/minecraft/', 'patched-minecraft'),
    ('org/cef/browser/', 'cef-browser'),
]


def role_of(class_name):
    for prefix, role in ROLE_RULES:
        if class_name.startswith(prefix):
            return role
    if '/' not in class_name:
        return 'default-package-minecraft'
    return 'other'


def load_map(tree):
    p = os.path.join(BASE, tree, '_manifest.json')
    return {it['entry']: it['extracted'] for it in json.load(open(p, encoding='utf-8'))}


dmap = load_map('dat-src')
bmap = load_map('bin-src')
zj = zipfile.ZipFile(JAR)
jar_info = {i.filename: i for i in zj.infolist() if i.filename.endswith('.class')}

rows = []
for archive, path, smap in [('dat', DAT, dmap), ('bin', BIN, bmap)]:
    z = zipfile.ZipFile(path)
    for name in sorted(n for n in z.namelist() if n.endswith('.class')):
        cls = name[:-6]
        pkg = cls.rsplit('/', 1)[0] if '/' in cls else '(default)'
        simple = cls.rsplit('/', 1)[-1]
        src = smap.get(cls + '.java', '')
        ji = jar_info.get(name)
        if ji is None:
            jar_state = 'absent'
        elif ji.file_size > 100:
            jar_state = 'replaces-real'
        else:
            jar_state = 'replaces-stub'
        rows.append({
            'archive': archive,
            'class_entry': name,
            'package': pkg,
            'class_name': simple,
            'role': role_of(cls),
            'dat_source': src if archive == 'dat' else '',
            'bin_source': src if archive == 'bin' else '',
            'jar_class': jar_state,
        })

out = os.path.join(BASE, 'class_inventory.tsv')
with open(out, 'w', encoding='utf-8', newline='') as f:
    w = csv.DictWriter(f, fieldnames=list(rows[0].keys()), delimiter='\t')
    w.writeheader()
    w.writerows(rows)
print('wrote', out, len(rows))
by = collections.Counter((r['archive'], r['role']) for r in rows)
for (a, role), c in sorted(by.items()):
    print(a, role, c)
