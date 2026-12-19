import subprocess

repo = r'D:\\Projects\\WingClient\\WingClient'


def main():
    r = subprocess.run(['git', 'ls-files'], capture_output=True, text=True, cwd=repo)
    files = r.stdout.splitlines()
    print('tracked files:', len(files))
    tops = {}
    for f in files:
        top = f.split('/')[0] if '/' in f else f
        tops[top] = tops.get(top, 0) + 1
    for k, v in sorted(tops.items()):
        print(k, v)
    print('sample:')
    for f in files[:20]:
        print(f)


if __name__ == '__main__':
    main()
