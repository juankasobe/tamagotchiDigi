# -*- coding: utf-8 -*-
"""Meramon - traced from the generated Meramon sprite (meramon-v3).

Stocky deep-orange/red flame humanoid, faceless flame head with top spikes,
no white eyes in the base sprite; poses add expressions and posture shifts.
ATTACK never draws fire projectiles (the game renders the fireball FX itself).
"""
from redesign_core import R, Grid

PALETTE = {
    "K": "#0A0503",  # crisp outline
    "O": "#F85808",  # flame orange
    "A": "#F8A028",  # bright orange
    "H": "#FFC858",  # hot yellow highlight
    "R": "#C80808",  # deep red flame
    "D": "#A82808",  # dark ember
    "W": "#FFFFFF",  # expression eyes in poses
    "U": "#4FC3F7",  # sad teardrop
}

BASE = [
    "........................",  # 0
    ".......KKKKKKKK.........",  # 1
    ".......KKOKOKRKK........",  # 2
    ".......KKROOAAAKK.......",  # 3
    "......KOORROOAAKK.......",  # 4
    "......KKORROOAAKK.......",  # 5
    ".......KKOOOOAKK........",  # 6
    ".....KKKKKOOROOKK.......",  # 7
    "....KKOOOOROROOAAK......",  # 8
    "....KKRRROOOOAAOAKK.....",  # 9
    "..KKKORRROOOOAAORKKK....",  # 10
    ".KKKKOOOOOOROAOROAKKK...",  # 11
    ".KKKKOOOKRRROOOKOOKOKK..",  # 12
    ".KKORROKKKRRROKKROAOKK..",  # 13
    "..KOOROKKROOOOKKRRAKK...",  # 14
    "...KOOOOKOOOOOAKOOAKK...",  # 15
    "....KOOKROORROAKOOOK....",  # 16
    ".....KKKOOOKROOAKKK.....",  # 17
    "......KRROOKROOAKK......",  # 18
    "......KRRROKOOROKK......",  # 19
    ".....KKROOKKKOROOKK.....",  # 20
    ".....KKKKKKKKKKKKKK.....",  # 21
    "......KKKKK.KKKKKK......",  # 22
    "........................",  # 23
]


def _poses():
    b = lambda: Grid(BASE)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce up, bright flame crest, happy closed eyes
    g = b().shift(0, -1)
    g.patch(8, 2, [".K.", "K_K"])
    g.patch(12, 2, [".K.", "K_K"])
    out["HAPPY"] = g

    # EAT: open blazing mouth with glowing core
    g = b()
    g.patch(9, 4, [
        "KKKKK",
        "KHRHK",
        "KKKKK",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce slanted white eyes (no fire drawn)
    g = b().shift(-1, 0)
    g.fill(7, 3, 3, 2, "A")
    g.patch(7, 3, ["WW_", "_WW"])
    g.fill(12, 3, 3, 2, "A")
    g.patch(12, 3, ["_WW", "WW_"])
    out["ATTACK"] = g

    # SLEEP: squashed, dimmed flame colors, closed eyes
    g = b().squash(12)
    g.fill(9, 4, 5, 2, "R")
    g.patch(8, 5, [".K.", "K_K"])
    g.patch(12, 5, [".K.", "K_K"])
    out["SLEEP"] = g

    # SAD: squashed, droopy white eyes, blue tears
    g = b().squash(12)
    g.fill(8, 5, 2, 2, "W")
    g.fill(12, 5, 2, 2, "W")
    g.set(8, 8, "U").set(8, 9, "U").set(7, 9, "U")
    g.set(14, 8, "U").set(14, 9, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eyes
    g = b().squash(12)
    g.patch(8, 5, ["K_K", "_K_", "K_K"])
    g.patch(12, 5, ["K_K", "_K_", "K_K"])
    out["SICK"] = g
    return out


SPECIES = {
    "meramon": {"palette": PALETTE, "base": BASE, "poses": _poses},
}
