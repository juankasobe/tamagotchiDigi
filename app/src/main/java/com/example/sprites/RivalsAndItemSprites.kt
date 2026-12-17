package com.example.sprites

import androidx.compose.ui.graphics.Color
import com.example.model.RivalDigimon

/**
 * Color pixel-art sprites for the 5 Colosseum rivals and classic V-Pet items/effects
 * (Meat, Protein Pill, Poop, Skull, Syringe, Fireballs, Digital Wall).
 */
object RivalsAndItemSprites {

    private val betamonPalette = mapOf(
        'K' to Color(0xFF102018),
        'G' to Color(0xFF3EB85A),
        'L' to Color(0xFF7FE07E),
        'D' to Color(0xFF1F7A3A),
        'R' to Color(0xFFF2542D),
        'H' to Color(0xFFFF9A3C),
        'Y' to Color(0xFFFFE066),
        'W' to Color(0xFFFFFFFF),
        'E' to Color(0xFFD92638),
        'M' to Color(0xFF8C1A2B),
        'U' to Color(0xFF4FC3F7)
    )

    private val betamonBase = listOf(
        "........................",
        "........................",
        "..........KKKK..........",
        ".........KRRRRK.........",
        "........KRHRRHRK........",
        ".......KRHHRRHHRK.......",
        "......KRRHRRRRHRRK......",
        ".....KRRRRRRRRRRRRK.....",
        "....KKKKKKKKKKKKKKKK....",
        "...KKKGGGGGGGGGGGGKKK...",
        "..KG.KK.GGGGGGGG.KK.GK..",
        "..KGKWEKGGGGGGGGKEWKGK..",
        "..KGKEEKGGGGGGGGKEEKGK..",
        "..KG.KK.GGGGGGGG.KK.GK..",
        "..KKKGKKKKKKKKKKKKGKKK..",
        ".KGGKGKWWKWKKWKWWKGKGGK.",
        ".KGLKGGKKKKKKKKKKGGKLGK.",
        ".KGGK....YYYYYY....KGGK.",
        ".KWWK..YYYYYYYYYY..KWWK.",
        "..KK...YYYYYYYYYY...KK..",
        "........YYYYYYYY........",
        "....KKKKKKKKKKKKKKKK....",
        "........................",
        "........................"
    )

