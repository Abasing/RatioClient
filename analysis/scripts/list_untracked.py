import subprocess

repo = r'D:\\Projects\\WingClient'
r = subprocess.run(['git', 'ls-files', '--others', '--exclude-standard'], capture_output=True, text=True, cwd=repo)
files = r.stdout.splitlines()
print('untracked count', len(files))
tot = 0
for f in files:
    try:
        tot += 1
    except Exception:
        pass
print('total untracked', len(files))
for f in files[:50]:
    print(f)
