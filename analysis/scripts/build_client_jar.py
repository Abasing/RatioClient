import os
import sys
import zipfile

SRC = r'D:\Projects\WingClient\analysis\out\client\BLClient-1.8.9.decrypted.zip'
DST = r'D:\Projects\WingClient\analysis\work\build\BLClient-1.8.9.jar'


def main():
    src = zipfile.ZipFile(SRC)
    os.makedirs(os.path.dirname(DST), exist_ok=True)
    with zipfile.ZipFile(DST, 'w', zipfile.ZIP_DEFLATED) as out:
        for info in src.infolist():
            if info.filename.endswith('/'):
                continue
            data = src.read(info.filename)
            out.writestr(info, data)
    names = [n for n in zipfile.ZipFile(DST).namelist() if n.endswith('.class')]
    print('wrote', DST)
    print('class entries', len(names))


if __name__ == '__main__':
    main()
