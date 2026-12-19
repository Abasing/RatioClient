import subprocess

repo = r'D:\\Projects\\WingClient'
r = subprocess.run(['git', 'diff', '--cached', '--name-only'], capture_output=True, text=True, cwd=repo)
staged = r.stdout.splitlines()
tops = {}
for f in staged:
    top = f.split('/')[0]
    tops.setdefault(top, []).append(f)
for t, v in sorted(tops.items()):
    print(t, len(v))
    for x in v[:10]:
        print('   ', x)
