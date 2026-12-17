# -*- coding: utf-8 -*-
"""Tyranomon - traced from the generated Tyranomon sprite (tyranomon-v2).

Chunky upright brick-red dinosaur facing left, boxy light-grey belly with a red
arm and white claws, bright green square dorsal plates along the back, blue eye,
grey-white claws on the feet, tail extending to the lower right.
"""
from redesign_core import R, Grid

PALETTE = {
    "K": "#242424",  # crisp outline
    "R": "#C83828",  # brick red skin
    "H": "#DE5A3C",  # light red highlight
    "D": "#8E2B1B",  # dark red shade
    "G": "#306C23",  # green dorsal plates
    "L": "#4F9A33",  # light green plate highlight
    "B": "#B8B8B8",  # light grey belly / claws
    "M": "#7A7E86",  # mid grey shade
    "S": "#484858",  # dark grey shade
    "E": "#4898B8",  # blue eye
    "C": "#9ED8F0",  # light blue eye glint
    "W": "#F8F8F8",  # white teeth
    "U": "#4FC3F7",  # sad teardrop
}

BASE = [
    "........................",  # 0
    "........KKKKKK..GGG.....",  # 1
    ".......KRRRRRRK.LGG.....",  # 2
    ".....KKKRRRKKKRRK.......",  # 3
    "...KKRRRRKKESRRRKGGG....",  # 4  eye row
    "...KKRRRRKKESRRRKGGG....",  # 5
    ".KKRRRRSRRRRRRSSKLGG....",  # 6  snout
    ".KKKKKKKKRRRSSSSSK......",  # 7  mouth line
    "...KRRRRRRRRRRRRKKGGG...",  # 8
    "...KRRRRRRRRRRRRKKGGG...",  # 9
    "....KKKKKKKRRSSSSKLLG...",  # 10
    ".......KRRRRRRRRSKKK....",  # 11
    "....KKKRBBBBKKRRRKKK....",  # 12 belly
    "....KKKRBBBBKKRRRKKK....",  # 13
    "...KBKKBBBBKBRRRRRKKKKK.",  # 14 arm / tail
    "...KRKKBBBBKRBRRKRKKRRK.",  # 15
    "....KKKBBBBBKKKKRRSSRK..",  # 16
    "....KKKBBBBBKKKKRRSSRK..",  # 17
    "...KKRRKBBBBBRKKRRRRK...",  # 18
    ".KKBKRRRKKKKKKBBKBKKBK..",  # 19 feet / claws
    ".KKKKKKKKKK..KKKKKKKKK..",  # 20
    "........................",  # 21
    "........................",  # 22
    "........................",  # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, closed happy eye arc (eye after shift at rows 4-5)
    g = b().shift(0, -1)
    g.fill(10, 4, 4, 2, "R")
    g.patch(10, 4, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: open mouth with white fangs and red lower jaw
    g = b()
    g.patch(1, 7, [
        "KKKKKKKKKK",
        "KWKWKWKRRR",
        "KRRRRRRRRR",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce narrow eye, roaring fanged mouth (no fire)
    g = b().shift(-1, 0)
    g.fill(9, 5, 4, 2, "R")
    g.patch(9, 5, ["KKKK", "_CC_"])
    g.patch(0, 7, [
        "KKKKKKKKKK",
        "KWKWKWKRRR",
        "KRRRRRRRRR",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed with closed eyelid (eye after squash at rows 7-8)
    g = b().squash(12)
    g.fill(10, 7, 4, 2, "R")
    g.patch(10, 8, ["KKKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy eye, teardrop
    g = b().squash(12)
    g.fill(10, 7, 4, 2, "R")
    g.patch(11, 7, ["ES"])
    g.set(6, 10, "U").set(6, 11, "U").set(5, 11, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eye
    g = b().squash(12)
    g.fill(10, 7, 4, 2, "R")
    g.patch(10, 7, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "tyranomon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
