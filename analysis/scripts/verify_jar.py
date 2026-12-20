import zipfile, os, tempfile, subprocess, shutil

z = zipfile.ZipFile(r'reconstructed/java-client/target/wing-client-java-4.5.12.jar')
tmp = tempfile.mkdtemp()
for name in ('net/badlion/a/ek.class', 'net/badlion/a/Yl.class', 'net/badlion/a/YC.class', 'Config.class'):
    z.extract(name, tmp)
javap = r'C:\Program Files\Java\jdk1.8.0_202\bin\javap.exe'
for name in ('net/badlion/a/ek.class', 'net/badlion/a/Yl.class', 'net/badlion/a/YC.class', 'Config.class'):
    p = os.path.join(tmp, *name.replace('/', os.sep).split(os.sep))
    r = subprocess.run([javap, '-p', p], capture_output=True, text=True)
    line = (r.stdout or r.stderr).splitlines()[0] if (r.stdout or r.stderr) else '(no output)'
    print(name, '->', line[:90])
shutil.rmtree(tmp, ignore_errors=True)
