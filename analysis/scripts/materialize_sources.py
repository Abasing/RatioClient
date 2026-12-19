import os
import re

SRC = r'D:\Projects\WingClient\analysis\work\stage3/sources.txt'
OUT = r'D:\Projects\WingClient\analysis\work\reconstructed\java-client'

PKG_RE = re.compile(r'^package\s+([\w.]+);', re.M)


def main():
    os.makedirs(OUT, exist_ok=True)
    with open(SRC, encoding='utf-8') as fh:
        for line in fh:
            p = line.strip()
            if not p:
                continue
            text = open(p, encoding='utf-8', errors='replace').read()
            m = PKG_RE.search(text)
            pkg = m.group(1) if m else 'mc'
            rel = pkg.replace('.', '/') if pkg != 'mc' else 'mc'
            d = os.path.join(OUT, rel)
            os.makedirs(d, exist_ok=True)
            base = os.path.basename(p)
            if base[:-5].lower() in {'con', 'prn', 'aux', 'nul', 'com1', 'com2', 'com3', 'com4', 'com5', 'com6', 'com7', 'com8', 'com9', 'lpt1', 'lpt2', 'lpt3', 'lpt4', 'lpt5', 'lpt6', 'lpt7', 'lpt8', 'lpt9'}:
                continue
            dest = os.path.join(d, base)
            with open(p, encoding='utf-8', errors='replace') as src, open(dest, 'w', encoding='utf-8', newline='') as out:
                out.write(src.read())


if __name__ == '__main__':
    main()
