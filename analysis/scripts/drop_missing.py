import os, subprocess, sys

WORK = r'D:\Projects\WingClient\analysis\work\javac-trial'
arg = os.path.join(WORK, 'sources.txt')
lines = [l.strip() for l in open(arg, encoding='utf-8') if l.strip()]
kept = [l for l in lines if os.path.isfile(l)]
print('kept', len(kept), 'dropped', len(lines) - len(kept))
for l in lines:
    if l not in kept:
        print('dropped:', l)
with open(arg, 'w', encoding='utf-8') as f:
    for l in kept:
        f.write(l + '\n')
javac = r'C:\Program Files\Java\jdk1.8.0_202\bin\javac.exe'
cpfile = os.path.join(WORK, 'cp.txt')
cp = [l.strip() for l in open(cpfile, encoding='utf-8') if l.strip()] if os.path.isfile(cpfile) else []
# rebuild cp from the script? instead read from javac.log? simpler: rerun classpath build inline
sys.exit(0)
