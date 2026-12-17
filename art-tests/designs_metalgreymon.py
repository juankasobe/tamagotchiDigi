# -*- coding: utf-8 -*-
"""MetalGreymon - side profile traced from the generated MetalGreymon sprite (metalgreymon-v2).

Chrome-grey horned helmet with tan horns/tusk and blue eye, bright red mane,
purple bat wing behind the head, orange body with blue tiger stripes, large
silver mechanical claw arm on the right, grey-white foot claws.
"""
from redesign_core import R, Grid

PALETTE = {
    "K": "#081018",  # crisp outline
    "S": "#C8C8C8",  # bright chrome
    "G": "#A8A8A8",  # mid chrome
    "M": "#787878",  # dark chrome
    "D": "#585868",  # deepest chrome shade
    "W": "#FFFFFF",  # white glints / wing eyes
    "H": "#A89868",  # tan horn
    "J": "#D8C898",  # cream tusk / claw highlight
    "P": "#4A44A8",  # bright purple wing
    "V": "#2A2A70",  # dark purple wing
    "R": "#B83818",  # dark red mane
    "F": "#E82820",  # bright red mane
    "O": "#F89818",  # orange body
    "A": "#FFB020",  # orange highlight
    "B": "#D86808",  # orange shadow
    "T": "#0A4090",  # dark blue tiger stripe
    "C": "#1878F0",  # bright blue eye / stripe
    "U": "#4FC3F7",  # sad teardrop
}

BASE = [
    "........................",  # 0
    "...................K....",  # 1
    ".........K........KHK...",  # 2
    "........KHKKKKKKKKKHK...",  # 3
    "........KHKMGGGMGMKHK...",  # 4
    "........KHMGGCKGGSHHK...",  # 5
    "..K.KK.KRMMMSTKMGGGMK...",  # 6
    ".KVKVVKKRRRMGGDGGGGGK...",  # 7
    ".KVWPVVVKRKMMGMGGMGMK...",  # 8
    "..KKKKWVKKFMKBHMGMMMK...",  # 9
    ".KKK.KVVKKBMBOOBJWHK....",  # 10
    ".BORK.KKKKDBOBOOOBK.....",  # 11
    ".KPOBKVVBRDBBBBKKKK.....",  # 12
    "..KBDKVBBBDMGMKDGMMK....",  # 13
    "..KBKKKBOBKMMGKMGGGSKK..",  # 14
    "...KKRTBODHKBKKBMMMKMGK.",  # 15
    "...KRRRTJDMGOBTKKKMMKK..",  # 16
    "....KRRBTHMBOBOK..KMK...",  # 17
    ".....KKOAORBRBOK...K....",  # 18
    ".....KOOOBKKBBBK.K......",  # 19
    ".....KOOOK.KBBOOKWK.....",  # 20
    "....KBJJASKKRBOSSK......",  # 21
    ".....KKKKK..KKKKK.......",  # 22
    "........................",  # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, closed happy eye arc (eye after shift at rows 4-5)
    g = b().shift(0, -1)
    g.fill(12, 4, 4, 3, "G")
    g.patch(12, 4, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: roaring maw open with white fangs
    g = b()
    g.patch(10, 11, [
        "KKKKKKKK",
        "KWKWKWKK",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, narrowed blue eye, fanged maw (no fire)
    g = b().shift(-1, 0)
    g.fill(11, 5, 4, 3, "G")
    g.patch(12, 5, ["CC"])
    g.patch(11, 6, ["KKKK"])
    g.patch(8, 11, [
        "KKKKKKKKK",
        "KWKWKWKK.",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed with closed eyelid (eye after squash at rows 7-8)
    g = b().squash(12)
    g.fill(12, 7, 4, 3, "G")
    g.patch(12, 8, ["KKKK"])
    out["SLEEP"] = g

    # SAD: squashed, droopy blue eye, teardrop
    g = b().squash(12)
    g.fill(12, 7, 4, 3, "G")
    g.patch(13, 7, ["CC"])
    g.set(12, 10, "U").set(12, 11, "U").set(11, 11, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eye
    g = b().squash(12)
    g.fill(12, 7, 4, 3, "G")
    g.patch(12, 7, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "metalgreymon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
