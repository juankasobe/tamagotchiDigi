package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for Digitama, Botamon, Koromon, and Agumon
 * with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 */
object BabyAndAgumonSprites24 {

    private val eggPalette = mapOf(
        'K' to Color(0xFF1D1614),
        'W' to Color(0xFFFFFAF0),
        'C' to Color(0xFFF3E2BE),
        'S' to Color(0xFFD1B380),
        'O' to Color(0xFFF48622),
        'R' to Color(0xFFC44D14),
        'Y' to Color(0xFFFFEE58),
        'U' to Color(0xFF4FC3F7)
    )

    private val botamonPalette = mapOf(
        'K' to Color(0xFF0E1016),
        'B' to Color(0xFF272C38),
        'G' to Color(0xFF474E63),
        'Y' to Color(0xFFFFE44D),
        'A' to Color(0xFFE09E00),
        'P' to Color(0xFFFF7A9A),
        'W' to Color(0xFFFFFFFF),
        'U' to Color(0xFF4FC3F7),
        'C' to Color(0xFF81D4FA)
    )

    private val koromonPalette = mapOf(
        'K' to Color(0xFF23141B),
        'L' to Color(0xFFFFBDD0),
        'P' to Color(0xFFF482A3),
        'D' to Color(0xFFC95579),
        'R' to Color(0xFFD92638),
        'W' to Color(0xFFFFFFFF),
        'M' to Color(0xFF961A30),
        'U' to Color(0xFF4FC3F7)
    )

