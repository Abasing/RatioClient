import subprocess, os, sys
javac = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
d = r'D:\Projects\WingClient\analysis\work\argtest'
os.makedirs(d, exist_ok=True)
open(os.path.join(d, 'argtest1.java'), 'w').write('public class argtest1 {}\n')
argf = os.path.join(d, 'list.txt')
open(argf, 'w').write(os.path.join(d, 'argtest1.java') + '\n')
out = os.path.join(d, 'out')
cmd = [javac, '-d', out, '@' + argf]
print(cmd)
r = subprocess.run(cmd, capture_output=True, text=True)
print(r.returncode)
print(r.stdout)
print(r.stderr)
