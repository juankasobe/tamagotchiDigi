# -*- coding: utf-8 -*-
from redesign_core import R, Grid

PALETTES = {
    "botamon": {
        "K": "#0E1016", "B": "#20242E", "F": "#3A4152", "Y": "#FFD43B",
        "A": "#E09E00", "P": "#FF7A9A", "M": "#C2255C", "W": "#FFFFFF",
        "U": "#4FC3F7",
    },
    "koromon": {
        "K": "#23141B", "L": "#FFC2D4", "P": "#F58CA8", "D": "#C95579",
        "R": "#D92638", "M": "#961A30", "W": "#FFFFFF", "U": "#4FC3F7",
    },
}

BASE_BOTAMON = [
    R(24),
    R(7, "KK", 6, "KK", 7),
    R(6, "KBBK", 4, "KBBK", 6),
    R(5, "KBFBBK", 2, "KBBFBK", 5),
    R(4, "KBBBBBBKKBBBBBBK", 4),
    R(3, "K" + "BFF" + "B" * 13 + "K", 3),
    R(2, "K" + "BBBFF" + "B" * 13 + "K", 2),
    R(1, "K" + "BBBBF" + "B" * 15 + "K", 1),
    R(1, "K" + "B" * 20 + "K", 1),
    R(1, "K" + "B" * 20 + "K", 1),
    R(1, "K" + "BBBBB" + "YY" + "B" * 6 + "YY" + "B" * 5 + "K", 1),
    R(1, "K" + "BBBB" + "YYYY" + "B" * 4 + "YYYY" + "B" * 4 + "K", 1),
    R(1, "K" + "BBBB" + "YYYY" + "B" * 4 + "YYYY" + "B" * 4 + "K", 1),
    R(1, "K" + "BBBBB" + "YY" + "B" * 6 + "YY" + "B" * 5 + "K", 1),
    R(1, "K" + "B" * 20 + "K", 1),
    R(1, "K" + "B" * 20 + "K", 1),
    R(1, "K" + "B" * 20 + "K", 1),
    R(1, "K" + "BBFF" + "B" * 16 + "K", 1),
    R(2, "K" + "B" * 18 + "K", 2),
    R(3, "K" + "B" * 16 + "K", 3),
    R(4, "KK" + "B" * 12 + "KK", 4),
    R(7, "KKKKKKKKKK", 7),
    R(24),
    R(24),
]

_K = "K"
_L_ROW9 = "L" + "P" * 13
_KORO_INTERIOR = {
    12: "PPPPP" + "MM" + "P" + "PPPP" + "P" + "MM" + "P" + "PPP" + "D",
    13: "PPPP" + "MRWM" + "PPPP" + "MWRM" + "PPP" + "D",
    14: "PPPP" + "MRRM" + "PPPP" + "MRRM" + "PPP" + "D",
    15: "PPPPP" + "MM" + "PPPPPP" + "MM" + "PPPP" + "D",
    16: "PPPPPPP" + "M" + "PPPP" + "M" + "PPPPPP" + "D",
}

BASE_KOROMON = [
    R(24),
    R(1, "KKK", 16, "KKK", 1),
    R(1, "KLLPK", 12, "KPLLK", 1),
    R(3, "KPPK", 10, "KPPK", 3),
    R(3, "KPPPK", 8, "KPPPK", 3),
    R(4, "KPPPK", 6, "KPPPK", 4),
    R(5, "KPPPK", 4, "KPPPK", 5),
    R(6, "KPPPK", 2, "KPPPK", 6),
    R(6, "KPPPPPPPPPPK", 6),
    R(4, "KL" + "P" * 13 + "K", 4),
    R(3, "KLL" + "P" * 14 + "K", 3),
    R(2, "KL" + "P" * 16 + "DK", 2),
    R(1, "K" + _KORO_INTERIOR[12] + "K", 1),
    R(1, "K" + _KORO_INTERIOR[13] + "K", 1),
    R(1, "K" + _KORO_INTERIOR[14] + "K", 1),
    R(1, "K" + _KORO_INTERIOR[15] + "K", 1),
    R(1, "K" + _KORO_INTERIOR[16] + "K", 1),
    R(2, "KPPPPPPPMWWMPPPPPPDK", 2),
    R(2, "KPPPPPPPPMMPPPPPPPDK", 2),
    R(3, "K" + "P" * 13 + "DDDK", 3),
    R(5, "K" + "P" * 10 + "DDK", 5),
    R(7, "KKKKKKKKKK", 7),
    R(24),
    R(24),
]

LEFT_EYE = [".MM.", "MRWM", "MRRM", ".MM."]
RIGHT_EYE = [".MM.", "MWRM", "MRRM", ".MM."]


