# -*- coding: utf-8 -*-
import sys, importlib, os
from redesign_core import sheet, render, validate_sprite

ROOT = os.path.dirname(os.path.abspath(__file__))

MODULES = ["designs_baby", "designs_mid", "designs_heavy", "designs_rivals"]
POSES = ["IDLE_1", "IDLE_2", "HAPPY", "EAT", "ATTACK", "SLEEP", "SAD", "SICK"]


def load_species(modules=None):
    all_species = {}
    for m in (modules or MODULES):
        try:
            mod = importlib.import_module(m)
        except ModuleNotFoundError:
            continue
        for name, spec in mod.SPECIES.items():
            all_species[name] = spec
    return all_species


def main():
    modules = sys.argv[1:] or None
    species = load_species(modules)
    # 1) bases sheet
    items = []
    for name, spec in species.items():
        validate_sprite(spec["base"], spec["palette"])
        items.append((name.upper(), spec["base"], spec["palette"]))
    sheet(items, os.path.join(ROOT, "sheet-bases.png"), scale=11, cols=4)
    # 2) per-species pose sheets
    for name, spec in species.items():
        poses = spec["poses"]()
        items = []
        for p in POSES:
            rows = poses[p].rows()
            validate_sprite(rows, spec["palette"])
            items.append((p, rows, spec["palette"]))
        # distinctness check
        uniq = len({tuple(poses[p].rows()) for p in POSES})
        print(name, "poses unique:", uniq, "/", len(POSES),
              "pixels:", [sum(1 for r in poses[p].rows() for c in r if c != ".") for p in POSES])
        sheet(items, os.path.join(ROOT, "sheet-%s.png" % name), scale=11, cols=4)
        for p in POSES:
            for i, row in enumerate(poses[p].rows()):
                if len(row) != 24:
                    print("  BAD ROW", name, p, i, len(row))
    # 3) all-poses contact sheet
    allitems = []
    for name, spec in species.items():
        poses = spec["poses"]()
        for p in POSES:
            allitems.append(("%s %s" % (name, p), poses[p].rows(), spec["palette"]))
    sheet(allitems, os.path.join(ROOT, "sheet-all-poses.png"), scale=6, cols=8)
    print("loaded:", ", ".join(species.keys()))


if __name__ == "__main__":
    main()
