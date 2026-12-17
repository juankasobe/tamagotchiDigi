# -*- coding: utf-8 -*-
from redesign_core import R, Grid


def S(half):
    assert len(half) == 12, half
    return half + half[::-1]


def mir(p):
    return [row[::-1] for row in p]


# ─────────────────────────────── ANDROMON ───────────────────────────────
PAL_ANDROMON = {
    "K": "#121821", "S": "#CFD8DC", "M": "#78909C", "G": "#455A64",
    "B": "#29B6F6", "C": "#8CEBFF", "R": "#FF1744", "W": "#FFFFFF",
    "U": "#4FC3F7",
}

BASE_ANDROMON = [
    S("............"),
    S(".....KKKKKKK"),
    S("....KSSSSSSS"),
    S("...KSSSSSSSS"),
    S("...KSSSSSSSS"),
    S("...KSSSSSSSS"),
    S("...KSSSSSSSS"),
    S("...KSSSSSSSS"),
    S("...KSSSSSSSS"),
    S("....KSSSSSSS"),
    S("......KGGGGG"),
    S("......KSSSSS"),
    S("......KSSSSS"),
    S("......KSSSSS"),
    S("......KSSSSS"),
    S("......KGGGGG"),
    S("......KSSSK."),
    S("......KSSSK."),
    S("......KSSSK."),
    S("......KGGGK."),
    S(".....KSSSSSK"),
    S(".....KKKKKKK"),
    S("............"),
    S("............"),
]

SHOULDER = [
    ".KKKK.",
    "KSSSSK",
    "KSMMSK",
    ".KSSK.",
]
ARM = [
    ".KK.",
    "KSSK",
    "KSMK",
    "KSSK",
    ".KK.",
]


def _andromon_base():
    g = Grid(BASE_ANDROMON)
    # red visor eyes
    g.patch(4, 5, [
        "KKKKKKKKKKKKKKKK",
        "KRWRRKKKKKKRRWRK",
        "KKKKKKKKKKKKKKKK",
    ])
    # jaw grille mouth
    g.patch(6, 9, ["KSKKSKKSKKSK"])
    # shoulder pads and arms
    g.patch(1, 11, SHOULDER)
    g.patch(17, 11, mir(SHOULDER))
    g.patch(1, 15, ARM)
    g.patch(19, 15, ARM)
    # cyan chest cables and reactor core
    g.fill(8, 11, 1, 4, "B").fill(15, 11, 1, 4, "B")
    g.patch(9, 11, [
        "..BB..",
        ".BCCB.",
        ".BCCB.",
        "..BB..",
    ])
    # dark joint lines on feet
    g.set(8, 19, "M").set(15, 19, "M")
    return g


BASE_ANDROMON = _andromon_base().rows()


def _andromon_poses():
    b = lambda: Grid(BASE_ANDROMON)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce, red visor arcs, open smile
    g = b().shift(0, -1)
    g.fill(5, 4, 4, 3, "K").fill(15, 4, 4, 3, "K")
    g.patch(5, 4, [".RR.", "R__R"]).patch(15, 4, [".RR.", "R__R"])
    g.patch(6, 8, [
        "KKKKKKKKKKKK",
        "KGGGGGGGGGGK",
        "_KKKKKKKKKK_",
    ])
    out["HAPPY"] = g

    # EAT: jaw opens wide
    g = b()
    g.patch(6, 8, [
        "KKKKKKKKKKKK",
        "KSSSSSSSSSSK",
        "KGGGGGGGGGGK",
        "_KKKKKKKKKK_",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, glowing core, open mouth grille (no fire)
    g = b().shift(-1, 0)
    g.set(4, 6, "K").set(7, 6, "K")
    g.set(14, 6, "K").set(17, 6, "K")
    g.patch(9, 11, [
        "..BB..",
        ".BCCB.",
        ".BWWB.",
        "..BB..",
    ])
    g.patch(6, 8, [
        "KKKKKKKKKKKK",
        "KGGGGGGGGGGK",
        "_KKKKKKKKKK_",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, closed visor lids
    g = b().squash(12)
    g.fill(5, 8, 4, 1, "K").fill(15, 8, 4, 1, "K")
    g.fill(6, 8, 2, 1, "S").fill(16, 8, 2, 1, "S")
    out["SLEEP"] = g

    # SAD: squashed, droopy visor eyes, tears
    g = b().squash(12)
    g.fill(5, 8, 4, 1, "K").fill(15, 8, 4, 1, "K")
    g.patch(5, 8, ["RR__"]).patch(15, 8, ["__RR"])
    g.set(5, 10, "U").set(5, 11, "U").set(4, 11, "U")
    out["SAD"] = g

    # SICK: squashed, white X eyes
    g = b().squash(12)
    g.fill(5, 7, 4, 3, "K").fill(15, 7, 4, 3, "K")
    x_eye = ["S__S", "_SS_", "S__S"]
    g.patch(5, 7, x_eye).patch(15, 7, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "andromon": {"palette": PAL_ANDROMON, "base": BASE_ANDROMON, "poses": _andromon_poses},
}
