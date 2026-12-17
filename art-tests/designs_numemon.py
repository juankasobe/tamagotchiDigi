# -*- coding: utf-8 -*-
from redesign_core import R, Grid

PALETTE = {
    "K": "#162413", "L": "#B4F08A", "G": "#6CC24A", "D": "#3E8228",
    "W": "#FFFFFF", "R": "#D92638", "P": "#FF6E91", "M": "#6B1530",
    "U": "#4FC3F7",
}

BASE = [
    R(24),
    R(3, "KKKKKK", 6, "KKKKKK", 3),
    R(3, "KWWWWK", 6, "KWWWWK", 3),
    R(3, "KWRRWK", 6, "KWRRWK", 3),
    R(3, "KWRRWK", 6, "KWRRWK", 3),
    R(3, "KWWWWK", 6, "KWWWWK", 3),
    R(3, "KKKKKK", 6, "KKKKKK", 3),
    R(4, "KGGK", 8, "KGGK", 4),
    R(4, "KGGK", 8, "KGGK", 4),
    R(4, "K" + "LL" + "G" * 10 + "DDK", 4),
    R(3, "K" + "LL" + "G" * 12 + "DDK", 3),
    R(2, "K" + "LL" + "G" * 14 + "DDK", 2),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(1, "K" + "LL" + "G" * 16 + "DDK", 1),
    R(2, "K" + "LL" + "G" * 14 + "DDK", 2),
    R(4, "KK" + "G" * 12 + "KK", 4),
    R(24),
]


def _base():
    g = Grid(BASE).patch(6, 14, [
        "KKPPPPPPPPKK",
        "KPPPPPPPPPPK",
        "KPPWWWWWWPPK",
        "KPMMMMMMMMPK",
        "KPMMPPPPMMPK",
        "_KPPPPPPPPK_",
        "__KKKKKKKK__",
    ])
    return g


def _eyes(g, pat):
    g.patch(3, 1, pat)
    g.patch(15, 1, pat)
    return g


def _poses():
    b = _base
    out = {}
    out["IDLE_1"] = b()
    out["IDLE_2"] = b().shift(0, 1)

    happy_eye = [
        "KKKKKK", "KWWWWK", "KWKKWK", "KKWWKK", "KWWWWK", "KKKKKK",
    ]
    g = b().shift(0, -1)
    g.patch(3, 0, happy_eye)
    g.patch(15, 0, happy_eye)
    g.patch(6, 13, [
        "KPPPPPPPPPPK",
        "KPWWWWWWWWPK",
        "KPPPPPPPPPPK",
        "KPMMPPPPMMPK",
        ".KPPPPPPPPK.",
        "..KKKKKKKK..",
    ])
    out["HAPPY"] = g

    # EAT: huge open mouth with tongue flopping out
    g = b()
    g.patch(6, 14, [
        "KKPPPPPPPPKK",
        "KPPPPPPPPPPK",
        "KPWWWWWWWWPK",
        "KPMMMMMMMMPK",
        "KPMWPPPPWMPK",
        "KPMMMMMMMMPK",
        "KPPMMMMMMPPK",
        ".KPPPPPPPPK.",
    ])
    g.patch(10, 22, ["PPPPPP"])
    out["EAT"] = g

    # ATTACK: lunge left, furious red glare, roaring fanged mouth
    g = b().shift(-1, 0)
    g.patch(2, 1, [
        "KKKKKK", "KRRRRK", "KMRRMK", "KRRRRK", "KWWWWK", "KKKKKK",
    ])
    g.patch(14, 1, [
        "KKKKKK", "KRRRRK", "KMKRRK", "KRRRRK", "KWWWWK", "KKKKKK",
    ])
    g.patch(5, 14, [
        "KKKPPPPPPPPK",
        "KKPPPPPPPPPK",
        "KPWWWWWWWWPK",
        "KPMWWMMWMMPK",
        "KPPMMMMMMPPK",
        "KPMMPPPPMMPK",
        ".KPPPPPPPPK.",
        "..KKKKKKKK..",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, eyes shut, lips relaxed
    g = b().squash(12)
    shut = ["KKKKKK", "KWWWWK", "KWWWWK", "KKKKKK", "KWWWWK", "KKKKKK"]
    g.patch(3, 3, shut)
    g.patch(15, 3, shut)
    g.patch(6, 16, [
        "KKPPPPPPPPKK",
        "KPPPPPPPPPPK",
        "KPPWWWWWWPPK",
        "KPMMMMMMMMPK",
        ".KPPPPPPPPK.",
        "..KKKKKKKK..",
    ])
    out["SLEEP"] = g

    # SAD: half-lidded eyes, tears, drooping lips
    g = b().squash(12)
    lid = ["KKKKKK", "KKKKKK", "KWWWWK", "KWRRWK", "KWRRWK", "KKKKKK"]
    g.patch(3, 3, lid)
    g.patch(15, 3, lid)
    g.set(5, 9, "U").set(5, 10, "U").set(4, 11, "U")
    g.set(17, 9, "U").set(17, 10, "U")
    g.patch(6, 17, [
        "KPKKKKKKKKPK",
        "KPPWWWWWWPPK",
        "KPMMMMMMMMPK",
        ".KPPPPPPPPK.",
        "..KKKKKKKK..",
    ])
    out["SAD"] = g

    # SICK: dizzy X eyes
    g = b().squash(12)
    x_eye = [
        "KKKKKK", "KWKKWK", "KKWWKK", "KKWWKK", "KWKKWK", "KKKKKK",
    ]
    g.patch(3, 3, x_eye)
    g.patch(15, 3, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "numemon": {"palette": PALETTE, "base": _base().rows(), "poses": _poses},
}
