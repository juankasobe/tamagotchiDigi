# -*- coding: utf-8 -*-
from redesign_core import R, Grid

PALETTE = {
    "K": "#0D0F18", "N": "#28335C", "B": "#42548E", "P": "#1B1F38",
    "R": "#E53935", "W": "#EFF4FA", "M": "#9C1628", "U": "#4FC3F7",
}

BASE = [
    R(6, "KK", 8, "KK", 6),
    R(5, "KPK", 8, "KPK", 5),
    R(5, "KPK", "KNNNNNNK", "KPK", 5),
    R(7, "K" + "NNNNNNNN" + "K", 7),
    R(2, "KPPP", "K" + "NBNNNNNNNN" + "K", "PPPK", 2),
    R(1, "KPPPP", "K" + "NRRNNNNRRN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NRRNNNNRRN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NNNWWWWNNN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NNWWNNWWNN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NBNNRRNNBN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NBNNRRNNBN" + "K", "PPPPK", 1),
    R(1, "KPPPP", "K" + "NNNNRRNNNN" + "K", "PPPPK", 1),
    R(1, "KPPPP", 2, "K" + "NNRRNN" + "K", 2, "PPPPK", 1),
    R(1, "KPPPP", 1, "K" + "NBNNNNBN" + "K", 1, "PPPPK", 1),
    R(1, "KPPP", 2, "K" + "NBNNNNBN" + "K", 2, "PPPK", 1),
    R(1, "KPP", 2, "KNNNK", 2, "KNNNK", 2, "PPK", 1),
    R(1, "KPP", 2, "KBNBK", 2, "KBNBK", 2, "PPK", 1),
    R(1, "KP", 3, "KNNNK", 2, "KNNNK", 3, "PK", 1),
    R(1, "KP", 3, "KNNNK", 2, "KNNNK", 3, "PK", 1),
    R(1, "KP", 3, "KNNNK", 2, "KNNNK", 3, "PK", 1),
    R(6, "KNNNK", 2, "KNNNK", 6),
    R(6, "KWWWK", 2, "KWWWK", 6),
    R(6, "KWKWK", 2, "KWKWK", 6),
    R(24),
]


def _poses():
    b = lambda: Grid(BASE)
    out = {}
    out["IDLE_1"] = b()
    out["IDLE_2"] = b().shift(0, 1)

    # HAPPY: bounce, bright closed arcs, fanged grin
    g = b().shift(0, -1)
    g.fill(7, 4, 4, 2, "N")
    g.fill(13, 4, 4, 2, "N")
    arc = [".WW.", "W__W"]
    g.patch(7, 4, arc)
    g.patch(13, 4, arc)
    out["HAPPY"] = g

    # EAT: gaping fanged mouth
    g = b()
    g.patch(9, 7, [
        "WWRRWW",
        "WMMMMW",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, blazing slanted eyes, roaring fanged mouth
    g = b().shift(-1, 0)
    g.fill(7, 5, 3, 2, "N")
    g.fill(12, 5, 3, 2, "N")
    g.patch(7, 5, ["RRR", "_RR"])
    g.patch(12, 5, ["RRR", "RR_"])
    g.patch(8, 7, [
        "WRRRRW",
        "WMRRMW",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, shut white eyelids
    g = b().squash(12)
    g.fill(7, 7, 4, 2, "N")
    g.fill(13, 7, 4, 2, "N")
    g.patch(7, 8, ["WWWW"])
    g.patch(13, 8, ["WWWW"])
    out["SLEEP"] = g

    # SAD: squashed, droopy red eyes, tears
    g = b().squash(12)
    g.fill(8, 7, 2, 2, "N")
    g.fill(14, 7, 2, 2, "N")
    g.patch(8, 8, ["RR"])
    g.patch(14, 8, ["RR"])
    g.set(8, 9, "U").set(8, 10, "U").set(7, 10, "U")
    g.set(15, 9, "U")
    out["SAD"] = g

    # SICK: squashed, white X eyes
    g = b().squash(12)
    g.fill(7, 7, 3, 3, "N")
    g.fill(14, 7, 3, 3, "N")
    x_eye = ["W_W", "_W_", "W_W"]
    g.patch(7, 7, x_eye)
    g.patch(14, 7, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "devimon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
