#!/usr/bin/env python3
"""Decompile targeted classes from the OnStream DEX files to snippets.

Usage:
  dex_decompile.py [-o OUTDIR] Class1 Class2 ...
Class names use descriptor form (LAB/He;) or dotted form (com.community.newroom.X).
Output: OUTDIR/<classname_with_slashes_replaced>.java
"""
import logging
import re
import sys
from pathlib import Path

logging.basicConfig(level=logging.ERROR)

from androguard.misc import AnalyzeDex
from androguard.decompiler.decompiler import DecompilerDAD

ROOT = Path(__file__).resolve().parents[2]
DEXDIR = ROOT / "re_artifacts" / "decoded"


def main():
    args = sys.argv[1:]
    outdir = ROOT / "re_artifacts" / "jadx" / "snippets"
    if args and args[0] == "-o":
        outdir = Path(args[1])
        args = args[2:]
    if not args:
        print(__doc__)
        sys.exit(2)
    outdir.mkdir(parents=True, exist_ok=True)

    wanted = set()
    for a in args:
        a = a.strip()
        if a.startswith("L") and a.endswith(";"):
            wanted.add(a)
        else:
            wanted.add("L" + a.replace(".", "/") + ";")

    found = {}
    for p in sorted(DEXDIR.glob("classes*.dex")):
        h, dex, dx = AnalyzeDex(str(p))
        dec = DecompilerDAD(dex, dx)
        for c in dex.get_classes():
            if c.get_name() in wanted:
                try:
                    src = dec.get_source_class(c)
                except Exception as e:
                    src = f"// decompile error: {e}\n"
                found[c.get_name()] = (p.name, src)
        missing = wanted - set(found)
        if not missing:
            break

    for name, (dexname, src) in found.items():
        fn = outdir / (name.strip("L;").replace("/", "_") + ".java")
        header = f"// class: {name}\n// dex: {dexname}\n// decompiled with androguard {__import__('androguard').__version__} DecompilerDAD\n\n"
        fn.write_text(header + src)
        print(f"wrote {fn} ({len(src)} bytes)")
    for name in wanted - set(found):
        print(f"NOT FOUND: {name}", file=sys.stderr)


if __name__ == "__main__":
    main()
