package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for Greymon, Tyranomon, and Meramon
 * with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 * ATTACK poses show posture/expression only; the game renders the fireball effect itself.
 */
object DinoAndFlameChampionSprites24 {

    private val greymonPalette = mapOf(
        'K' to Color(0xFF0A0A0A),
        'B' to Color(0xFF4A2A1A),
        'L' to Color(0xFF6B4A38),
        'J' to Color(0xFFC8A46A),
        'E' to Color(0xFFF01010),
        'T' to Color(0xFFF88808),
        'H' to Color(0xFFFFB040),
        'D' to Color(0xFFC84808),
        'S' to Color(0xFF0A4090),
        'P' to Color(0xFF0868E8),
        'C' to Color(0xFFC8C8C8),
        'W' to Color(0xFFF8F8F8),
        'R' to Color(0xFFC8241C),
        'U' to Color(0xFF4FC3F7)
    )

    private val greymonBase = listOf(
        "........................",
        "..KKK........KKK........",
        ".KKKKKKKKKKKKKKK........",
        ".KKKKKKKLLKKKLLK........",
        ".KKKKBKLBBBLBBKK........",
        ".KKKKKBBBKKKKKK.........",
        ".KLKLBKBDEKBBKK.........",
        ".KBBBBBBKBLKSKK.........",
        ".KLBBBBBBBLLDKK.........",
        ".KLBBBBKDTTTDK......KK..",
        ".KKWKWKTTTTTDKK...KKKKK.",
        "..KKKHHTSSDDSDKK.KKTJTK.",
        "...KKKKKKDKPDTKKKKPTDKK.",
        "...KTKKKKTTTTTTTKTTSKK..",
        "..KKTWTKKTDTKTTDSTTDK...",
        "..KKKKKKKTTKKKWDDDSKK...",
        "..KKKKKKDTTTSSTDDDTK....",
        "...KKKKTTDTDTLTDKKK.....",
        "......KKDDKDKKTTDK......",
        ".....KKTTDDKKKTDDKK.....",
        "....KCCCTDDKKTTTTTK.....",
        "....KKKKKKKKKKKKKKK.....",
        ".....KKKKKK.KKKKKK......",
        "........................"
    )

