# -*- coding: utf-8 -*-
from redesign_core import R, Grid


def S(half):
    assert len(half) == 12, half
    return half + half[::-1]


# ─────────────────────────────── BETAMON ────────────────────────────────
PAL_BETAMON = {
    "K": "#102018", "G": "#3EB85A", "L": "#7FE07E", "D": "#1F7A3A",
    "R": "#F2542D", "H": "#FF9A3C", "Y": "#FFE066", "W": "#FFFFFF",
    "E": "#D92638", "M": "#8C1A2B", "U": "#4FC3F7",
}

BASE_BETAMON = [
    S("............"),
    S("............"),
    S("..........KK"),
    S(".........KRR"),
    S("........KRHR"),
    S(".......KRHHR"),
    S("......KRRHRR"),
    S(".....KRRRRRR"),
    S("....KKKKKKKK"),
    S("...KGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("..KGGGGGGGGG"),
    S("...KGGGGGGGG"),
    S("....KKKKKKKK"),
    S("............"),
    S("............"),
]


def _betamon_base():
    g = Grid(BASE_BETAMON)
    # red eyes with white shine
    g.patch(4, 10, [".KK.", "KWEK", "KEEK", ".KK."])
    g.patch(16, 10, [".KK.", "KEWK", "KEEK", ".KK."])
    g.set(4, 9, "K").set(5, 9, "K").set(19, 9, "K").set(18, 9, "K")
    # wide fanged grin
    g.patch(6, 14, [
        "KKKKKKKKKKKK",
        "KWWKWKKWKWWK",
        "_KKKKKKKKKK_",
    ])
    # yellow belly
    for y, half in [
        (17, ".........YYY"),
        (18, ".......YYYYY"),
        (19, ".......YYYYY"),
        (20, "........YYYY"),
    ]:
        g.patch(0, y, [S(half)])
    # side flippers with white claws
    g.patch(1, 14, [".KKK", "KGGK", "KGLK", "KGGK", "KWWK", ".KK."])
    g.patch(19, 14, ["KKK.", "KGGK", "KLGK", "KGGK", "KWWK", ".KK."])
    return g


BASE_BETAMON = _betamon_base().rows()


def _betamon_poses():
    b = lambda: Grid(BASE_BETAMON)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce, closed arc eyes, open smile
    g = b().shift(0, -1)
    g.fill(4, 9, 4, 4, "G").fill(16, 9, 4, 4, "G")
    g.patch(4, 10, [".KK.", "K__K"]).patch(16, 10, [".KK.", "K__K"])
    g.patch(6, 13, [
        "_KKKKKKKKKK_",
        "KWWWWWWWWWWK",
        "KWMMMMMMMMWK",
        "_KKKKKKKKKK_",
    ])
    out["HAPPY"] = g

    # EAT: munching open mouth
    g = b()
    g.patch(6, 13, [
        "_KKKKKKKKKK_",
        "KWWWWWWWWWWK",
        "KWKKWWWWKKWK",
        "KWWMMMMMMWWK",
        "_KKKKKKKKKK_",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, angry brows, roaring fanged maw (no fire)
    g = b().shift(-1, 0)
    g.set(4, 9, "K").set(5, 9, "K").set(6, 9, "G")
    g.set(18, 9, "K").set(17, 9, "K").set(16, 9, "G")
    g.patch(5, 13, [
        "KKKKKKKKKKKK",
        "KWKWWKKWWKWK",
        "KWWMMMMMMWWK",
        "KWKWWWWWWKWK",
        "_KKKKKKKKKK_",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, closed eyelids
    g = b().squash(12)
    g.fill(4, 12, 4, 3, "G").fill(16, 12, 4, 3, "G")
    g.fill(5, 13, 2, 1, "K").fill(17, 13, 2, 1, "K")
    out["SLEEP"] = g

    # SAD: squashed, droopy eyes, tears
    g = b().squash(12)
    g.fill(4, 12, 4, 4, "G").fill(16, 12, 4, 4, "G")
    g.patch(4, 12, [".KK.", "KEEK", ".KK."])
    g.patch(16, 12, [".KK.", "KEEK", ".KK."])
    g.set(4, 16, "U").set(4, 17, "U").set(3, 17, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eyes
    g = b().squash(12)
    g.fill(4, 12, 4, 3, "G").fill(16, 12, 4, 3, "G")
    x_eye = ["K__K", "_KK_", "K__K"]
    g.patch(4, 12, x_eye).patch(16, 12, x_eye)
    out["SICK"] = g
    return out


# ─────────────────────────────── GAZIMON ────────────────────────────────
PAL_GAZIMON = {
    "K": "#161321", "P": "#9685D4", "L": "#C6B9F2", "D": "#5B4B99",
    "W": "#F7F5FF", "Y": "#FFD54F", "N": "#2A2338", "M": "#FF7A9A",
    "U": "#4FC3F7",
}

BASE_GAZIMON = [
    S("............"),
    S(".....KK....."),
    S("....KLPK...."),
    S("...KLPPDK..."),
    S("..KLLPPDDK.."),
    S("..KLPPDDKKKK"),
    S("...KKKKKKKKK"),
    S("...KPPPPPPPP"),
    S("...KLPPPPPPP"),
    S("...KLPPPPPPP"),
    S("...KPPPPPPPP"),
    S("...KPPPPPPPP"),
    S("...KPPPPPPPP"),
    S("...KPPPPPPPP"),
    S("....KPPPPPPP"),
    S("....KPPPPPPP"),
    S(".....KPPPPPP"),
    S(".....KPPPPPP"),
    S(".....KPPPPPP"),
    S(".....KPPPPPP"),
    S(".....KPPPPPP"),
    S("....KKKKKKKK"),
    S("............"),
    S("............"),
]
BASE_GAZIMON[21] = S(".....KKKKKKK")


def _gazimon_base():
    g = Grid(BASE_GAZIMON)
    # big fierce yellow eyes
    g.patch(5, 10, ["KKKK", "KWYK", "KNYK", "KKKK"])
    g.patch(15, 10, ["KKKK", "KYYK", "KYNK", "KKKK"])
    # white muzzle with dark nose
    g.patch(8, 12, [
        "..WWWW..",
        ".WWWWWW.",
        "WWWNNWWW",
        "WWKWWKWW",
        ".WWWWWW.",
    ])
    # white cheek tufts
    g.patch(1, 12, [".KK.", "KWWK", "KWWW", ".KK.", "...."])
    g.patch(19, 12, [".KK.", "KWWK", "WWWK", ".KK.", "...."])
    # white chest fluff
    g.patch(9, 16, [
        ".WWWWWW.",
        "WWWWWWWW",
        ".WWWWWW.",
        "..WWWW..",
    ])
    # white front claws
    g.patch(3, 18, [".KKK", "KPPK", "KWWK", ".KK."])
    g.patch(17, 18, ["KKK.", "KPPK", "KWWK", ".KK."])
    return g


BASE_GAZIMON = _gazimon_base().rows()


def _gazimon_poses():
    b = lambda: Grid(BASE_GAZIMON)
    out = {"IDLE_1": b(), "IDLE_2": b().shift(0, 1)}

    # HAPPY: bounce, closed happy arcs, cheerful smile
    g = b().shift(0, -1)
    g.fill(5, 9, 4, 4, "P").fill(15, 9, 4, 4, "P")
    g.patch(5, 10, [".KK.", "K__K"]).patch(15, 10, [".KK.", "K__K"])
    out["HAPPY"] = g

    # EAT: open chomping mouth
    g = b()
    g.fill(9, 14, 6, 4, "W")
    g.patch(9, 14, [
        ".KKKK.",
        "KWMMWK",
        "KWMMWK",
        ".KKKK.",
    ])
    out["EAT"] = g

    # ATTACK: lunge left, slanted brows, fanged roar (no fire)
    g = b().shift(-1, 0)
    g.set(4, 9, "K").set(5, 9, "K").set(6, 9, "K")
    g.set(17, 9, "K").set(16, 9, "K").set(15, 9, "K")
    g.fill(7, 13, 8, 5, "W")
    g.patch(7, 13, [
        "..KKKK..",
        ".KWKKWK.",
        ".KMMMMK.",
        ".KWKKWK.",
        "..KKKK..",
    ])
    out["ATTACK"] = g

    # SLEEP: squashed, closed eyelids
    g = b().squash(12)
    g.fill(5, 12, 4, 3, "P").fill(15, 12, 4, 3, "P")
    g.fill(5, 13, 4, 1, "K").fill(15, 13, 4, 1, "K")
    out["SLEEP"] = g

    # SAD: squashed, droopy eyes, tears
    g = b().squash(12)
    g.fill(5, 12, 4, 4, "P").fill(15, 12, 4, 4, "P")
    g.patch(5, 12, [".KK.", "KYYK", "KNNK"])
    g.patch(15, 12, [".KK.", "KYYK", "KNNK"])
    g.set(5, 16, "U").set(5, 17, "U").set(4, 17, "U")
    out["SAD"] = g

    # SICK: squashed, dizzy X eyes
    g = b().squash(12)
    g.fill(5, 12, 4, 3, "P").fill(15, 12, 4, 3, "P")
    x_eye = ["K__K", "_KK_", "K__K"]
    g.patch(5, 12, x_eye).patch(15, 12, x_eye)
    out["SICK"] = g
    return out


SPECIES = {
    "betamon": {"palette": PAL_BETAMON, "base": BASE_BETAMON, "poses": _betamon_poses},
    "gazimon": {"palette": PAL_GAZIMON, "base": BASE_GAZIMON, "poses": _gazimon_poses},
}
