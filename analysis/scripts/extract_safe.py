"""Extract a Vineflower output zip to a Windows-safe directory tree.

The Badlion client uses Java identifiers that differ only by case
(e.g. net/badlion/a/A and net/badlion/a/a). Windows cannot store both
files in one directory, so colliding basenames get every uppercase ASCII
letter prefixed with '^'. A manifest maps extracted paths back to the
original zip entry names.
"""
import json
import os
import re
import sys
import zipfile

RESERVED = {"con", "prn", "aux", "nul"} | {f"com{i}" for i in range(1, 10)} | {f"lpt{i}" for i in range(1, 10)}
INVALID_RE = re.compile(r'[<>:"|?*]')


def escape_component(name):
    return "".join("^" + c if "A" <= c <= "Z" else c for c in name)


def is_problem(name):
    stem = name.rsplit(".", 1)[0].lower()
    return name != name.rstrip(" .") or stem in RESERVED or bool(INVALID_RE.search(name))


def main(src, dst):
    z = zipfile.ZipFile(src)
    names = z.namelist()
    # Build directory/file prefix sets for case-insensitive collision detection per parent dir.
    by_parent = {}
    for n in names:
        parent, sep, base = n.rpartition("/")
        by_parent.setdefault(parent.lower(), []).append((parent, base, n))
    # Detect directory-component collisions: compare each full directory path against others case-insensitively.
    all_dirs = set()
    for n in names:
        parts = n.split("/")[:-1]
        for i in range(1, len(parts) + 1):
            all_dirs.add("/".join(parts[:i]))
    dir_groups = {}
    for d in all_dirs:
        dir_groups.setdefault(d.lower(), set()).add(d)
    colliding_dirs = {d for g in dir_groups.values() if len(g) > 1 for d in g}

    planned = []
    for n in names:
        parent, _, base = n.rpartition("/")
        # Escape colliding directory components first.
        parent_out_parts = []
        if parent:
            parts = parent.split("/")
            for i in range(1, len(parts) + 1):
                prefix = "/".join(parts[:i])
                comp = parts[i - 1]
                if prefix in colliding_dirs:
                    comp = escape_component(comp)
                parent_out_parts.append(comp)
        parent_out = "/".join(parent_out_parts)

        group = by_parent[parent.lower()]
        lower_same = [b for _, b, _ in group if b.lower() == base.lower()]
        need_escape = len(lower_same) > 1
        base_out = escape_component(base) if need_escape else base
        # Reserved device names or trailing dots/spaces: always escape problematic basenames.
        if is_problem(base_out):
            base_out = escape_component(base_out)
            if is_problem(base_out):
                base_out = "_" + base_out
        out = (parent_out + "/" if parent_out else "") + base_out
        planned.append((n, out))

    # Verify uniqueness case-insensitively.
    seen = {}
    for orig, out in planned:
        key = out.lower()
        if key in seen:
            raise SystemExit(f"collision remains: {orig} vs {seen[key]} -> {out}")
        seen[key] = orig

    os.makedirs(dst, exist_ok=True)
    manifest = []
    for orig, out in planned:
        data = z.read(orig)
        target = os.path.join(dst, out.replace("/", os.sep))
        os.makedirs(os.path.dirname(target), exist_ok=True)
        with open(target, "wb") as f:
            f.write(data)
        manifest.append({"entry": orig, "extracted": out})
    with open(os.path.join(dst, "_manifest.json"), "w", encoding="utf-8") as f:
        json.dump(manifest, f, indent=0)
    escaped = sum(1 for m in manifest if os.path.basename(m["entry"]) != os.path.basename(m["extracted"]))
    print(f"extracted {len(manifest)} entries to {dst}; renamed {escaped} colliding/protected basenames")


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
