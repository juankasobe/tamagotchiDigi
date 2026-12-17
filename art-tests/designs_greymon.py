# -*- coding: utf-8 -*-
"""Greymon - side profile traced from the generated Greymon sprite (greymon-v2).

Brown horned skull helmet with red eye, tan jaw/teeth, orange body with blue
tiger stripes, tail sweeping up on the right, grey-white claws.
"""
from redesign_core import R, Grid

PALETTE = {
    "K": "#150E0C",  # crisp outline
    "B": "#5C3A2A",  # brown skull helmet
    "N": "#3A2219",  # dark brown helmet shade
    "L": "#80543C",  # light brown helmet highlight
    "J": "#D9B98A",  # tan jaw / teeth band
    "E": "#F01414",  # red eye
    "T": "#F88808",  # orange body
    "H": "#FFB040",  # orange highlight
    "D": "#C84808",  # orange shadow
    "S": "#0A4090",  # dark blue tiger stripe
    "P": "#0868E8",  # bright blue tiger stripe
    "C": "#C8C8C8",  # grey claws
    "W": "#F8F8F8",  # white claws / teeth
    "U": "#4FC3F7",  # sad teardrop
}

BASE = [
    R(24),                                                      # 0
    R(2, "KBK", 8, "KBK", 8),                                   # 1  horn tips
    R(1, "KBBKKKKKKKKKKBBK", 7),                                # 2
    R(1, "KBBK", 1, "KKKKKK", 1, "KBBK", 7),                    # 3
    R(1, "K", "B" * 16, "K", 5),                                # 4  helmet top
    R(1, "K", "BBLL", "B" * 11, "NN", "K", 4),                  # 5
    R(1, "K", "BBBBB", "KEEK", "BBBBBB", "NN", "K", 4),         # 6  red eye
    R(1, "K", "BBBBB", "KEEK", "BBBBB", "NNN", "K", 4),         # 7
    R(1, "K", "B" * 14, "NNN", "K", 4),                         # 8
    R(1, "K", "J" * 12, "NN", "K", 7),                          # 9  tan jaw
    R(1, "K", "JWJWJWKJKJKJ", "NN", "K", 7),                    # 10 teeth band
    # ---- torso / arm / tail / legs (traced from generated sprite) ----
    R(4, "K", "HHTSSDDSD", "KK", 1, "KKTHTK", 1),               # 11
    R(4, "K", "TSTPTSTTD", "KKKK", "PTDKK", 1),                 # 12
    R(4, "K", "TTSTHTTSTPK", "K", "TTSKK", 2),                  # 13 (pattern 11 chars)
    R(2, "KWWK", 1, "TSTHTTST", "K", "TTDSKK", 2),              # 14 arm claw
    R(2, "KWWK", 1, "TSTHTTST", "K", "HDDDSK", 2),              # 15
    "..KKKKKKDTTTSSTDDDTK....",                                 # 16
    "...KKKKTTDTDTHTDKKK.....",                                 # 17
    "......KKDDKDKKTTDK......",                                 # 18
    ".....KKTTDDKKKTDDKK.....",                                 # 19
    "....KCCCTDDKKTTTTTK.....",                                 # 20
    "....KKKKKKKKKKKKKKK.....",                                 # 21
    ".....KKKKKK.KKKKKK......",                                 # 22
    R(24),                                                      # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, closed happy eye arc
    g = b().shift(0, -1)
    g.fill(7, 5, 4, 3, "B")
    g.patch(7, 5, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: jaw drops open showing teeth (dark mouth gap between jaws)
    g = b()
    g.patch(1, 9, [
        "KJJJJJJJJJJJJNNK.......",
        "KKKKKKKKKKKKKKKK.......",
        "KJJWJWJWJWJWJNK........",
        "KKKKKKKKKKKKKKK........",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce narrowed eye, roaring fanged maw (no fire)
    g = b().shift(-1, 0)
    g.fill(6, 5, 4, 3, "B")
    g.patch(6, 5, ["KKKK", "_KEE", "__KK"])
    g.patch(0, 9, [
        "KJJWJWJWJWJWJNNK.......",
        "KKKKKKKKKKKKKKKK.......",
        "KJJWJWJWJWJWJNK........",
        "KKKKKKKKKKKKKKK........",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed with closed eyelid (eye after squash at rows 8-9)
    g = b().squash(12)
    g.fill(7, 8, 4, 3, "B")
    g.patch(7, 9, ["KKKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy eye, teardrop
    g = b().squash(12)
    g.fill(7, 8, 4, 3, "B")
    g.patch(8, 8, ["EE"])
    g.set(7, 10, "U").set(7, 11, "U").set(6, 11, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eye
    g = b().squash(12)
    g.fill(7, 8, 4, 3, "B")
    g.patch(7, 8, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "greymon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
