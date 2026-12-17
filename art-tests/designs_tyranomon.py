# -*- coding: utf-8 -*-
"""Tyranomon - side profile traced from the generated Tyranomon sprite (tyranomon-v4).

Brick-red dinosaur with light-grey round belly, bright green dorsal plates along
the back and tail, blue eye, grey claws, tail extending right.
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
    ".....KKKGGGK............",  # 1
    "....KRRRRGGGK...........",  # 2
    "...KRRRRRRLGK...........",  # 3
    ".KKRRRESRRRGGK..........",  # 4  eye
    ".RRRRRRRRRDLGK..........",  # 5
    ".RRRRRRRRRSGGKK.........",  # 6
    ".RRRRRRRRSSKGGGK........",  # 7
    ".KKKKKKRRRRSGGKK........",  # 8
    ".....KRRRRSSKGGGK.......",  # 9
    "....KBHRRRSSSLGGK.......",  # 10
    "...KBBBBRRRSSSGGK.......",  # 11
    "...KBBBBBRRRSRKGGK......",  # 12
    "...KBBBRRRRRRRSLGKK.....",  # 13
    "...KBBBRRRRRRRSSGGGK....",  # 14
    "....KBBBBBKRRRSSRLGKK...",  # 15
    "....KBBBBBKRRSSSRRGGGK..",  # 16
    ".....KBBBBKRRRSRRRRLGRK.",  # 17
    "......KKBBBRRRRRRRRRRRK.",  # 18
    ".......KRRKKRRRKRRRRRK..",  # 19
    "......KRRRKKRRRKKKKKK...",  # 20
    ".......KKK.KBBRK........",  # 21
    "............KKK.........",  # 22
    "........................",  # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, closed happy eye arc
    g = b().shift(0, -1)
    g.fill(6, 2, 4, 3, "R")
    g.patch(6, 2, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: open roaring mouth with white teeth and red lower jaw
    g = b()
    g.patch(1, 8, [
        "KKKKKKK",
        "RWKWKRR",
        "RRRRRRK",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce eye, open fanged mouth (no fire)
    g = b().shift(-1, 0)
    g.fill(5, 3, 4, 3, "R")
    g.patch(5, 3, ["KKKK", "CEER", "KKKK"])
    g.patch(0, 8, [
        "KRRRRRRK.",
        "KWKWKWKW.",
        "KRRRRRRK.",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed with closed eyelid (eye after squash at row 6)
    g = b().squash(12)
    g.fill(6, 6, 4, 3, "R")
    g.patch(7, 6, ["KK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy eye, teardrop
    g = b().squash(12)
    g.fill(6, 6, 4, 3, "R")
    g.patch(7, 6, ["CE"])
    g.set(6, 8, "U").set(6, 9, "U").set(5, 9, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eye
    g = b().squash(12)
    g.fill(6, 6, 4, 3, "R")
    g.patch(6, 6, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "tyranomon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
