import os
import sys

parent = r'D:\\Projects\\WingClient'
src = os.path.join(parent, 'WingClient')


def exists_ci(path):
    if not os.path.exists(path):
        return False
    d, b = os.path.split(path)
    try:
        for f in os.listdir(d):
            if f.lower() == b.lower():
                return True
    except Exception:
        return False
    return False


def main():
    if not os.path.isdir(src):
        print('source dir missing:', src)
        sys.exit(1)
    gitdir = os.path.join(src, '.git')
    dest_git = os.path.join(parent, '.git')
    if os.path.exists(gitdir):
        os.rename(gitdir, dest_git)
        print('moved .git ->', dest_git)
    else:
        print('.git not found at', gitdir)
    entries = sorted(os.listdir(src))
    for entry in entries:
        if entry == '.git':
            continue
        srcpath = os.path.join(src, entry)
        destpath = os.path.join(parent, entry)
        if os.path.isdir(srcpath):
            # directory: merge contents (os.rename fails if dest dir exists)
            if exists_ci(destpath):
                print('dir collision:', entry, '->', destpath)
                # copy tree
                import shutil
                shutil.move(srcpath, destpath)
            else:
                os.rename(srcpath, destpath)
                print('moved dir', entry)
        else:
            if exists_ci(destpath):
                # case-insensitive collision; remove existing and move new
                if os.path.exists(destpath):
                    os.remove(destpath)
                os.rename(srcpath, destpath)
                print('replaced (case-insensitive):', entry)
            else:
                os.rename(srcpath, destpath)
                print('moved file', entry)
    # remove src if empty
    try:
        os.rmdir(src)
        print('removed empty src dir')
    except OSError as e:
        print('src not empty:', e)


if __name__ == '__main__':
    main()
