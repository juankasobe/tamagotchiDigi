# -*- coding: utf-8 -*-
"""Greymon - traced from the generated Greymon sprite (greymon-v2 / g2-greymon).

Chunky side profile facing left: brown horned skull helmet with red eye, tan
teeth band, orange body with blue tiger stripes, tail sweeping up on the right,
grey-white claws.
"""
from redesign_core import Grid

PALETTE = {
    "K": "#0A0A0A",  # crisp outline
    "B": "#4A2A1A",  # brown skull helmet
    "L": "#6B4A38",  # light brown helmet highlight
    "J": "#C8A46A",  # tan tail highlight
    "E": "#F01010",  # red eye
    "T": "#F88808",  # orange body
    "H": "#FFB040",  # orange highlight
    "D": "#C84808",  # orange shadow
    "S": "#0A4090",  # dark blue tiger stripe
    "P": "#0868E8",  # bright blue tiger stripe
    "C": "#C8C8C8",  # grey claws
    "W": "#F8F8F8",  # white claws / teeth
    "R": "#C8241C",  # red tongue
    "U": "#4FC3F7",  # sad teardrop
}

BASE = [
    "........................",  # 0
    "..KKK........KKK........",  # 1
    ".KKKKKKKKKKKKKKK........",  # 2
    ".KKKKKKKLLKKKLLK........",  # 3
    ".KKKKBKLBBBLBBKK........",  # 4
    ".KKKKKBBBKKKKKK.........",  # 5
    ".KLKLBKBDEKBBKK.........",  # 6  red eye
    ".KBBBBBBKBLKSKK.........",  # 7
    ".KLBBBBBBBLLDKK.........",  # 8
    ".KLBBBBKDTTTDK......KK..",  # 9
    ".KKWKWKTTTTTDKK...KKKKK.",  # 10 teeth / snout
    "..KKKHHTSSDDSDKK.KKTJTK.",  # 11
    "...KKKKKKDKPDTKKKKPTDKK.",  # 12
    "...KTKKKKTTTTTTTKTTSKK..",  # 13
    "..KKTWTKKTDTKTTDSTTDK...",  # 14 arm claw
    "..KKKKKKKTTKKKWDDDSKK...",  # 15
    "..KKKKKKDTTTSSTDDDTK....",  # 16
    "...KKKKTTDTDTLTDKKK.....",  # 17
    "......KKDDKDKKTTDK......",  # 18
    ".....KKTTDDKKKTDDKK.....",  # 19
    "....KCCCTDDKKTTTTTK.....",  # 20 grey foot claws
    "....KKKKKKKKKKKKKKK.....",  # 21
    ".....KKKKKK.KKKKKK......",  # 22
    "........................",  # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, closed happy eye arc (eye after shift at row 5 col 9)
    g = b().shift(0, -1)
    g.fill(8, 5, 3, 2, "B")
    g.patch(8, 5, [".K.", "K_K"])
    out["HAPPY"] = g

    # EAT: open mouth with white fangs and red tongue / lower jaw
    g = b()
    g.patch(0, 10, [
        "KKKKKKKK",
        "KWKWKRRR",
        "KRRRRRRK",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce narrowed red eye, fanged roaring maw (no fire)
    g = b().shift(-1, 0)
    g.fill(7, 6, 3, 2, "B")
    g.patch(7, 6, ["EE", "KK"])
    g.patch(0, 10, [
        "KKKKKKKK",
        "KWKWKRRR",
        "KRRRRRRK",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed with closed eyelid (eye after squash at row 8 col 9)
    g = b().squash(12)
    g.fill(8, 8, 3, 2, "B")
    g.patch(8, 9, ["KKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy red eye, teardrop
    g = b().squash(12)
    g.fill(8, 8, 3, 2, "B")
    g.patch(9, 8, ["E"])
    g.set(8, 10, "U").set(8, 11, "U").set(7, 11, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eye
    g = b().squash(12)
    g.fill(8, 8, 3, 2, "B")
    g.patch(8, 8, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "greymon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
