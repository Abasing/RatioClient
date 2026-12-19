import zipfile, os, sys, collections

def check(zpath, outdir):
    z = zipfile.ZipFile(zpath)
    expected = set(n[:-6] for n in z.namelist() if n.endswith(".class"))
    produced = set()
    for root, dirs, files in os.walk(outdir):
        for f in files:
            if f.endswith(".java"):
                rel = os.path.relpath(os.path.join(root, f), outdir).replace("\\", "/")
                produced.add(rel[:-5])
    missing = sorted(expected - produced)
    extra = sorted(produced - expected)
    print("expected", len(expected), "produced", len(produced), "missing", len(missing), "extra", len(extra))
    print("missing sample:", missing[:40])
    print("extra sample:", extra[:20])
    nonempty = sum(1 for root, dirs, files in os.walk(outdir) for f in files if f.endswith(".java") and os.path.getsize(os.path.join(root, f)) > 0)
    print("nonempty", nonempty)

check(sys.argv[1], sys.argv[2])