    fun betamon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(betamonBase).toSprite(betamonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(betamonBase).shift(0, 1).toSprite(betamonPalette)
        SpritePose.HAPPY -> PixelGrid24(betamonBase).shift(0, -1).apply {
            fillRect(4, 9, 4, 4, 'G')
            fillRect(16, 9, 4, 4, 'G')
            patch(4, 10, listOf(
                ".KK.",
                "K__K"
            ))
            patch(16, 10, listOf(
                ".KK.",
                "K__K"
            ))
            patch(6, 13, listOf(
                "_KKKKKKKKKK_",
                "KWWWWWWWWWWK",
                "KWMMMMMMMMWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(betamonPalette)
        SpritePose.EAT -> PixelGrid24(betamonBase).apply {
            patch(6, 13, listOf(
                "_KKKKKKKKKK_",
                "KWWWWWWWWWWK",
                "KWKKWWWWKKWK",
                "KWWMMMMMMWWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(betamonPalette)
        SpritePose.ATTACK -> PixelGrid24(betamonBase).shift(-1, 0).apply {
            set(4, 9, 'K')
            set(5, 9, 'K')
            set(6, 9, 'G')
            set(18, 9, 'K')
            set(17, 9, 'K')
            set(16, 9, 'G')
            patch(5, 13, listOf(
                "KKKKKKKKKKKK",
                "KWKWWKKWWKWK",
                "KWWMMMMMMWWK",
                "KWKWWWWWWKWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(betamonPalette)
        SpritePose.SLEEP -> PixelGrid24(betamonBase).squashDown(12).apply {
            fillRect(4, 12, 4, 3, 'G')
            fillRect(16, 12, 4, 3, 'G')
            fillRect(5, 13, 2, 1, 'K')
            fillRect(17, 13, 2, 1, 'K')
        }.toSprite(betamonPalette)
        SpritePose.SAD -> PixelGrid24(betamonBase).squashDown(12).apply {
            fillRect(4, 12, 4, 4, 'G')
            fillRect(16, 12, 4, 4, 'G')
            patch(4, 12, listOf(
                ".KK.",
                "KEEK",
                ".KK."
            ))
            patch(16, 12, listOf(
                ".KK.",
                "KEEK",
                ".KK."
            ))
            set(4, 16, 'U')
            set(4, 17, 'U')
            set(3, 17, 'U')
        }.toSprite(betamonPalette)
        SpritePose.SICK -> PixelGrid24(betamonBase).squashDown(12).apply {
            fillRect(4, 12, 4, 3, 'G')
            fillRect(16, 12, 4, 3, 'G')
            patch(4, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
            patch(16, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
        }.toSprite(betamonPalette)
    }

    private val gazimonPalette = mapOf(
        'K' to Color(0xFF161321),
        'P' to Color(0xFF9685D4),
        'L' to Color(0xFFC6B9F2),
        'D' to Color(0xFF5B4B99),
        'W' to Color(0xFFF7F5FF),
        'Y' to Color(0xFFFFD54F),
        'N' to Color(0xFF2A2338),
        'M' to Color(0xFFFF7A9A),
        'U' to Color(0xFF4FC3F7)
    )

    private val gazimonBase = listOf(
        "........................",
        ".....KK..........KK.....",
        "....KLPK........KPLK....",
        "...KLPPDK......KDPPLK...",
        "..KLLPPDDK....KDDPPLLK..",
        "..KLPPDDKKKKKKKKDDPPLK..",
        "...KKKKKKKKKKKKKKKKKK...",
        "...KPPPPPPPPPPPPPPPPK...",
        "...KLPPPPPPPPPPPPPPLK...",
        "...KLPPPPPPPPPPPPPPLK...",
        "...KPKKKKPPPPPPKKKKPK...",
        "...KPKWYKPPPPPPKYYKPK...",
        "..KK.KNY..WWWW..YNK.KK..",
        ".KWWKKKK.WWWWWW.KKKKWWK.",
        ".KWWWPPPWWWNNWWWPPPWWWK.",
        "..KK.PPPWWKWWKWWPPP.KK..",
        ".....KPP..WWWWWW.PK.....",
        ".....KPPPWWWWWWWWPK.....",
        "....KKKPP.WWWWWW.KKK....",
        "...KPPKPP..WWWW..KPPK...",
        "...KWWKPPPPPPPPPPKWWK...",
        "....KK.KKKKKKKKKK.KK....",
        "........................",
        "........................"
    )

    fun gazimon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(gazimonBase).toSprite(gazimonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(gazimonBase).shift(0, 1).toSprite(gazimonPalette)
        SpritePose.HAPPY -> PixelGrid24(gazimonBase).shift(0, -1).apply {
            fillRect(5, 9, 4, 4, 'P')
            fillRect(15, 9, 4, 4, 'P')
            patch(5, 10, listOf(
                ".KK.",
                "K__K"
            ))
            patch(15, 10, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(gazimonPalette)
        SpritePose.EAT -> PixelGrid24(gazimonBase).apply {
            fillRect(9, 14, 6, 4, 'W')
            patch(9, 14, listOf(
                ".KKKK.",
                "KWMMWK",
                "KWMMWK",
                ".KKKK."
            ))
        }.toSprite(gazimonPalette)
        SpritePose.ATTACK -> PixelGrid24(gazimonBase).shift(-1, 0).apply {
            set(4, 9, 'K')
            set(5, 9, 'K')
            set(6, 9, 'K')
            set(17, 9, 'K')
            set(16, 9, 'K')
            set(15, 9, 'K')
            fillRect(7, 13, 8, 5, 'W')
            patch(7, 13, listOf(
                "..KKKK..",
                ".KWKKWK.",
                ".KMMMMK.",
                ".KWKKWK.",
                "..KKKK.."
            ))
        }.toSprite(gazimonPalette)
        SpritePose.SLEEP -> PixelGrid24(gazimonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 3, 'P')
            fillRect(15, 12, 4, 3, 'P')
            fillRect(5, 13, 4, 1, 'K')
            fillRect(15, 13, 4, 1, 'K')
        }.toSprite(gazimonPalette)
        SpritePose.SAD -> PixelGrid24(gazimonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 4, 'P')
            fillRect(15, 12, 4, 4, 'P')
            patch(5, 12, listOf(
                ".KK.",
                "KYYK",
                "KNNK"
            ))
            patch(15, 12, listOf(
                ".KK.",
                "KYYK",
                "KNNK"
            ))
            set(5, 16, 'U')
            set(5, 17, 'U')
            set(4, 17, 'U')
        }.toSprite(gazimonPalette)
        SpritePose.SICK -> PixelGrid24(gazimonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 3, 'P')
            fillRect(15, 12, 4, 3, 'P')
            patch(5, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
            patch(15, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
        }.toSprite(gazimonPalette)
    }

    private val ogremonPalette = mapOf(
        'K' to Color(0xFF12200F),
        'G' to Color(0xFF55A646),
        'L' to Color(0xFF7FD36A),
        'D' to Color(0xFF336E2A),
        'W' to Color(0xFFF5F3EB),
        'H' to Color(0xFFCFC8B4),
        'R' to Color(0xFFE53935),
        'B' to Color(0xFFA9713B),
        'T' to Color(0xFFFF6B8A),
        'M' to Color(0xFF5A1420),
        'U' to Color(0xFF4FC3F7)
    )

    private val ogremonBase = listOf(
        "........................",
        "...KWWKKWWK..KWWKKWWK...",
        "..KWWKKWWWWWWWWWWKK.KK..",
        "..KWHWWWWWWWWWWWWWWKWWK.",
        "..KWWWWWWWWWWWWWWWWKWHK.",
        "..KKKKKKKKKKKKKKKKKKWWK.",
        ".KWWGGGGGGGGGGGGGGGKWWK.",
        ".KWWGGGGGGGGGGGGGGGKWHK.",
        ".KWWGGGGGGGGGGGGGGGKWWK.",
        "..KKGKKKGGGGGGGGKKKKWWK.",
        "..KGGKKKKGGGGGGKKKKKWHK.",
        "..KGGKRWKGGGGGGKWRKKWWK.",
        "..KGGKRRKGGKKGGKRRKKWWK.",
        "..KGGKKKKKKKKKKKKKKKWHK.",
        "..KKKGKWWKMMMMKWWK.KKKK.",
        ".KGGKGKWWMMMMMMWWKKGGKK.",
        ".KGLKKGKKKKKKKKKKGKGLK..",
        ".KGGKKGGGGGGGGGGGGKGGK..",
        "..KK.KBBBBBBBBBBBB.KK...",
        ".....KBKBKBBBBKBKBK.....",
        ".....KGGKBKBBKBKGGK.....",
        ".....KGGKKKKKKKKGGK.....",
        ".....KWWK......KWWK.....",
        "........................"
    )

    fun ogremon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(ogremonBase).toSprite(ogremonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(ogremonBase).shift(0, 1).toSprite(ogremonPalette)
        SpritePose.HAPPY -> PixelGrid24(ogremonBase).shift(0, -1).apply {
            fillRect(5, 9, 4, 4, 'G')
            fillRect(15, 9, 4, 4, 'G')
            patch(5, 10, listOf(
                ".KK.",
                "K__K"
            ))
            patch(15, 10, listOf(
                ".KK.",
                "K__K"
            ))
            patch(6, 12, listOf(
                "KKKKKKKKKKKK",
                "KWWWWWWWWWWK",
                "KWMMMMMMMMWK",
                "KWMTTTTTTMWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(ogremonPalette)
        SpritePose.EAT -> PixelGrid24(ogremonBase).apply {
            patch(6, 12, listOf(
                "_KKKKKKKKKK_",
                "KWWWWWWWWWWK",
                "KWKWWWWWWKWK",
                "KWMMMMMMMMWK",
                "KWMTTTTTTMWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(ogremonPalette)
        SpritePose.ATTACK -> PixelGrid24(ogremonBase).shift(-1, 0).apply {
            set(4, 9, 'K')
            set(5, 9, 'K')
            set(6, 9, 'K')
            set(17, 9, 'K')
            set(16, 9, 'K')
            set(15, 9, 'K')
            patch(6, 13, listOf(
                "KKKKKKKKKKKK",
                "KWWKMMMMKWWK",
                "KWMMMMMMMMWK",
                "KWKTTTTTTKWK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(ogremonPalette)
        SpritePose.SLEEP -> PixelGrid24(ogremonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 3, 'G')
            fillRect(15, 12, 4, 3, 'G')
            fillRect(6, 13, 2, 1, 'K')
            fillRect(16, 13, 2, 1, 'K')
        }.toSprite(ogremonPalette)
        SpritePose.SAD -> PixelGrid24(ogremonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 4, 'G')
            fillRect(15, 12, 4, 4, 'G')
            patch(5, 12, listOf(
                ".KK.",
                "KRRK",
                ".KK."
            ))
            patch(15, 12, listOf(
                ".KK.",
                "KRRK",
                ".KK."
            ))
            set(5, 16, 'U')
            set(5, 17, 'U')
            set(4, 17, 'U')
        }.toSprite(ogremonPalette)
        SpritePose.SICK -> PixelGrid24(ogremonBase).squashDown(12).apply {
            fillRect(5, 12, 4, 3, 'G')
            fillRect(15, 12, 4, 3, 'G')
            patch(5, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
            patch(15, 12, listOf(
                "K__K",
                "_KK_",
                "K__K"
            ))
        }.toSprite(ogremonPalette)
    }

    private val kuwagamonPalette = mapOf(
        'K' to Color(0xFF1F0E0E),
        'R' to Color(0xFFD93829),
        'L' to Color(0xFFFF6E5E),
        'D' to Color(0xFF8C1D18),
        'S' to Color(0xFFE0E6ED),
        'M' to Color(0xFF8894A3),
        'Y' to Color(0xFFFFEB3B),
        'W' to Color(0xFFCFE8FF),
        'U' to Color(0xFF4FC3F7)
    )

    private val kuwagamonBase = listOf(
        "........................",
        "..........KKKK..........",
        ".......KKKWWWWKKK.......",
        "......KSSSKWWKSSSK......",
        ".....KSSSSKWWKSSSSK.....",
        "....KSSSSSKWWKSSSSSK....",
        "...KSSSSSSKWWKSSSSSSK...",
        "..KSSSSSSSKWWKSSSSSSSK..",
        "..KSSKKKKKKKKKKKKKKSSK..",
        "..KSSKRKKKKRRKKKKRKSSK..",
        "..KSSKRKYYKRRKYYKRKSSK..",
        "..KSSKRKYYKRRKYYKRKSSK..",
        "..KKKKRKKKKRRKKKKRKKKK..",
        "..KKKRRRRRRRRRRRRRRKKK..",
        ".KRRKRRRRRRRRRRRRRRKRRK.",
        ".KRMKRRRRRRRRRRRRRRKMRK.",
        "..KK.RRRRRRRRRRRRRR.KK..",
        ".KRRKRRRRRRRRRRRRRRKRRK.",
        ".KRMKKRRRRRRRRRRRRKKMRK.",
        "..KRRKKRRRRRRRRRRKKRRK..",
        "..KRMK.KKKKKKKKKK.KMRK..",
        "...KK..............KK...",
        "........................",
        "........................"
    )

    fun kuwagamon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(kuwagamonBase).toSprite(kuwagamonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(kuwagamonBase).shift(0, 1).toSprite(kuwagamonPalette)
        SpritePose.HAPPY -> PixelGrid24(kuwagamonBase).shift(0, -1).apply {
            fillRect(7, 8, 4, 4, 'R')
            fillRect(13, 8, 4, 4, 'R')
            patch(7, 9, listOf(
                ".KK.",
                "K__K"
            ))
            patch(13, 9, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(kuwagamonPalette)
        SpritePose.EAT -> PixelGrid24(kuwagamonBase).apply {
            patch(9, 14, listOf(
                ".KKKKKK.",
                "KRRRRRRK",
                "KRRKKRRK",
                ".KKKKKK."
            ))
        }.toSprite(kuwagamonPalette)
        SpritePose.ATTACK -> PixelGrid24(kuwagamonBase).shift(-1, 0).apply {
            fillRect(6, 9, 4, 4, 'R')
            fillRect(12, 9, 4, 4, 'R')
            patch(6, 9, listOf(
                "KKKK",
                "KYYK",
                "KKYK",
                "KKKK"
            ))
            patch(12, 9, listOf(
                "KKKK",
                "KYYK",
                "KYYK",
                "KKKK"
            ))
        }.toSprite(kuwagamonPalette)
        SpritePose.SLEEP -> PixelGrid24(kuwagamonBase).squashDown(12).apply {
            fillRect(7, 12, 4, 3, 'R')
            fillRect(13, 12, 4, 3, 'R')
            fillRect(7, 13, 4, 1, 'K')
            fillRect(13, 13, 4, 1, 'K')
        }.toSprite(kuwagamonPalette)
        SpritePose.SAD -> PixelGrid24(kuwagamonBase).squashDown(12).apply {
            fillRect(7, 12, 4, 4, 'R')
            fillRect(13, 12, 4, 4, 'R')
            patch(7, 12, listOf(
                ".KK.",
                "KYYK",
                "KYYK",
                ".KK."
            ))
            patch(13, 12, listOf(
                ".KK.",
                "KYYK",
                "KYYK",
                ".KK."
            ))
            set(7, 16, 'U')
            set(7, 17, 'U')
            set(6, 17, 'U')
        }.toSprite(kuwagamonPalette)
        SpritePose.SICK -> PixelGrid24(kuwagamonBase).squashDown(12).apply {
            fillRect(7, 12, 4, 3, 'R')
            fillRect(13, 12, 4, 3, 'R')
            patch(7, 12, listOf(
                "Y__Y",
                "_YY_",
                "Y__Y"
            ))
            patch(13, 12, listOf(
                "Y__Y",
                "_YY_",
                "Y__Y"
            ))
        }.toSprite(kuwagamonPalette)
    }

    private val andromonPalette = mapOf(
        'K' to Color(0xFF121821),
        'S' to Color(0xFFCFD8DC),
        'M' to Color(0xFF78909C),
        'G' to Color(0xFF455A64),
        'B' to Color(0xFF29B6F6),
        'C' to Color(0xFF8CEBFF),
        'R' to Color(0xFFFF1744),
        'W' to Color(0xFFFFFFFF),
        'U' to Color(0xFF4FC3F7)
    )

    private val andromonBase = listOf(
        "........................",
        ".....KKKKKKKKKKKKKK.....",
        "....KSSSSSSSSSSSSSSK....",
        "...KSSSSSSSSSSSSSSSSK...",
        "...KSSSSSSSSSSSSSSSSK...",
        "...KKKKKKKKKKKKKKKKKK...",
        "...KKRWRRKKKKKKRRWRKK...",
        "...KKKKKKKKKKKKKKKKKK...",
        "...KSSSSSSSSSSSSSSSSK...",
        "....KSKSKKSKKSKKSKSK....",
        "......KGGGGGGGGGGK......",
        "..KKKK.SB..BB..BS.KKKK..",
        ".KSSSSKSB.BCCB.BSKSSSSK.",
        ".KSMMSKSB.BCCB.BSKSMMSK.",
        "..KSSK.SB..BB..BS.KSSK..",
        "..KK..KGGGGGGGGGGK..KK..",
        ".KSSK.KSSSK..KSSSK.KSSK.",
        ".KSMK.KSSSK..KSSSK.KSMK.",
        ".KSSK.KSSSK..KSSSK.KSSK.",
        "..KK..KGMGK..KGMGK..KK..",
        ".....KSSSSSKKSSSSSK.....",
        ".....KKKKKKKKKKKKKK.....",
        "........................",
        "........................"
    )

    fun andromon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(andromonBase).toSprite(andromonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(andromonBase).shift(0, 1).toSprite(andromonPalette)
        SpritePose.HAPPY -> PixelGrid24(andromonBase).shift(0, -1).apply {
            fillRect(5, 4, 4, 3, 'K')
            fillRect(15, 4, 4, 3, 'K')
            patch(5, 4, listOf(
                ".RR.",
                "R__R"
            ))
            patch(15, 4, listOf(
                ".RR.",
                "R__R"
            ))
            patch(6, 8, listOf(
                "KKKKKKKKKKKK",
                "KGGGGGGGGGGK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(andromonPalette)
        SpritePose.EAT -> PixelGrid24(andromonBase).apply {
            patch(6, 8, listOf(
                "KKKKKKKKKKKK",
                "KSSSSSSSSSSK",
                "KGGGGGGGGGGK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(andromonPalette)
        SpritePose.ATTACK -> PixelGrid24(andromonBase).shift(-1, 0).apply {
            set(4, 6, 'K')
            set(7, 6, 'K')
            set(14, 6, 'K')
            set(17, 6, 'K')
            patch(9, 11, listOf(
                "..BB..",
                ".BCCB.",
                ".BWWB.",
                "..BB.."
            ))
            patch(6, 8, listOf(
                "KKKKKKKKKKKK",
                "KGGGGGGGGGGK",
                "_KKKKKKKKKK_"
            ))
        }.toSprite(andromonPalette)
        SpritePose.SLEEP -> PixelGrid24(andromonBase).squashDown(12).apply {
            fillRect(5, 8, 4, 1, 'K')
            fillRect(15, 8, 4, 1, 'K')
            fillRect(6, 8, 2, 1, 'S')
            fillRect(16, 8, 2, 1, 'S')
        }.toSprite(andromonPalette)
        SpritePose.SAD -> PixelGrid24(andromonBase).squashDown(12).apply {
            fillRect(5, 8, 4, 1, 'K')
            fillRect(15, 8, 4, 1, 'K')
            patch(5, 8, listOf("RR__"))
            patch(15, 8, listOf("__RR"))
            set(5, 10, 'U')
            set(5, 11, 'U')
            set(4, 11, 'U')
        }.toSprite(andromonPalette)
        SpritePose.SICK -> PixelGrid24(andromonBase).squashDown(12).apply {
            fillRect(5, 7, 4, 3, 'K')
            fillRect(15, 7, 4, 3, 'K')
            patch(5, 7, listOf(
                "S__S",
                "_SS_",
                "S__S"
            ))
            patch(15, 7, listOf(
                "S__S",
                "_SS_",
                "S__S"
            ))
        }.toSprite(andromonPalette)
    }

    fun rival(rival: RivalDigimon, attackPose: Boolean): PixelSprite {
        val pose = if (attackPose) SpritePose.ATTACK else SpritePose.IDLE_1
        return rivalPose(rival, pose)
    }

    fun rivalPose(rival: RivalDigimon, pose: SpritePose): PixelSprite = when (rival) {
        RivalDigimon.BETAMON -> betamon(pose)
        RivalDigimon.GAZIMON -> gazimon(pose)
        RivalDigimon.OGREMON -> ogremon(pose)
        RivalDigimon.KUWAGAMON -> kuwagamon(pose)
        RivalDigimon.ANDROMON -> andromon(pose)
    }

    // ────────────────────────── CLASSIC ITEMS ───────────────────────────

    private val meatPalette = mapOf(
        'K' to Color(0xFF2B1810),
        'W' to Color(0xFFFFF8E8), // bone
        'R' to Color(0xFFD94A38), // juicy red meat
        'P' to Color(0xFFFF8A75), // meat highlight
        'D' to Color(0xFF9C2C1E)  // meat shadow
    )

    val meatFull = PixelSprite(
        rows = listOf(
            "....KKKK....",
            "..KKPPPPKK..",
            ".KPPPRRRRRK.",
            "KWWRRRRRRDK.",
            "KWWRRRWWRDK.",
            ".KPRRRRRDDK.",
            "..KKDDDDKK..",
            "....KKKK...."
        ),
        palette = meatPalette
    )

    val meatHalf = PixelSprite(
        rows = listOf(
            ".....KKK....",
            "....KPPPK...",
            "....KRRRDK..",
            "KWWKRRRRDK..",
            "KWWKRRWWDK..",
            "....KRRDDK..",
            ".....KKKK...",
            "............"
        ),
        palette = meatPalette
    )

    val meatBone = PixelSprite(
        rows = listOf(
            "............",
            "............",
            ".KK......KK.",
            "KWWKKKKKKWWK",
            "KWWWWWWWWWWK",
            ".KK......KK.",
            "............",
            "............"
        ),
        palette = meatPalette
    )

    val proteinPill = PixelSprite(
        rows = listOf(
            "...KKKKKK...",
            "..KBBWWWWW..",
            ".KBBBWWWWWKK",
            ".KBBBWBBWWWK",
            ".KBBWWBBWWWK",
            ".KBBBWWWWWWK",
            "..KBBWWWWKK.",
            "...KKKKKK..."
        ),
        palette = mapOf(
            'K' to Color(0xFF182230),
            'B' to Color(0xFF2997FF),
            'W' to Color(0xFFF5FAFF)
        )
    )

    private val poopPalette = mapOf(
        'K' to Color(0xFF26170E),
        'B' to Color(0xFF8D5524),
        'L' to Color(0xFFB8763C),
        'D' to Color(0xFF5C3414),
        'S' to Color(0xFF8BC34A) // tiny stink wisp
    )

    val poopFrame1 = PixelSprite(
        rows = listOf(
            "...S..S...",
            "....KK....",
            "...KLLK...",
            "..KLLLLK..",
            ".KLLBBBDDK",
            "KLBBBBBBBK",
            "KBBBBDDDDK",
            ".KKKKKKKK."
        ),
        palette = poopPalette
    )

    val poopFrame2 = PixelSprite(
        rows = listOf(
            "..S..S....",
            "....KK....",
            "...KLLK...",
            "..KLLLLK..",
            ".KLLBBBDDK",
            "KLBBBBBBBK",
            "KBBBBDDDDK",
            ".KKKKKKKK."
        ),
        palette = poopPalette
    )

    val skullSprite = PixelSprite(
        rows = listOf(
            "..KKKKKK..",
            ".KWWWWWWK.",
            "KWWKWWKWWK",
            "KWWKWWKWWK",
            "KWWWWWWWWK",
            ".KWWKKWWK.",
            "..KWWWWK..",
            "..KWKWKK.."
        ),
        palette = mapOf(
            'K' to Color(0xFF1B1520),
            'W' to Color(0xFFF0EDF7)
        )
    )

    val syringeSprite = PixelSprite(
        rows = listOf(
            "......KK..",
            ".....KSSK.",
            "....KCSSK.",
            "...KCCSK..",
            "..KCCSK...",
            ".KWWKK....",
            "KWK.......",
            "K........."
        ),
        palette = mapOf(
            'K' to Color(0xFF16202A),
            'S' to Color(0xFFB0BEC5),
            'C' to Color(0xFF42E39B),
            'W' to Color(0xFFFFFFFF)
        )
    )

    fun fireballSprite(coreColor: Color, big: Boolean): PixelSprite {
        val palette = mapOf(
            'K' to Color(0xFF26100A),
            'W' to Color(0xFFFFFFFF),
            'Y' to Color(0xFFFFEE58),
            'C' to coreColor
        )
        return if (big) {
            PixelSprite(
                rows = listOf(
                    "...KKKK...",
                    "..KCCCCKK.",
                    ".KCYYYYCCK",
                    "KCYWWWYCCK",
                    "KCYWWWYCCK",
                    ".KCYYYYCCK",
                    "..KCCCCKK.",
                    "...KKKK..."
                ),
                palette = palette
            )
        } else {
            PixelSprite(
                rows = listOf(
                    "..KKKK..",
                    ".KCCCCK.",
                    "KCWYYCCK",
                    "KCWYYCCK",
                    ".KCCCCK.",
                    "..KKKK.."
                ),
                palette = palette
            )
        }
    }

    val digitalWall = PixelSprite(
        rows = listOf(
            "KKKKKKKK",
            "KBBKBBBK",
            "KBBKBBBK",
            "KKKKKKKK",
            "KBBBKBBK",
            "KBBBKBBK",
            "KKKKKKKK",
            "KBBKBBBK",
            "KBBKBBBK",
            "KKKKKKKK"
        ),
        palette = mapOf(
            'K' to Color(0xFF1B2433),
            'B' to Color(0xFF567396)
        )
    )

    // ─────────────────────── EMOTION FX SPRITES ─────────────────────────

    val happyHeart = PixelSprite(
        rows = listOf(
            ".KK..KK.",
            "KRRKKRRK",
            "KRWRRRRK",
            "KRRRRRRK",
            ".KRRRRK.",
            "..KRRK..",
            "...KK..."
        ),
        palette = mapOf(
            'K' to Color(0xFF2B0E18),
            'R' to Color(0xFFFF4D7D),
            'W' to Color(0xFFFFC1D3)
        )
    )

    val happySparkle = PixelSprite(
        rows = listOf(
            "...Y...",
            "...Y...",
            "..YWY..",
            "YYWWWYY",
            "..YWY..",
            "...Y...",
            "...Y..."
        ),
        palette = mapOf(
            'Y' to Color(0xFFFFD54F),
            'W' to Color(0xFFFFFFFF)
        )
    )

    val sadCloudFrame1 = PixelSprite(
        rows = listOf(
            "..KKKK..",
            ".KGGGGK.",
            "KGGGGGGK",
            ".KKKKKK.",
            "..B..B..",
            "..B.....",
            ".....B.."
        ),
        palette = mapOf(
            'K' to Color(0xFF1E293B),
            'G' to Color(0xFF78909C),
            'B' to Color(0xFF4FC3F7)
        )
    )

    val sadCloudFrame2 = PixelSprite(
        rows = listOf(
            "..KKKK..",
            ".KGGGGK.",
            "KGGGGGGK",
            ".KKKKKK.",
            ".....B..",
            "..B..B..",
            "..B....."
        ),
        palette = mapOf(
            'K' to Color(0xFF1E293B),
            'G' to Color(0xFF78909C),
            'B' to Color(0xFF4FC3F7)
        )
    )

    val sadTeardrop = PixelSprite(
        rows = listOf(
            "..K..",
            ".KBK.",
            "KWWBK",
            "KBBBK",
            ".KKK."
        ),
        palette = mapOf(
            'K' to Color(0xFF142840),
            'B' to Color(0xFF29B6F6),
            'W' to Color(0xFFE1F5FE)
        )
    )
}
