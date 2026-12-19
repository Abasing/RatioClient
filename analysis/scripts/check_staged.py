import subprocess

repo = r'D:\\Projects\\WingClient'
r = subprocess.run(['git', 'diff', '--cached', '--name-only'], capture_output=True, text=True, cwd=repo)
staged = r.stdout.splitlines()
print('staged count', len(staged))
bad = [
    'analysis/work/aux-test/aux.java',
    'analysis/work/stage3/s03405/auX.java',
    'analysis/work/stage3/s03409/auX.java',
    'analysis/work/stage3/s03411/auX.java',
    'analysis/work/stage3/s03431/aux.java',
    'analysis/work/stage3/s03435/aux.java',
    'analysis/work/stage3/s03437/aux.java',
]
for b in bad:
    print(b, 'staged' if b in staged else 'not staged')
r2 = subprocess.run(['git', 'status', '--short'], capture_output=True, text=True, cwd=repo)
out = r2.stdout
lines = [l for l in out.splitlines() if l.strip()]
print('status lines', len(lines))
for l in lines[:40]:
    print(l)
