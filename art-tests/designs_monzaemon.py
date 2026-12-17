# -*- coding: utf-8 -*-
from redesign_core import R, Grid

PALETTE = {
    "K": "#21170E", "L": "#FFE57F", "Y": "#FFC107", "D": "#D18E00",
    "W": "#FFF8E1", "P": "#FF80AB", "M": "#7A4A14", "U": "#4FC3F7",
}

PLAIN = [
    R(24),
    R(24),
    R(24),
    R(7, "KKKKKKKKKK", 7),
    R(5, "K" + "LL" + "Y" * 8 + "DD" + "K", 5),
    R(4, "K" + "LL" + "Y" * 10 + "DD" + "K", 4),
    R(3, "K" + "LLL" + "Y" * 10 + "DDD" + "K", 3),
    R(2, "K" + "LL" + "Y" * 14 + "DD" + "K", 2),
    R(2, "K" + "LL" + "Y" * 14 + "DD" + "K", 2),
    R(2, "K" + "L" + "Y" * 15 + "DD" + "K", 2),
    R(2, "K" + "L" + "Y" * 15 + "DD" + "K", 2),
    R(2, "K" + "Y" * 16 + "DD" + "K", 2),
    R(2, "K" + "Y" * 16 + "DD" + "K", 2),
    R(3, "K" + "Y" * 14 + "DD" + "K", 3),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(4, "K" + "YYY" + "W" * 8 + "DDD" + "K", 4),
    R(6, "K" + "YYYYY" + "WW" + "DDD" + "K", 6),
    R(24),
    R(24),
    R(24),
]

EAR_L = [
    ".KKKK.",
    "KLLYYK",
    "KLYDYK",
    "KLYDYK",
    "KYYDYK",
    ".KYYK.",
]
EAR_R = [
    ".KKKK.",
    "KYYLLK",
    "KYYDLK",
    "KYYDLK",
    "KYYDDK",
    ".KYYK.",
]
ARM_L = [
    ".KKK.",
    "KLLYK",
    "KLYYK",
    "KYYYK",
    "KPPPK",
    ".KKK.",
]
ARM_R = [
    ".KKK.",
    "KYYLK",
    "KYYYK",
    "KYYYK",
    "KPPPK",
    ".KKK.",
]
FOOT_L = [
    ".KKKK.",
    "KYYYYK",
    "KYPPYK",
    "KKKKKK",
]
FOOT_R = [
    ".KKKK.",
    "KYYDYK",
    "KYPPYK",
    "KKKKKK",
]


def _base():
    g = Grid(PLAIN)
    g.patch(1, 1, EAR_L)
    g.patch(17, 1, EAR_R)
    # muzzle
    g.patch(9, 9, ["WWWWWW"])
    g.patch(8, 10, ["WWWWWWWW"])
    g.patch(8, 11, ["WWWKKWWW"])
    g.patch(8, 12, ["WWWKKWWW"])
    g.patch(9, 13, ["WWKKWW"])
    g.patch(9, 14, ["WKWWKW"])
    # eyes
    g.patch(5, 10, ["KK", "KK"])
    g.patch(17, 10, ["KK", "KK"])
    # arms
    g.patch(1, 14, ARM_L)
    g.patch(18, 14, ARM_R)
    # feet
    g.patch(4, 19, FOOT_L)
    g.patch(14, 19, FOOT_R)
    return g


BASE = _base().rows()


def _poses():
    out = {}
    out["IDLE_1"] = Grid(BASE)
    out["IDLE_2"] = Grid(BASE).shift(0, 1)

    # HAPPY: bounce, closed happy arcs, rosy cheeks
    g = Grid(BASE).shift(0, -1)
    g.fill(4, 8, 4, 4, "Y")
    g.fill(16, 8, 3, 4, "Y")
    arc = [".K.", "K_K"]
    g.patch(4, 9, arc)
    g.patch(16, 9, arc)
    g.fill(3, 11, 2, 1, "P")
    g.fill(19, 11, 2, 1, "P")
    out["HAPPY"] = g

    # EAT: wide open mouth with tongue
    g = Grid(BASE)
    g.patch(8, 12, [
        "WKKKKKKW",
        "WKMMMMKW",
        "_WKPPKW_",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, angry eyes, roaring mouth
    g = Grid(BASE).shift(-1, 0)
    g.fill(3, 9, 4, 3, "Y")
    g.fill(16, 9, 4, 3, "Y")
    g.patch(3, 9, [
        "KK__",
        "_KK_",
    ])
    g.patch(16, 9, [
        "__KK",
        "_KK_",
    ])
    g.patch(7, 11, [
        "WKKKKKKW",
        "KWMMMMWK",
        "KWMWWMWK",
        "_WKKKKW_",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, shut eyes
    g = Grid(BASE).squash(12)
    g.fill(4, 11, 4, 4, "Y")
    g.fill(16, 11, 4, 4, "Y")
    g.patch(4, 12, ["KKKK"])
    g.patch(16, 12, ["KKKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy eyes, tears, frown
    g = Grid(BASE).squash(12)
    g.fill(4, 11, 4, 4, "Y")
    g.fill(16, 11, 4, 4, "Y")
    g.patch(4, 12, [
        "KKKK",
        "_KK_",
    ])
    g.patch(16, 12, [
        "KKKK",
        "_KK_",
    ])
    g.set(5, 15, "U").set(5, 16, "U").set(6, 15, "U")
    g.set(17, 15, "U").set(17, 16, "U")
    g.patch(9, 16, ["KWKKWK"])
    out["SAD"] = g

    # SICK: squashed, X eyes
    g = Grid(BASE).squash(12)
    g.fill(3, 11, 5, 5, "Y")
    g.fill(16, 11, 5, 5, "Y")
    x_eye = ["K__K", "_KK_", "_KK_", "K__K"]
    g.patch(4, 11, x_eye)
    g.patch(16, 11, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "monzaemon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
