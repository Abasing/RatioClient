import os, subprocess

d = r'D:\Projects\WingClient\analysis\work\aux-test'
os.makedirs(d, exist_ok=True)
ext = '\\\\?\\' + os.path.join(d, 'aux.java')
print('ext path', ext)
try:
    with open(ext, 'w', encoding='utf-8') as f:
        f.write('package p; public class aux { public int x; }\n')
    print('created, normal exists?', os.path.exists(os.path.join(d, 'aux.java')))
except Exception as e:
    print('create failed', e)

javac = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
out = os.path.join(d, 'out')
os.makedirs(out, exist_ok=True)
for arg in [ext, '\\\\?\\' + os.path.join(d, 'aux.java')]:
    r = subprocess.run([javac, '-d', out, '-sourcepath', d, arg], capture_output=True, text=True)
    print('arg', repr(arg), 'rc', r.returncode, r.stdout.strip()[:200], r.stderr.strip()[:200])
