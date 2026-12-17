# -*- coding: utf-8 -*-
"""Generate Kotlin sprite code from the Python pixel-art designs and splice it into the project."""
import os, sys, importlib

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
from redesign_core import emit_kotlin, validate_sprite

SPRITES_DIR = os.path.normpath(os.path.join(HERE, "..", "app", "src", "main", "java", "com", "example", "sprites"))
POSES = ["IDLE_1", "IDLE_2", "HAPPY", "EAT", "ATTACK", "SLEEP", "SAD", "SICK"]

MODULES = [
    "designs_baby", "designs_greymon", "designs_tyranomon", "designs_meramon",
    "designs_devimon", "designs_numemon", "designs_metalgreymon", "designs_mamemon",
    "designs_monzaemon", "designs_rival1", "designs_rival2", "designs_rival3",
]


def load_species():
    species = {}
    for m in MODULES:
        mod = importlib.import_module(m)
        for name, spec in mod.SPECIES.items():
            assert name not in species, name
            species[name] = spec
    return species


def kt_palette(base, palette):
    lines = ["    private val %sPalette = mapOf(" % base]
    items = list(palette.items())
    for i, (ch, hx) in enumerate(items):
        comma = "," if i < len(items) - 1 else ""
        hx = hx.lstrip("#").upper()
        lines.append("        '%s' to Color(0xFF%s)%s" % (ch, hx, comma))
    lines.append("    )")
    return "\n".join(lines)


def kt_base(base, rows):
    lines = ["    private val %sBase = listOf(" % base]
    for i, r in enumerate(rows):
        assert len(r) == 24, (base, i, len(r))
        comma = "," if i < len(rows) - 1 else ""
        lines.append('        "%s"%s' % (r, comma))
    lines.append("    )")
    return "\n".join(lines)


def kt_fun(base, funcname, poses_fn, visibility=""):
    grids = poses_fn()
    lines = ["    %sfun %s(pose: SpritePose): PixelSprite = when (pose) {" % (visibility, funcname)]
    for p in POSES:
        expr = emit_kotlin("%sBase" % base, "%sPalette" % base, grids[p])
        lines.append("        SpritePose.%s -> %s" % (p, expr))
    lines.append("    }")
    return "\n".join(lines)


def species_block(base, funcname, spec, visibility=""):
    validate_sprite(spec["base"], spec["palette"])
    return "\n\n".join([
        kt_palette(base, spec["palette"]),
        kt_base(base, spec["base"]),
        kt_fun(base, funcname, spec["poses"], visibility),
    ])


def write_file(filename, content):
    path = os.path.join(SPRITES_DIR, filename)
    with open(path, "w", encoding="utf-8", newline="\n") as f:
        f.write(content)
    print("wrote", filename, len(content))


def gen_dino(species):
    header = '''package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for Greymon, Tyranomon, and Meramon
 * with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 * ATTACK poses show posture/expression only; the game renders the fireball effect itself.
 */
object DinoAndFlameChampionSprites24 {
'''
    blocks = []
    for base, fn in [("greymon", "greymon"), ("tyranomon", "tyranomon"), ("meramon", "meramon")]:
        blocks.append(species_block(base, fn, species[base]))
    write_file("DinoAndFlameChampionSprites24.kt", header + "\n" + "\n\n".join(blocks) + "\n}\n")


def gen_dark(species):
    header = '''package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for MetalGreymon, Devimon, Numemon,
 * Mamemon, and Monzaemon with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 * ATTACK poses show posture/expression only; the game renders the fireball effect itself.
 */
object DarkAndUltimateSprites24 {
'''
    blocks = []
    for base, fn in [("devimon", "devimon"), ("numemon", "numemon"), ("metalgreymon", "metalGreymon"),
                     ("mamemon", "mamemon"), ("monzaemon", "monzaemon")]:
        blocks.append(species_block(base, fn, species[base]))
    write_file("DarkAndUltimateSprites24.kt", header + "\n" + "\n\n".join(blocks) + "\n}\n")
    # Restore the previous (classic) Numemon sprite the user preferred, replacing the generated block.
    path = os.path.join(SPRITES_DIR, "DarkAndUltimateSprites24.kt")
    with open(path, "r", encoding="utf-8") as f:
        text = f.read()
    with open(os.path.join(HERE, "old_numemon_palette.txt"), "r", encoding="utf-8") as f:
        old_palette = f.read().rstrip("\n")
    with open(os.path.join(HERE, "old_numemon_block.txt"), "r", encoding="utf-8") as f:
        old_block = f.read().rstrip("\n")
    start = text.index("    private val numemonPalette = mapOf(")
    end = text.index("    private val metalgreymonPalette = mapOf(")
    text = text[:start] + old_palette + "\n\n" + old_block + "\n\n" + text[end:]
    write_file("DarkAndUltimateSprites24.kt", text)


