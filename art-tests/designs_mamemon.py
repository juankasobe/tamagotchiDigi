# -*- coding: utf-8 -*-
from redesign_core import R, Grid

PALETTE = {
    "K": "#181A24", "W": "#F7F9FC", "S": "#D5DCE6", "G": "#9EABC0",
    "R": "#E53935", "D": "#A31D1A", "B": "#37474F", "M": "#7A1620",
    "P": "#FF7A9A", "U": "#4FC3F7",
}

SPHERE = [
    R(24),
    R(24),
    R(8, "KKKKKKKK", 8),
    R(5, "K" + "WWW" + "S" * 7 + "GG" + "K", 5),
    R(4, "K" + "WWW" + "S" * 8 + "GGG" + "K", 4),
    R(3, "K" + "WWWW" + "S" * 9 + "GGG" + "K", 3),
    R(2, "K" + "WWWW" + "S" * 10 + "GGGG" + "K", 2),
    R(2, "K" + "WWW" + "S" * 11 + "GGGG" + "K", 2),
    R(2, "K" + "WWW" + "S" * 11 + "GGGG" + "K", 2),
    R(2, "K" + "WW" + "S" * 12 + "GGGG" + "K", 2),
    R(2, "K" + "WW" + "S" * 12 + "GGGG" + "K", 2),
    R(2, "K" + "WW" + "S" * 12 + "GGGG" + "K", 2),
    R(2, "K" + "WW" + "S" * 12 + "GGGG" + "K", 2),
    R(2, "K" + "W" + "S" * 13 + "GGGG" + "K", 2),
    R(2, "K" + "W" + "S" * 13 + "GGGG" + "K", 2),
    R(3, "K" + "W" + "S" * 11 + "GGGG" + "K", 3),
    R(4, "K" + "W" + "S" * 10 + "GGG" + "K", 4),
    R(6, "K" + "S" * 8 + "GG" + "K", 6),
    R(24),
    R(24),
    R(24),
    R(24),
    R(24),
    R(24),
]

LEFT_GLOVE = [
    ".KKK.",
    "KRRRK",
    "KWRRK",
    "KRRDK",
    ".KKK.",
]
RIGHT_GLOVE = [
    ".KKK.",
    "KRRRK",
    "KRRWK",
    "KDDRK",
    ".KKK.",
]
BOOT = [
    ".KKKK.",
    "KBBBBK",
    "KBSBBK",
    "KBSBBK",
    "KKKKKK",
]


def _base():
    g = Grid(SPHERE)
    # boots
    g.patch(4, 18, BOOT)
    g.patch(14, 18, BOOT)
    # boxing gloves
    g.patch(1, 10, LEFT_GLOVE)
    g.patch(18, 10, RIGHT_GLOVE)
    # eyes
    eye = ["KKK", "KWK", "KKK"]
    g.patch(8, 8, eye)
    g.patch(13, 8, eye)
    # open smile
    g.patch(8, 12, [
        "K______K",
        "_KMMMMK_",
        "__KPPK__",
    ])
    return g


BASE = _base().rows()


def _poses():
    b = lambda: Grid(BASE)
    out = {}
    out["IDLE_1"] = b()
    out["IDLE_2"] = b().shift(0, 1)

    # HAPPY: bounce up, closed arcs, wide grin
    g = b().shift(0, -1)
    g.fill(7, 7, 5, 4, "S")
    g.fill(13, 7, 5, 4, "S")
    arc = [".KK.", "K__K"]
    g.patch(7, 7, arc)
    g.patch(13, 7, arc)
    g.patch(7, 10, [
        "K________K",
        "_KMWWWWMK_",
        "_KMPPPPMK_",
        "__KMPPMK__",
        "___KKKK___",
    ])
    out["HAPPY"] = g

    # EAT: oversized chomping mouth
    g = b()
    g.patch(7, 11, [
        "K________K",
        "_KMMMMMMK_",
        "_KMPPPPMK_",
        "__KPPPPK__",
        "___KKKK___",
    ])
    out["EAT"] = g

    # ATTACK: lunge forward with a haymaker punch and angry brow
    g = b().shift(-1, 0)
    g.fill(7, 8, 5, 4, "S")
    g.fill(13, 8, 5, 4, "S")
    g.patch(7, 8, [
        "KKK",
        "KWR",
        "KKK",
    ])
    g.patch(13, 8, [
        "KKK",
        "RWK",
        "KKK",
    ])
    g.patch(8, 12, [
        "K______K",
        "KMMMMMMK",
        "KMKPPKMK",
        "_KKKKKK_",
    ])
    # extended left glove (after -1 shift it sits at x=0..4)
    g.fill(1, 9, 4, 6, "S")
    g.patch(1, 8, [
        ".KKKK.",
        "KRRRRK",
        "KWRRRK",
        "KRRRDK",
        "KRRDDK",
        ".KKKK.",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, shut eyes
    g = b().squash(12)
    g.fill(7, 10, 5, 4, "S")
    g.fill(13, 10, 5, 4, "S")
    g.patch(7, 11, ["KKKK"])
    g.patch(13, 11, ["KKKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy eyes, tears, frown
    g = b().squash(12)
    g.fill(7, 10, 5, 4, "S")
    g.fill(13, 10, 5, 4, "S")
    g.patch(7, 10, [
        "KKKK",
        "KKKK",
        "_KK_",
    ])
    g.patch(13, 10, [
        "KKKK",
        "KKKK",
        "_KK_",
    ])
    g.set(8, 14, "U").set(8, 15, "U").set(9, 14, "U")
    g.set(15, 14, "U").set(15, 15, "U")
    g.patch(8, 15, [
        "K______K",
        "_KKKKKK_",
    ])
    out["SAD"] = g

    # SICK: squashed, X eyes
    g = b().squash(12)
    g.fill(7, 10, 5, 4, "S")
    g.fill(13, 10, 5, 4, "S")
    x_eye = ["K__K", "_KK_", "_KK_", "K__K"]
    g.patch(7, 10, x_eye)
    g.patch(13, 10, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "mamemon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
