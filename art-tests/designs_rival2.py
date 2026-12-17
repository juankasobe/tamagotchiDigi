# -*- coding: utf-8 -*-
from redesign_core import R, Grid


def S(half):
    assert len(half) == 12, half
    return half + half[::-1]


def mir(p):
    return [row[::-1] for row in p]


# ─────────────────────────────── OGREMON ────────────────────────────────
PAL_OGREMON = {
    "K": "#12200F", "G": "#55A646", "L": "#7FD36A", "D": "#336E2A",
    "W": "#F5F3EB", "H": "#CFC8B4", "R": "#E53935", "B": "#A9713B",
    "T": "#FF6B8A", "M": "#5A1420", "U": "#4FC3F7",
}

BASE_OGREMON = [
    S("............"),
    S("...KWWKKWWK."),
    S("..KWWKKWWWWW"),
    S("..KWHWWWWWWW"),
    S("..KWWWWWWWWW"),
    S("..KKKKKKKKKK"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KLGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("...KGGGGGGGG"),
    S("....KGGGGGGG"),
    S(".....KGGGGGG"),
    S(".....KGGGGGG"),
    S(".....KBBBBBB"),
    S(".....KBBBBBB"),
    S(".....KBBBBBB"),
    S("......KKKKKK"),
    S("............"),
    S("............"),
]

CLUB = [
    ".KK.",
    "KWWK",
    "KWHK",
    "KWWK",
    "KWWK",
    "KWHK",
    "KWWK",
    "KWWK",
    "KWHK",
    "KWWK",
    "KWWK",
    "KWHK",
    "KWWK",
    "KWWK",
    ".KK.",
]

FIST_L = [
    ".KKK",
    "KGGK",
    "KGLK",
    "KGGK",
    ".KK.",
]


def _ogremon_base():
    g = Grid(BASE_OGREMON)
    # eyes: red with white shine and angry brow
    g.patch(5, 10, ["KKKK", "KRWK", "KRRK", "KKKK"])
    g.patch(15, 10, ["KKKK", "KWRK", "KRRK", "KKKK"])
    g.set(5, 9, "K").set(6, 9, "K").set(7, 9, "K")
    g.set(18, 9, "K").set(17, 9, "K").set(16, 9, "K")
    # nose
    g.set(11, 12, "K").set(12, 12, "K")
    # tusked underbite mouth
    g.patch(6, 13, [
        "_KKKKKKKKKK_",
        "KWWKMMMMKWWK",
        "KWWMMMMMMWWK",
        "_KKKKKKKKKK_",
    ])
    # leopard loincloth spots
    g.patch(6, 19, ["BKBKBBBBKBKB"])
    g.patch(6, 20, ["BBBBKBBKBBBB"])
    # wild hair sideburns
    g.patch(1, 6, ["KWW", "KWW", "KWW", ".KK"])
    g.patch(20, 6, ["WWK", "WWK", "WWK", "KK."])
    # bone club + right fist
    g.patch(19, 2, CLUB)
    g.patch(18, 14, [".KKK", "KGGK", "KGLK", "KGGK", ".KK."])
    # left fist
    g.patch(1, 14, FIST_L)
    # feet with white claws
    g.patch(5, 20, ["KGGK", "KGGK", "KWWK"])
    g.patch(15, 20, ["KGGK", "KGGK", "KWWK"])
    return g


BASE_OGREMON = _ogremon_base().rows()


def _ogremon_poses():
    b = lambda: Grid(BASE_OGREMON)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce, closed arc eyes, big open grin with tongue
    g = b().shift(0, -1)
    g.fill(5, 9, 4, 4, "G").fill(15, 9, 4, 4, "G")
    g.patch(5, 10, [".KK.", "K__K"]).patch(15, 10, [".KK.", "K__K"])
    g.patch(6, 12, [
        "KKKKKKKKKKKK",
        "KWWWWWWWWWWK",
        "KWMMMMMMMMWK",
        "KWMTTTTTTMWK",
        "_KKKKKKKKKK_",
    ])
    out["HAPPY"] = g

    # EAT: huge chomping maw
    g = b()
    g.patch(6, 12, [
        "_KKKKKKKKKK_",
        "KWWWWWWWWWWK",
        "KWKWWWWWWKWK",
        "KWMMMMMMMMWK",
        "KWMTTTTTTMWK",
        "_KKKKKKKKKK_",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, fierce brows, roaring tusked maw (no fire)
    g = b().shift(-1, 0)
    g.set(4, 9, "K").set(5, 9, "K").set(6, 9, "K")
    g.set(17, 9, "K").set(16, 9, "K").set(15, 9, "K")
    g.patch(6, 13, [
        "KKKKKKKKKKKK",
        "KWWKMMMMKWWK",
        "KWMMMMMMMMWK",
        "KWKTTTTTTKWK",
        "_KKKKKKKKKK_",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, closed eyelids
    g = b().squash(12)
    g.fill(5, 12, 4, 3, "G").fill(15, 12, 4, 3, "G")
    g.fill(6, 13, 2, 1, "K").fill(16, 13, 2, 1, "K")
    out["SLEEP"] = g

    # SAD: squashed, droopy red eyes, tears
    g = b().squash(12)
    g.fill(5, 12, 4, 4, "G").fill(15, 12, 4, 4, "G")
    g.patch(5, 12, [".KK.", "KRRK", ".KK."])
    g.patch(15, 12, [".KK.", "KRRK", ".KK."])
    g.set(5, 16, "U").set(5, 17, "U").set(4, 17, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eyes
    g = b().squash(12)
    g.fill(5, 12, 4, 3, "G").fill(15, 12, 4, 3, "G")
    x_eye = ["K__K", "_KK_", "K__K"]
    g.patch(5, 12, x_eye).patch(15, 12, x_eye)
    out["SICK"] = g
    return out


# ────────────────────────────── KUWAGAMON ───────────────────────────────
PAL_KUWAGAMON = {
    "K": "#1F0E0E", "R": "#D93829", "L": "#FF6E5E", "D": "#8C1D18",
    "S": "#E0E6ED", "M": "#8894A3", "Y": "#FFEB3B", "W": "#CFE8FF",
    "U": "#4FC3F7",
}

BASE_KUWAGAMON = [
    S("............"),
    S("..........KK"),
    S(".......KKKWW"),
    S("......KSSSKW"),
    S(".....KSSSSKW"),
    S("....KSSSSSKW"),
    S("...KSSSSSSKW"),
    S("..KSSSSSSSKW"),
    S("..KSSKKKKKKK"),
    S("..KSSKRRRRRR"),
    S("..KSSKRRRRRR"),
    S("..KSSKRRRRRR"),
    S("..KKKKRRRRRR"),
    S("..KRRRRRRRRR"),
    S("..KLRRRRRRRR"),
    S("..KRRRRRRRRR"),
    S("...KRRRRRRRR"),
    S("....KRRRRRRR"),
    S(".....KRRRRRR"),
    S("......KRRRRR"),
    S(".......KKKKK"),
    S("............"),
    S("............"),
    S("............"),
]

LEG_UPPER = [".KKK", "KRRK", "KRMK", ".KK."]
LEG_MID = [".KK.", "KRRK", "KRMK", ".KK."]
LEG_LOW = ["KRRK", "KRMK", ".KK."]


def _kuwagamon_base():
    g = Grid(BASE_KUWAGAMON)
    # big yellow eyes
    g.patch(7, 9, ["KKKK", "KYYK", "KYYK", "KKKK"])
    g.patch(13, 9, ["KKKK", "KYYK", "KYYK", "KKKK"])
    # six legs
    g.patch(1, 13, LEG_UPPER)
    g.patch(19, 13, mir(LEG_UPPER))
    g.patch(1, 16, LEG_MID)
    g.patch(19, 16, mir(LEG_MID))
    g.patch(2, 19, LEG_LOW)
    g.patch(18, 19, mir(LEG_LOW))
    return g


BASE_KUWAGAMON = _kuwagamon_base().rows()


def _kuwagamon_poses():
    b = lambda: Grid(BASE_KUWAGAMON)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce, closed bright arcs, open smile
    g = b().shift(0, -1)
    g.fill(7, 8, 4, 4, "R").fill(13, 8, 4, 4, "R")
    g.patch(7, 9, [".KK.", "K__K"]).patch(13, 9, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: mandibles open wide, mouth munching
    g = b()
    g.patch(9, 14, [
        ".KKKKKK.",
        "KRRRRRRK",
        "KRRKKRRK",
        ".KKKKKK.",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, slanted glowing eyes, mandibles snap forward (no fire)
    g = b().shift(-1, 0)
    g.fill(6, 9, 4, 4, "R").fill(12, 9, 4, 4, "R")
    g.patch(6, 9, ["KKKK", "KYYK", "KKYK", "KKKK"])
    g.patch(12, 9, ["KKKK", "KYYK", "KYYK", "KKKK"])
    out["ATTACK"] = g

    # SLEEP: squashed, closed eyelids
    g = b().squash(12)
    g.fill(7, 12, 4, 3, "R").fill(13, 12, 4, 3, "R")
    g.fill(7, 13, 4, 1, "K").fill(13, 13, 4, 1, "K")
    out["SLEEP"] = g

    # SAD: squashed, droopy eyes, tears
    g = b().squash(12)
    g.fill(7, 12, 4, 4, "R").fill(13, 12, 4, 4, "R")
    g.patch(7, 12, [".KK.", "KYYK", "KYYK", ".KK."])
    g.patch(13, 12, [".KK.", "KYYK", "KYYK", ".KK."])
    g.set(7, 16, "U").set(7, 17, "U").set(6, 17, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eyes
    g = b().squash(12)
    g.fill(7, 12, 4, 3, "R").fill(13, 12, 4, 3, "R")
    x_eye = ["Y__Y", "_YY_", "Y__Y"]
    g.patch(7, 12, x_eye).patch(13, 12, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "ogremon": {"palette": PAL_OGREMON, "base": BASE_OGREMON, "poses": _ogremon_poses},
    "kuwagamon": {"palette": PAL_KUWAGAMON, "base": BASE_KUWAGAMON, "poses": _kuwagamon_poses},
}