def gen_rivals(species):
    names = ["betamon", "gazimon", "ogremon", "kuwagamon", "andromon"]
    blocks = [species_block(n, n, species[n]) for n in names]
    blocks.append('''    fun rival(rival: RivalDigimon, attackPose: Boolean): PixelSprite {
        val pose = if (attackPose) SpritePose.ATTACK else SpritePose.IDLE_1
        return rivalPose(rival, pose)
    }

    fun rivalPose(rival: RivalDigimon, pose: SpritePose): PixelSprite = when (rival) {
        RivalDigimon.BETAMON -> betamon(pose)
        RivalDigimon.GAZIMON -> gazimon(pose)
        RivalDigimon.OGREMON -> ogremon(pose)
        RivalDigimon.KUWAGAMON -> kuwagamon(pose)
        RivalDigimon.ANDROMON -> andromon(pose)
    }''')
    section = "\n\n".join(blocks)
    path = os.path.join(SPRITES_DIR, "RivalsAndItemSprites.kt")
    with open(path, "r", encoding="utf-8") as f:
        text = f.read()
    start_marker = "    private val betamonPalette = mapOf("
    end_marker = "    // ────────────────────────── CLASSIC ITEMS"
    start = text.index(start_marker)
    end = text.index(end_marker)
    new_text = text[:start] + section + "\n\n" + text[end:]
    new_text = new_text.replace(
        "import com.example.model.RivalDigimon",
        "import com.example.model.RivalDigimon"
    )
    write_file("RivalsAndItemSprites.kt", new_text)


def gen_baby(species):
    path = os.path.join(SPRITES_DIR, "BabyAndAgumonSprites24.kt")
    with open(path, "r", encoding="utf-8") as f:
        text = f.read()
    # 1) palettes
    b_start = text.index("    private val botamonPalette = mapOf(")
    b_end = text.index("    private val koromonPalette = mapOf(")
    text = text[:b_start] + kt_palette("botamon", species["botamon"]["palette"]) + "\n\n" + text[b_end:]
    k_start = text.index("    private val koromonPalette = mapOf(")
    k_end = text.index("    private val agumonPalette = mapOf(")
    text = text[:k_start] + kt_palette("koromon", species["koromon"]["palette"]) + "\n\n" + text[k_end:]
    # 2) botamon & koromon sections
    sec_b = text.index("    // ───────────────────────────── BOTAMON")
    sec_k = text.index("    // ───────────────────────────── KOROMON")
    sec_a = text.index("    private val agumonBase = listOf(")
    bot = species["botamon"]
    validate_sprite(bot["base"], bot["palette"])
    b_block = ("    // ───────────────────────────── BOTAMON (24x24) ──────────────────────\n\n"
               + kt_base("botamon", bot["base"]) + "\n\n" + kt_fun("botamon", "botamon", bot["poses"]) + "\n\n")
    kor = species["koromon"]
    validate_sprite(kor["base"], kor["palette"])
    k_block = ("    // ───────────────────────────── KOROMON (24x24) ──────────────────────\n\n"
               + kt_base("koromon", kor["base"]) + "\n\n" + kt_fun("koromon", "koromon", kor["poses"]) + "\n\n")
    a_comment = ("    // ───────────────────────────── AGUMON (24x24) ──────────────────────\n"
                 "    // Redesigned chibi Agumon (no tail) on a 24x24 grid with all 8 poses.\n\n")
    text = text[:sec_b] + b_block + k_block + a_comment + text[sec_a:]
    write_file("BabyAndAgumonSprites24.kt", text)


def main():
    species = load_species()
    gen_dino(species)
    gen_dark(species)
    gen_rivals(species)
    gen_baby(species)
    print("species:", ", ".join(species.keys()))


if __name__ == "__main__":
    main()
