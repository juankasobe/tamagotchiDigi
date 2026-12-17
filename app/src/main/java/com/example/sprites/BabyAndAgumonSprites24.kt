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
        'B' to Color(0xFF20242E),
        'F' to Color(0xFF3A4152),
        'Y' to Color(0xFFFFD43B),
        'A' to Color(0xFFE09E00),
        'P' to Color(0xFFFF7A9A),
        'M' to Color(0xFFC2255C),
        'W' to Color(0xFFFFFFFF),
        'U' to Color(0xFF4FC3F7)
    )

    private val koromonPalette = mapOf(
        'K' to Color(0xFF23141B),
        'L' to Color(0xFFFFC2D4),
        'P' to Color(0xFFF58CA8),
        'D' to Color(0xFFC95579),
        'R' to Color(0xFFD92638),
        'M' to Color(0xFF961A30),
        'W' to Color(0xFFFFFFFF),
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
        ".......KK......KK.......",
        "......KBBK....KBBK......",
        ".....KBFBBK..KBBFBK.....",
        "....KBBBBBBKKBBBBBBK....",
        "...KBFFBBBBBBBBBBBBBK...",
        "..KBBBFFBBBBBBBBBBBBBK..",
        ".KBBBBFBBBBBBBBBBBBBBBK.",
        ".KBBBBBBBBBBBBBBBBBBBBK.",
        ".KBBBBBBBBBBBBBBBBBBBBK.",
        ".KBBBBBYYBBBBBBYYBBBBBK.",
        ".KBBBBYYYYBBBBYYYYBBBBK.",
        ".KBBBBYYYYBBBBYYYYBBBBK.",
        ".KBBBBBYYBBBBBBYYBBBBBK.",
        ".KBBBBBBBBBBBBBBBBBBBBK.",
        ".KBBBBBBBBBBBBBBBBBBBBK.",
        ".KBBBBBBBBBBBBBBBBBBBBK.",
        ".KBBFFBBBBBBBBBBBBBBBBK.",
        "..KBBBBBBBBBBBBBBBBBBK..",
        "...KBBBBBBBBBBBBBBBBK...",
        "....KKBBBBBBBBBBBBKK....",
        ".......KKKKKKKKKK.......",
        "........................",
        "........................"
    )

    fun botamon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(botamonBase).toSprite(botamonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(botamonBase).shift(0, 1).toSprite(botamonPalette)
        SpritePose.HAPPY -> PixelGrid24(botamonBase).shift(0, -1).apply {
            fillRect(5, 9, 6, 4, 'B')
            fillRect(13, 9, 6, 4, 'B')
            set(7, 9, 'Y')
            set(8, 9, 'Y')
            set(6, 10, 'Y')
            set(9, 10, 'Y')
            set(15, 9, 'Y')
            set(16, 9, 'Y')
            set(14, 10, 'Y')
            set(17, 10, 'Y')
            patch(10, 14, listOf("PPPP"))
        }.toSprite(botamonPalette)
        SpritePose.EAT -> PixelGrid24(botamonBase).apply {
            patch(8, 14, listOf(
                "___PPPP___",
                "_PPPPPPPP_",
                "_PPPPPPPP_",
                "__PPPPPP__",
                "___PPPP___"
            ))
        }.toSprite(botamonPalette)
        SpritePose.ATTACK -> PixelGrid24(botamonBase).shift(-1, 0).apply {
            set(7, 10, 'B')
            set(16, 10, 'B')
            patch(9, 13, listOf(
                "__KKKK__",
                "_KWWWWK_",
                "KWPPPPWK",
                "KWPWWPWK",
                "_KPPPPK_",
                "__KKKK__"
            ))
        }.toSprite(botamonPalette)
        SpritePose.SLEEP -> PixelGrid24(botamonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 4, 'B')
            fillRect(13, 12, 6, 4, 'B')
            fillRect(6, 13, 4, 1, 'Y')
            fillRect(14, 13, 4, 1, 'Y')
        }.toSprite(botamonPalette)
        SpritePose.SAD -> PixelGrid24(botamonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 4, 'B')
            fillRect(13, 12, 6, 4, 'B')
            fillRect(6, 13, 4, 1, 'Y')
            fillRect(14, 13, 4, 1, 'Y')
            set(7, 14, 'Y')
            set(8, 14, 'Y')
            set(15, 14, 'Y')
            set(16, 14, 'Y')
            set(6, 15, 'U')
            set(6, 16, 'U')
            set(6, 17, 'U')
            set(11, 16, 'P')
            set(12, 16, 'P')
        }.toSprite(botamonPalette)
        SpritePose.SICK -> PixelGrid24(botamonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 4, 'B')
            fillRect(13, 12, 6, 4, 'B')
            patch(6, 12, listOf(
                "Y__Y",
                "_YY_",
                "_YY_",
                "Y__Y"
            ))
            patch(14, 12, listOf(
                "Y__Y",
                "_YY_",
                "_YY_",
                "Y__Y"
            ))
        }.toSprite(botamonPalette)
    }

    // ───────────────────────────── KOROMON (24x24) ──────────────────────

    private val koromonBase = listOf(
        "........................",
        ".KKK................KKK.",
        ".KLLPK............KPLLK.",
        "...KPPK..........KPPK...",
        "...KPPPK........KPPPK...",
        "....KPPPK......KPPPK....",
        ".....KPPPK....KPPPK.....",
        "......KPPPK..KPPPK......",
        "......KPPPPPPPPPPK......",
        "....KLPPPPPPPPPPPPPK....",
        "...KLLPPPPPPPPPPPPPPK...",
        "..KLPPPPPPPPPPPPPPPPDK..",
        ".KPPPPPMMPPPPPPMMPPPPDK.",
        ".KPPPPMRWMPPPPMWRMPPPDK.",
        ".KPPPPMRRMPPPPMRRMPPPDK.",
        ".KPPPPPMMPPPPPPMMPPPPDK.",
        ".KPPPPPPPMPPPPMPPPPPPDK.",
        "..KPPPPPPPMWWMPPPPPPDK..",
        "..KPPPPPPPPMMPPPPPPPDK..",
        "...KPPPPPPPPPPPPPDDDK...",
        ".....KPPPPPPPPPPDDK.....",
        ".......KKKKKKKKKK.......",
        "........................",
        "........................"
    )

    fun koromon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(koromonBase).toSprite(koromonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(koromonBase).shift(0, 1).toSprite(koromonPalette)
        SpritePose.HAPPY -> PixelGrid24(koromonBase).shift(0, -1).apply {
            fillRect(5, 11, 6, 4, 'P')
            fillRect(13, 11, 6, 4, 'P')
            set(7, 12, 'K')
            set(8, 12, 'K')
            set(6, 13, 'K')
            set(9, 13, 'K')
            set(15, 12, 'K')
            set(16, 12, 'K')
            set(14, 13, 'K')
            set(17, 13, 'K')
            fillRect(8, 15, 8, 5, 'P')
            patch(8, 15, listOf(
                "_KKKKKK_",
                "KWWWWWWK",
                "KMMMMMMK",
                "_KMMMMK_",
                "__KKKK__"
            ))
        }.toSprite(koromonPalette)
        SpritePose.EAT -> PixelGrid24(koromonBase).apply {
            fillRect(8, 15, 8, 6, 'P')
            patch(8, 15, listOf(
                "__KKKK__",
                "_KWWWWK_",
                "KWWWWWWK",
                "KMMMMMMK",
                "_KMMMMK_",
                "__KKKK__"
            ))
        }.toSprite(koromonPalette)
        SpritePose.ATTACK -> PixelGrid24(koromonBase).shift(-1, 0).apply {
            set(7, 10, 'K')
            set(8, 11, 'K')
            set(16, 10, 'K')
            set(15, 11, 'K')
            fillRect(8, 15, 8, 5, 'P')
            patch(8, 15, listOf(
                "_KKKKKK_",
                "KWWWWWWK",
                "KMWMMWMK",
                "KMMMMMMK",
                "_KKKKKK_"
            ))
        }.toSprite(koromonPalette)
        SpritePose.SLEEP -> PixelGrid24(koromonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 5, 'P')
            fillRect(13, 12, 6, 5, 'P')
            fillRect(6, 14, 4, 1, 'K')
            fillRect(14, 14, 4, 1, 'K')
        }.toSprite(koromonPalette)
        SpritePose.SAD -> PixelGrid24(koromonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 5, 'P')
            fillRect(13, 12, 6, 5, 'P')
            patch(6, 13, listOf(
                "MMMM",
                "MRWM",
                "_MM_"
            ))
            patch(14, 13, listOf(
                "MMMM",
                "MWRM",
                "_MM_"
            ))
            set(6, 16, 'U')
            set(6, 17, 'U')
            set(7, 18, 'U')
            fillRect(8, 17, 8, 2, 'P')
            set(10, 18, 'M')
            set(11, 17, 'M')
            set(12, 17, 'M')
            set(13, 18, 'M')
        }.toSprite(koromonPalette)
        SpritePose.SICK -> PixelGrid24(koromonBase).squashDown(12).apply {
            fillRect(5, 12, 6, 5, 'P')
            fillRect(13, 12, 6, 5, 'P')
            patch(6, 13, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
            patch(14, 13, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
        }.toSprite(koromonPalette)
    }

    // ───────────────────────────── AGUMON (24x24) ──────────────────────
    // Redesigned chibi Agumon (no tail) on a 24x24 grid with all 8 poses.

    private val agumonBase = listOf(
        "........................",
        ".........KKKKK..........",
        ".......KHOOHHOKK........",
        "......KHOOOOOOOOK.......",
        "......KOOOOOWGOOK.......",
        "....KHHHHOOKEGOODK......",
        "....KHHOOOOKGGOODK......",
        "....KHOOOOOOOOOODK......",
        "....KOOOOOOOOOOODK......",
        "....KOOOOKKWROODK.......",
        ".......KKRRROODDK.......",
        "......KKRRROODDD..KK....",
        ".....KOOOOOODDOOOKOOK...",
        "...KHHHODDDDDOOKDKDKK...",
        "..KWOOOOKOOOOODDKDDDWK..",
        "..KWWWDKOOOOOOODKKKK....",
        "...KKKDDOOOOOODDK.......",
        ".....KDHOOOODDDDD.......",
        "......KHOODDDDDDDK......",
        "......KOOOK..KOOOK......",
        ".....KOOOOK..KOOOOK.....",
        ".....KWWOOK..KWWOOK.....",
        ".....KKKKKK..KKKKKK.....",
        "........................"
    )

    fun agumon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(agumonBase).toSprite(agumonPalette)

        SpritePose.IDLE_2 -> PixelGrid24(agumonBase).shift(0, 1).toSprite(agumonPalette)

        SpritePose.HAPPY -> PixelGrid24(agumonBase).shift(0, -1).apply {
            // Closed happy "^" eye, bounced up one row
            fillRect(10, 3, 5, 3, 'O')
            set(12, 3, 'K')
            set(13, 3, 'K')
            set(11, 4, 'K')
            set(14, 4, 'K')
        }.toSprite(agumonPalette)

        SpritePose.EAT -> PixelGrid24(agumonBase).apply {
            // Wider chomping mouth with a lower fang
            set(13, 9, 'R')
            set(12, 10, 'R')
            set(11, 10, 'W')
            set(11, 11, 'R')
            patch(7, 12, listOf("KRRRK"))
        }.toSprite(agumonPalette)

        SpritePose.ATTACK -> PixelGrid24(agumonBase).shift(-1, 0).apply {
            // Lunge left with a wide roar; the game draws the fireball effect separately
            set(12, 9, 'R')
            set(11, 10, 'R')
            set(10, 11, 'W')
        }.toSprite(agumonPalette)

        SpritePose.SLEEP -> PixelGrid24(agumonBase).squashDown(12).apply {
            // Crouched with a flat closed eyelid
            fillRect(10, 6, 5, 3, 'O')
            patch(11, 7, listOf("KKKK"))
        }.toSprite(agumonPalette)

        SpritePose.SAD -> PixelGrid24(agumonBase).squashDown(12).apply {
            // Slumped brow and blue teardrop under the emerald eye
            set(12, 5, 'K')
            set(13, 4, 'O')
            set(12, 6, 'K')
            set(13, 6, 'O')
            set(14, 6, 'K')
            set(12, 9, 'U')
            set(13, 9, 'U')
            set(12, 10, 'U')
        }.toSprite(agumonPalette)

        SpritePose.SICK -> PixelGrid24(agumonBase).squashDown(12).apply {
            // Dizzy X-shaped eye
            fillRect(10, 6, 5, 3, 'O')
            patch(11, 6, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
        }.toSprite(agumonPalette)
    }
}