    fun greymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(greymonBase).toSprite(greymonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(greymonBase).shift(0, 1).toSprite(greymonPalette)
        SpritePose.HAPPY -> PixelGrid24(greymonBase).shift(0, -1).apply {
            fillRect(8, 5, 3, 2, 'B')
            patch(8, 5, listOf(
                ".K.",
                "K_K"
            ))
        }.toSprite(greymonPalette)
        SpritePose.EAT -> PixelGrid24(greymonBase).apply {
            patch(0, 10, listOf(
                "KKKKKKKK",
                "KWKWKRRR",
                "KRRRRRRK"
            ))
        }.toSprite(greymonPalette)
        SpritePose.ATTACK -> PixelGrid24(greymonBase).shift(-1, 0).apply {
            fillRect(7, 6, 3, 2, 'B')
            patch(7, 6, listOf(
                "EE",
                "KK"
            ))
            patch(0, 10, listOf(
                "KKKKKKKK",
                "KWKWKRRR",
                "KRRRRRRK"
            ))
        }.toSprite(greymonPalette)
        SpritePose.SLEEP -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(8, 8, 3, 2, 'B')
            patch(8, 9, listOf("KKK"))
        }.toSprite(greymonPalette)
        SpritePose.SAD -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(8, 8, 3, 2, 'B')
            patch(9, 8, listOf("E"))
            set(8, 10, 'U')
            set(8, 11, 'U')
            set(7, 11, 'U')
        }.toSprite(greymonPalette)
        SpritePose.SICK -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(8, 8, 3, 2, 'B')
            patch(8, 8, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
        }.toSprite(greymonPalette)
    }

    private val tyranomonPalette = mapOf(
        'K' to Color(0xFF242424),
        'R' to Color(0xFFC83828),
        'H' to Color(0xFFDE5A3C),
        'D' to Color(0xFF8E2B1B),
        'G' to Color(0xFF306C23),
        'L' to Color(0xFF4F9A33),
        'B' to Color(0xFFB8B8B8),
        'M' to Color(0xFF7A7E86),
        'S' to Color(0xFF484858),
        'E' to Color(0xFF4898B8),
        'C' to Color(0xFF9ED8F0),
        'W' to Color(0xFFF8F8F8),
        'U' to Color(0xFF4FC3F7)
    )

    private val tyranomonBase = listOf(
        "........................",
        "........KKKKKK..GGG.....",
        ".......KRRRRRRK.LGG.....",
        ".....KKKRRRKKKRRK.......",
        "...KKRRRRKKESRRRKGGG....",
        "...KKRRRRKKESRRRKGGG....",
        ".KKRRRRSRRRRRRSSKLGG....",
        ".KKKKKKKKRRRSSSSSK......",
        "...KRRRRRRRRRRRRKKGGG...",
        "...KRRRRRRRRRRRRKKGGG...",
        "....KKKKKKKRRSSSSKLLG...",
        ".......KRRRRRRRRSKKK....",
        "....KKKRBBBBKKRRRKKK....",
        "....KKKRBBBBKKRRRKKK....",
        "...KBKKBBBBKBRRRRRKKKKK.",
        "...KRKKBBBBKRBRRKRKKRRK.",
        "....KKKBBBBBKKKKRRSSRK..",
        "....KKKBBBBBKKKKRRSSRK..",
        "...KKRRKBBBBBRKKRRRRK...",
        ".KKBKRRRKKKKKKBBKBKKBK..",
        ".KKKKKKKKKK..KKKKKKKKK..",
        "........................",
        "........................",
        "........................"
    )

    fun tyranomon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(tyranomonBase).toSprite(tyranomonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(tyranomonBase).shift(0, 1).toSprite(tyranomonPalette)
        SpritePose.HAPPY -> PixelGrid24(tyranomonBase).shift(0, -1).apply {
            fillRect(10, 4, 4, 2, 'R')
            patch(10, 4, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.EAT -> PixelGrid24(tyranomonBase).apply {
            patch(1, 7, listOf(
                "KKKKKKKKKK",
                "KWKWKWKRRR",
                "KRRRRRRRRR"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.ATTACK -> PixelGrid24(tyranomonBase).shift(-1, 0).apply {
            fillRect(9, 5, 4, 2, 'R')
            patch(9, 5, listOf(
                "KKKK",
                "_CC_"
            ))
            patch(0, 7, listOf(
                "KKKKKKKKKK",
                "KWKWKWKRRR",
                "KRRRRRRRRR"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.SLEEP -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(10, 7, 4, 2, 'R')
            patch(10, 8, listOf("KKKK"))
        }.toSprite(tyranomonPalette)
        SpritePose.SAD -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(10, 7, 4, 2, 'R')
            patch(11, 7, listOf("ES"))
            set(6, 10, 'U')
            set(6, 11, 'U')
            set(5, 11, 'U')
        }.toSprite(tyranomonPalette)
        SpritePose.SICK -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(10, 7, 4, 2, 'R')
            patch(10, 7, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
        }.toSprite(tyranomonPalette)
    }

    private val meramonPalette = mapOf(
        'K' to Color(0xFF0A0503),
        'O' to Color(0xFFF85808),
        'A' to Color(0xFFF8A028),
        'H' to Color(0xFFFFC858),
        'R' to Color(0xFFC80808),
        'D' to Color(0xFFA82808),
        'W' to Color(0xFFFFFFFF),
        'U' to Color(0xFF4FC3F7)
    )

    private val meramonBase = listOf(
        "........................",
        ".......KKKKKKKK.........",
        ".......KKOKOKRKK........",
        ".......KKROOAAAKK.......",
        "......KOORROOAAKK.......",
        "......KKORROOAAKK.......",
        ".......KKOOOOAKK........",
        ".....KKKKKOOROOKK.......",
        "....KKOOOOROROOAAK......",
        "....KKRRROOOOAAOAKK.....",
        "..KKKORRROOOOAAORKKK....",
        ".KKKKOOOOOOROAOROAKKK...",
        ".KKKKOOOKRRROOOKOOKOKK..",
        ".KKORROKKKRRROKKROAOKK..",
        "..KOOROKKROOOOKKRRAKK...",
        "...KOOOOKOOOOOAKOOAKK...",
        "....KOOKROORROAKOOOK....",
        ".....KKKOOOKROOAKKK.....",
        "......KRROOKROOAKK......",
        "......KRRROKOOROKK......",
        ".....KKROOKKKOROOKK.....",
        ".....KKKKKKKKKKKKKK.....",
        "......KKKKK.KKKKKK......",
        "........................"
    )

    fun meramon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(meramonBase).toSprite(meramonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(meramonBase).shift(0, 1).toSprite(meramonPalette)
        SpritePose.HAPPY -> PixelGrid24(meramonBase).shift(0, -1).apply {
            patch(8, 2, listOf(
                ".K.",
                "K_K"
            ))
            patch(12, 2, listOf(
                ".K.",
                "K_K"
            ))
        }.toSprite(meramonPalette)
        SpritePose.EAT -> PixelGrid24(meramonBase).apply {
            patch(9, 4, listOf(
                "KKKKK",
                "KHRHK",
                "KKKKK"
            ))
        }.toSprite(meramonPalette)
        SpritePose.ATTACK -> PixelGrid24(meramonBase).shift(-1, 0).apply {
            fillRect(7, 3, 3, 2, 'A')
            patch(7, 3, listOf(
                "WW_",
                "_WW"
            ))
            fillRect(12, 3, 3, 2, 'A')
            patch(12, 3, listOf(
                "_WW",
                "WW_"
            ))
        }.toSprite(meramonPalette)
        SpritePose.SLEEP -> PixelGrid24(meramonBase).squashDown(12).apply {
            fillRect(9, 4, 5, 2, 'R')
            patch(8, 5, listOf(
                ".K.",
                "K_K"
            ))
            patch(12, 5, listOf(
                ".K.",
                "K_K"
            ))
        }.toSprite(meramonPalette)
        SpritePose.SAD -> PixelGrid24(meramonBase).squashDown(12).apply {
            fillRect(8, 5, 2, 2, 'W')
            fillRect(12, 5, 2, 2, 'W')
            set(8, 8, 'U')
            set(8, 9, 'U')
            set(7, 9, 'U')
            set(14, 8, 'U')
            set(14, 9, 'U')
        }.toSprite(meramonPalette)
        SpritePose.SICK -> PixelGrid24(meramonBase).squashDown(12).apply {
            patch(8, 5, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
            patch(12, 5, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
        }.toSprite(meramonPalette)
    }
}