    private val agumonPalette = mapOf(
        'K' to Color(0xFF1A120D), // crisp outline
        'H' to Color(0xFFFFC654), // sunlit golden highlight
        'O' to Color(0xFFF48C22), // iconic Agumon orange
        'D' to Color(0xFFC65A12), // warm orange shadow
        'G' to Color(0xFF33D15E), // bright emerald green eye
        'E' to Color(0xFF147A32), // deep green eye shade
        'W' to Color(0xFFFCFBF7), // crisp white claws & glint
        'R' to Color(0xFFD62E22), // mouth interior
        'Y' to Color(0xFFFFEE58), // Baby Flame glow
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    // ───────────────────────────── DIGITAMA (24x24) ─────────────────────

    private val digitamaBase = listOf(
        "........................",
        ".........KKKKKK.........",
        ".......KKWWWWWWKK.......",
        "......KWWWOOWCCCCK......",
        ".....KWWWOORWCCCCCK.....",
        "....KWWWCCCCCCOOCCSK....",
        "....KWWCCCOOCCOORCSK....",
        "...KWWCCCOORCCCOCCSSK...",
        "...KWWCCCOOCCCCCcssSK...".replace('c', 'C').replace('s', 'S'),
        "...KWCCCCCCCCCCCCSSSK...",
        "...KCCCCCOOOCCCCCSSSK...",
        "...KCCCCOOROOCCCCSSSK...",
        "...KCCCCCOOOCCCCCSSSK...",
        "...KCCCCCCCCCCOOCCSSK...",
        "....KCCCCCCCCOORCSSK....",
        "....KCCCCCCCCCCCSSSK....",
        ".....KCCCCCSSSSSSSK.....",
        "......KCCSSSSSSSSK......",
        ".......KKSSSSSSKK.......",
        ".........KKKKKK.........",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun digitama(pose: SpritePose): PixelSprite {
        val base = PixelGrid24(digitamaBase)
        return when (pose) {
            SpritePose.IDLE_1 -> base.shift(0, 1).toSprite(eggPalette)
            SpritePose.IDLE_2 -> base.shift(1, 1).toSprite(eggPalette)
            SpritePose.HAPPY, SpritePose.ATTACK -> base.shift(0, 0).apply {
                patch(6, 7, listOf(
                    "__KK__KK__",
                    "___KKKK___",
                    "__KKYYKK__",
                    "___K__K___"
                ))
            }.toSprite(eggPalette)
            SpritePose.SLEEP -> base.shift(0, 2).toSprite(eggPalette)
            SpritePose.SAD, SpritePose.SICK -> base.shift(0, 2).apply {
                patch(10, 9, listOf("UU", "UU"))
            }.toSprite(eggPalette)
            SpritePose.EAT -> base.shift(-1, 1).toSprite(eggPalette)
        }
    }

    // ───────────────────────────── BOTAMON (24x24) ──────────────────────

    private val botamonBase = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        ".........K..K..K........",
        ".......K.KGBKBGK.K......",
        "......KGGKBBBBBKGGK.....",
        ".....KGGGBBBBBBBBBBK....",
        "....KGGGBBBBBBBBBBBBK...",
        "....KGBBBBBBBBBBBBBBK...",
        "...KGBBBKYYKBBBBKYYKBK..",
        "...KBBBBKAAKBBBBKAAKBK..",
        "...KBBBBKKKKBBBBKKKKBK..",
        "...KBBBBBBBBBBBBBBBBBK..",
        "...KBBBBBBBBBBBBBBBBBK..",
        "....KBBBBBBBBBBBBBBBK...",
        ".....KBBBBBBBBBBBBBK....",
        "......KKBBBBBBBBBKK.....",
        "........KKKKKKKKK.......",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun botamon(pose: SpritePose): PixelSprite {
        val base = PixelGrid24(botamonBase)
        return when (pose) {
            SpritePose.IDLE_1 -> base.shift(0, 1).toSprite(botamonPalette)
            SpritePose.IDLE_2 -> base.squashDown(13).toSprite(botamonPalette)
            SpritePose.HAPPY -> base.shift(0, -2).apply {
                patch(7, 9, listOf(
                    ".YY....YY.",
                    "Y..Y..Y..Y",
                    "BBBBBBBBBB",
                    "...PPPP..."
                ))
            }.toSprite(botamonPalette)
            SpritePose.EAT -> base.shift(0, 1).apply {
                patch(9, 15, listOf(
                    "PPPPPP",
                    "PPPPPP",
                    ".PPPP."
                ))
            }.toSprite(botamonPalette)
            SpritePose.ATTACK -> base.shift(-1, 0).apply {
                patch(4, 13, listOf(
                    "CC._BBBBBB",
                    "CC._PPPPPP",
                    "....BBBBBB"
                ))
            }.toSprite(botamonPalette)
            SpritePose.SLEEP -> base.squashDown(12).apply {
                patch(7, 13, listOf(
                    "BBBBBBBBBBBB",
                    "KKKKBBBBKKKK",
                    "BBBBBBBBBBBB"
                ))
            }.toSprite(botamonPalette)
            SpritePose.SAD -> base.squashDown(13).apply {
                patch(7, 12, listOf(
                    "KBBKBBBBKBBK",
                    "KYYKBBBBKYYK",
                    ".UU......UU."
                ))
            }.toSprite(botamonPalette)
            SpritePose.SICK -> base.squashDown(13).apply {
                patch(7, 12, listOf(
                    "YBYBBBBBBYBY",
                    "BYBBBBBBBBYB",
                    "YBYBBBBBBYBY"
                ))
            }.toSprite(botamonPalette)
        }
    }

    // ───────────────────────────── KOROMON (24x24) ──────────────────────

    private val koromonBase = listOf(
        "........................",
        "........................",
        ".....KK..........KK.....",
        "....KLLK........KLLK....",
        "...KLPPLK......KLPPLK...",
        "..KLPPPPLKKKKKKLPPPPLK..",
        "..KLPPLPPPPPPPPPPLPPLK..",
        ".KLPPLPPPPPPPPPPPPLPPLK.",
        ".KLPPKPPPPPPPPPPPPKPPLK.",
        ".KDPPKPPWRPPPPWRPPKPPDK.",
        ".KDDKPPPRRPPPPRRPPPKDDK.",
        "..KK.KPPPPPPPPPPPPK.KK..",
        ".....KPPPPPPPPPPPDK.....",
        ".....KPPPKKKKKPPPDK.....",
        "......KPPPPPPPPDDK......",
        ".......KPPPPPPDDK.......",
        "........KKKKKKKK........",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun koromon(pose: SpritePose): PixelSprite {
        val base = PixelGrid24(koromonBase)
        return when (pose) {
            SpritePose.IDLE_1 -> base.shift(0, 3).toSprite(koromonPalette)
            SpritePose.IDLE_2 -> base.shift(0, 4).toSprite(koromonPalette)
            SpritePose.HAPPY -> base.shift(0, 0).apply {
                patch(7, 9, listOf(
                    ".KK....KK.",
                    "K..K..K..K",
                    "PPPPPPPPPP",
                    ".WMMMMMMW.",
                    "..MMMMMM.."
                ))
            }.toSprite(koromonPalette)
            SpritePose.EAT -> base.shift(0, 3).apply {
                patch(7, 14, listOf(
                    ".WMMMMMMW.",
                    ".MMMMMMMM.",
                    "..MMMMMM.."
                ))
            }.toSprite(koromonPalette)
            SpritePose.ATTACK -> base.shift(-1, 2).apply {
                patch(7, 13, listOf(
                    ".WMMMMMMW.",
                    "WMMMMMMMMW",
                    ".WMMMMMMW."
                ))
            }.toSprite(koromonPalette)
            SpritePose.SLEEP -> base.shift(0, 5).apply {
                patch(7, 14, listOf(
                    "PPPPPPPPPP",
                    "KKKPPPPKKK",
                    "PPPPPPPPPP"
                ))
            }.toSprite(koromonPalette)
            SpritePose.SAD -> base.shift(0, 4).apply {
                patch(7, 13, listOf(
                    "KRRPPPPKRR",
                    "PRRPPPPRRP",
                    ".UU....UU.",
                    "..P....P.."
                ))
            }.toSprite(koromonPalette)
            SpritePose.SICK -> base.shift(0, 4).apply {
                patch(7, 13, listOf(
                    "KPKPPPPKPK",
                    "PKPPPPPPKP",
                    "KPKPPPPKPK"
                ))
            }.toSprite(koromonPalette)
        }
    }

    // ───────────────────────────── AGUMON (24x24) ───────────────────────
    // Authentic Bandai Digimon Color V-Pet Agumon: large expressive dino head,
    // emerald eye with white glint, prominent snout, 3-clawed hands & feet, thick tail.

    private val agumonBase = listOf(
        "........................",
        "........................",
        ".......KKKKKKKK.........",
        ".....KKHHHOOOOOKK.......",
        "....KHHHHOOOOOOOOK......",
        "...KHHHOWGGOOOOOOOK.....",
        "..KHHKOOOGEOOOOOOOOK....",
        "..KHOOOOGEEKOOOOOOOK....",
        "..KOOOOOOOOOOOOOOOOK....",
        "..KKKKKKKOOOOOOOOOOK....",
        "...KOOOOOOOOOOOOOOOK....",
        "....KKKKKOOOOOOOOOOK....",
        ".......KKHOOOOOOOOOKK...",
        ".....KKHOOOOOOOOOOOOKK..",
        "....KWHOOOOOOOOOOOOODKK.",
        "...KWWKHOOOOOOOOOOOODDDK",
        "....KKKDOOOOOOOOOOODDDDK",
        ".......KDOOOOOOOOODDDKK.",
        ".......KOOOOOKKOOOOOK...",
        "......KHOOOOK..KOOOOK...",
        ".....KWHOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................"
    )

    private val agumonHappyRows = listOf(
        ".......KKKKKKKK.........",
        ".....KKHHHOOOOOKK.......",
        "....KHHHHOOOOOOOOK......",
        "...KHHHOOKKOOOOOOOK.....",
        "..KHHKOOKOOKEOOOOOOK....",
        "..KHOOOOOOOOOOOOOOOK....",
        "..KOOOKKKKOOOOOOOOOK....",
        "...KOWRRROOOOOOOOOOK....",
        "....KKKKKKOOOOOOOOOK....",
        "...KWWK..KOOOOOOOOOK....",
        "..KWWOK.KKHOOOOOOOOKK...",
        "...KKOKHOOOOOOOOOOOOKK..",
        ".....KDOOOOOOOOOOOOODKK.",
        "......KDOOOOOOOOOOOODDDK",
        ".......KDOOOOOOOOODDDKK.",
        "......KHOOOOK..KOOOOK...",
        ".....KWHOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val agumonEatRows = listOf(
        "........................",
        "........................",
        ".......KKKKKKKK.........",
        ".....KKHHHOOOOOKK.......",
        "....KHHHHOOOOOOOOK......",
        "...KHHHOWGGOOOOOOOK.....",
        "..KHHKOOOGEOOOOOOOOK....",
        "..KHOOOOGEEKOOOOOOOK....",
        "..KOWRRROOOOOOOOOOOK....",
        "..KORRRROOOOOOOOOOOK....",
        "...KOWKKOOOOOOOOOOOK....",
        "....KKKKKOOOOOOOOOOK....",
        ".......KKHOOOOOOOOOKK...",
        ".....KKHOOOOOOOOOOOOKK..",
        "....KWHOOOOOOOOOOOOODKK.",
        "...KWWKHOOOOOOOOOOOODDDK",
        "....KKKDOOOOOOOOOOODDDDK",
        ".......KDOOOOOOOOODDDKK.",
        ".......KOOOOOKKOOOOOK...",
        "......KHOOOOK..KOOOOK...",
        ".....KWHOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................"
    )

    private val agumonAttackRows = listOf(
        "........................",
        "......KKKKKKKK..........",
        "....KKHHHOOOOOKK........",
        "...KHHHHOOOOOOOOK.......",
        "..KHHHOWGGOOOOOOOK......",
        ".KHHKOOOGEOOOOOOOOK.....",
        ".KHOOOOGEEKOOOOOOOK.....",
        ".KYWRRRROOOOOOOOOOK.....",
        ".KYWRRRROOOOOOOOOOK.....",
        "..KKWKKKOOOOOOOOOOKK....",
        "...KWWK..KOOOOOOOOOKK...",
        "..KWWOKKKHOOOOOOOOOODKK.",
        "...KKKDOOOOOOOOOOOOODDDK",
        "......KDOOOOOOOOOOODDDDK",
        ".......KDOOOOOOOOODDDKK.",
        "......KHOOOOK..KOOOOK...",
        ".....KWHOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val agumonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        ".......KKKKKKKK.........",
        ".....KKHHHOOOOOKK.......",
        "....KHHHHOOOOOOOOK......",
        "...KHHHOOOOOOOOKKKK.....",
        "..KHHKOOOKKKOOOOOOOKK...",
        "..KHOOOOOOOOOOOOOOOOKK..",
        "..KOOOOOOOOOOOOOOOOODKK.",
        "...KKOOOOOOOOOOOOOOODDDK",
        ".....KDOOOOOOOOOOOODDDDK",
        ".....KDOOOOOOOOOOODDDDKK",
        "....KWWOOOOOOKKWWOOOOOK.",
        "....KKKKKKKKKKKKKKKKKK..",
        "........................",
        "........................"
    )

    fun agumon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(agumonBase).toSprite(agumonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(agumonBase).shift(0, 1).apply {
            patch(20, 15, listOf("..KK", ".DDK"))
        }.toSprite(agumonPalette)
        SpritePose.HAPPY -> PixelGrid24(agumonHappyRows).toSprite(agumonPalette)
        SpritePose.EAT -> PixelGrid24(agumonEatRows).toSprite(agumonPalette)
        SpritePose.ATTACK -> PixelGrid24(agumonAttackRows).toSprite(agumonPalette)
        SpritePose.SLEEP -> PixelGrid24(agumonSleepRows).toSprite(agumonPalette)
        SpritePose.SAD -> PixelGrid24(agumonBase).squashDown(12).apply {
            // Slanted sad brow & blue teardrop under emerald eye
            patch(6, 6, listOf(
                "OOOKK",
                "OOGEO",
                "OOUUO"
            ))
        }.toSprite(agumonPalette)
        SpritePose.SICK -> PixelGrid24(agumonBase).squashDown(12).apply {
            // Dizzy X-eye & slumped expression
            patch(7, 6, listOf(
                "KOK",
                "OKO",
                "KOK"
            ))
        }.toSprite(agumonPalette)
    }
}