def _botamon_poses():
    b = lambda: Grid(BASE_BOTAMON)
    out = {}
    out["IDLE_1"] = b()
    out["IDLE_2"] = b().shift(0, 1)

    out["HAPPY"] = (
        b().shift(0, -1)
        .fill(5, 9, 6, 4, "B").fill(13, 9, 6, 4, "B")
        .set(7, 9, "Y").set(8, 9, "Y")
        .set(6, 10, "Y").set(9, 10, "Y")
        .set(15, 9, "Y").set(16, 9, "Y")
        .set(14, 10, "Y").set(17, 10, "Y")
        .patch(10, 14, ["PPPP"])
    )

    out["EAT"] = b().patch(8, 14, [
        "___PPPP___",
        "_PPPPPPPP_",
        "_PPPPPPPP_",
        "__PPPPPP__",
        "___PPPP___",
    ])

    out["ATTACK"] = (
        b().shift(-1, 0)
        .set(7, 10, "B").set(16, 10, "B")
        .patch(9, 13, [
            "__KKKK__",
            "_KWWWWK_",
            "KWPPPPWK",
            "KWPWWPWK",
            "_KPPPPK_",
            "__KKKK__",
        ])
    )

    out["SLEEP"] = (
        b().squash(12)
        .fill(5, 12, 6, 4, "B").fill(13, 12, 6, 4, "B")
        .fill(6, 13, 4, 1, "Y").fill(14, 13, 4, 1, "Y")
    )

    out["SAD"] = (
        b().squash(12)
        .fill(5, 12, 6, 4, "B").fill(13, 12, 6, 4, "B")
        .fill(6, 13, 4, 1, "Y").fill(14, 13, 4, 1, "Y")
        .set(7, 14, "Y").set(8, 14, "Y").set(15, 14, "Y").set(16, 14, "Y")
        .set(6, 15, "U").set(6, 16, "U").set(6, 17, "U")
        .set(11, 16, "P").set(12, 16, "P")
    )

    out["SICK"] = (
        b().squash(12)
        .fill(5, 12, 6, 4, "B").fill(13, 12, 6, 4, "B")
        .patch(6, 12, ["Y__Y", "_YY_", "_YY_", "Y__Y"])
        .patch(14, 12, ["Y__Y", "_YY_", "_YY_", "Y__Y"])
    )
    return out


def _koromon_poses():
    b = lambda: Grid(BASE_KOROMON)
    out = {}
    out["IDLE_1"] = b()
    out["IDLE_2"] = b().shift(0, 1)

    # HAPPY: bounce up, closed arc eyes, big open smile
    out["HAPPY"] = (
        b().shift(0, -1)
        .fill(5, 11, 6, 4, "P").fill(13, 11, 6, 4, "P")
        .set(7, 12, "K").set(8, 12, "K").set(6, 13, "K").set(9, 13, "K")
        .set(15, 12, "K").set(16, 12, "K").set(14, 13, "K").set(17, 13, "K")
        .fill(8, 15, 8, 5, "P")
        .patch(8, 15, [
            "_KKKKKK_",
            "KWWWWWWK",
            "KMMMMMMK",
            "_KMMMMK_",
            "__KKKK__",
        ])
    )

    # EAT: chomping open mouth
    out["EAT"] = (
        b().fill(8, 15, 8, 6, "P")
        .patch(8, 15, [
            "__KKKK__",
            "_KWWWWK_",
            "KWWWWWWK",
            "KMMMMMMK",
            "_KMMMMK_",
            "__KKKK__",
        ])
    )

    # ATTACK: lunge left, angry brows + roaring fanged mouth
    out["ATTACK"] = (
        b().shift(-1, 0)
        .set(7, 10, "K").set(8, 11, "K")
        .set(16, 10, "K").set(15, 11, "K")
        .fill(8, 15, 8, 5, "P")
        .patch(8, 15, [
            "_KKKKKK_",
            "KWWWWWWK",
            "KMWMMWMK",
            "KMMMMMMK",
            "_KKKKKK_",
        ])
    )

    # SLEEP: squashed with closed eyelid lines
    out["SLEEP"] = (
        b().squash(12)
        .fill(5, 12, 6, 5, "P").fill(13, 12, 6, 5, "P")
        .fill(6, 14, 4, 1, "K").fill(14, 14, 4, 1, "K")
    )

    # SAD: squashed, droopy eyes, tear, frown
    out["SAD"] = (
        b().squash(12)
        .fill(5, 12, 6, 5, "P").fill(13, 12, 6, 5, "P")
        .patch(6, 13, ["MMMM", "MRWM", "_MM_"])
        .patch(14, 13, ["MMMM", "MWRM", "_MM_"])
        .set(6, 16, "U").set(6, 17, "U").set(7, 18, "U")
        .fill(8, 17, 8, 2, "P")
        .set(10, 18, "M").set(11, 17, "M").set(12, 17, "M").set(13, 18, "M")
    )

    # SICK: squashed with X eyes
    out["SICK"] = (
        b().squash(12)
        .fill(5, 12, 6, 5, "P").fill(13, 12, 6, 5, "P")
        .patch(6, 13, ["K__K", "_KK_", "_KK_", "K__K"])
        .patch(14, 13, ["K__K", "_KK_", "_KK_", "K__K"])
    )
    return out


SPECIES = {
    "botamon": {"palette": PALETTES["botamon"], "base": BASE_BOTAMON, "poses": _botamon_poses},
    "koromon": {"palette": PALETTES["koromon"], "base": BASE_KOROMON, "poses": _koromon_poses},
}
