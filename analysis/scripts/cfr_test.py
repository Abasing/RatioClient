import os
import subprocess
import sys
import zipfile

ZIP = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
WORK = r'D:\Projects\WingClient\analysis\out\cfr-test'
JDK = r'C:\Users\Zamin\wing-ghidra-re\jdk25\jdk-25.0.5.1\bin\java.exe'
CFR = r'C:\Users\Zamin\wing-ghidra-re\tools\cfr-0.152.jar'

entries = [
    'net/badlion/a/cD.class',
    'net/badlion/a/hX.class',
    'net/badlion/a/do.class',
    'net/badlion/a/if.class',
    'net/badlion/a/dl.class',
    'net/badlion/a/dn.class',
    'net/badlion/a/awR.class',
    'net/badlion/a/awS.class',
    'net/badlion/a/awT.class',
    'net/badlion/a/anN.class',
    'net/badlion/a/aK.class',
    'net/badlion/a/aPR.class',
    'net/badlion/a/dE.class',
    'net/badlion/clientcommon/mods/render/do.class',
    'bln.class',
    'bgu.class',
]
z = zipfile.ZipFile(ZIP)
outdir = os.path.join(WORK, 'out')
for e in entries:
    if e not in z.namelist():
        print('missing', e)
        continue
    dst = os.path.join(WORK, 'classes', e)
    os.makedirs(os.path.dirname(dst), exist_ok=True)
    with open(dst, 'wb') as f:
        f.write(z.read(e))
    subprocess.run([JDK, '-jar', CFR, dst, '--renameillegalidents', 'true',
                    '--outputdir', outdir, '--silent', 'true'], check=False)
for dp, dn, fn in os.walk(outdir):
    for f in fn:
        print(os.path.join(dp, f))
