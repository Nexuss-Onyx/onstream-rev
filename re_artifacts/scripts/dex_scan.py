#!/usr/bin/env python3
"""Targeted DEX scanner for OnStream RE.

Usage:
  dex_scan.py classes [regex]        - list class names matching regex
  dex_scan.py methods <class_regex>  - list methods of matching classes
  dex_scan.py strings <regex>        - string constants matching regex
  dex_scan.py source <class_exact>   - decompile source of one class (androguard decompiler)
  dex_scan.py grep <regex>           - classes whose name OR string constants match
"""
import re
import sys
from androguard.core.dex import DEX
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
DEXDIR = ROOT / "re_artifacts" / "decoded"

_cache = None


def load_all():
    global _cache
    if _cache is None:
        dexes = []
        for p in sorted(DEXDIR.glob("classes*.dex")):
            dexes.append((p.name, DEX(p.read_bytes())))
        _cache = dexes
    return _cache


def class_names(dex):
    return [c.get_name() for c in dex.get_classes()]


def main():
    if len(sys.argv) < 3:
        print(__doc__)
        sys.exit(2)
    cmd, arg = sys.argv[1], sys.argv[2]
    pat = re.compile(arg, re.I)
    out = []
    for name, dex in load_all():
        if cmd == "classes":
            for cn in class_names(dex):
                if pat.search(cn):
                    out.append(cn)
        elif cmd == "strings":
            for s in dex.get_strings():
                if pat.search(s):
                    out.append(f"[{name}] {s}")
        elif cmd == "methods":
            for c in dex.get_classes():
                if pat.search(c.get_name()):
                    out.append(f"== {c.get_name()}")
                    for m in c.get_methods():
                        out.append(f"   {m.get_name()}{m.get_descriptor()}")
        elif cmd == "grep":
            for c in dex.get_classes():
                hit = pat.search(c.get_name())
                if not hit:
                    try:
                        for m in c.get_methods():
                            code = m.get_code()
                            if code is None:
                                continue
                            for ins in code.get_bc().get_instructions():
                                if ins.get_name().startswith("const-string"):
                                    v = ins.get_output()
                                    if pat.search(v):
                                        hit = True
                                        break
                        if hit:
                            break
                    except Exception:
                        continue
                if hit:
                    out.append(c.get_name())
        elif cmd == "source":
            from androguard.misc import AnalyzeDex  # not used; use simple approach
            for cn in class_names(dex):
                if cn == arg:
                    for c in dex.get_classes():
                        if c.get_name() == arg:
                            print(f"// source from {name}: {cn}")
                            print(c.get_source())
                            return
            print(f"class not found: {arg}", file=sys.stderr)
            sys.exit(1)
    for line in out:
        print(line)


if __name__ == "__main__":
    main()
