package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for Greymon, Tyranomon, and Meramon
 * with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 * ATTACK poses show posture/expression only; the game renders the fireball effect itself.
 */
object DinoAndFlameChampionSprites24 {

    private val greymonPalette = mapOf(
        'K' to Color(0xFF150E0C),
        'B' to Color(0xFF5C3A2A),
        'N' to Color(0xFF3A2219),
        'L' to Color(0xFF80543C),
        'J' to Color(0xFFD9B98A),
        'E' to Color(0xFFF01414),
        'T' to Color(0xFFF88808),
        'H' to Color(0xFFFFB040),
        'D' to Color(0xFFC84808),
        'S' to Color(0xFF0A4090),
        'P' to Color(0xFF0868E8),
        'C' to Color(0xFFC8C8C8),
        'W' to Color(0xFFF8F8F8),
        'U' to Color(0xFF4FC3F7)
    )

    private val greymonBase = listOf(
        "........................",
        "..KBK........KBK........",
        ".KBBKKKKKKKKKKBBK.......",
        ".KBBK.KKKKKK.KBBK.......",
        ".KBBBBBBBBBBBBBBBBK.....",
        ".KBBLLBBBBBBBBBBBNNK....",
        ".KBBBBBKEEKBBBBBBNNK....",
        ".KBBBBBKEEKBBBBBNNNK....",
        ".KBBBBBBBBBBBBBBNNNK....",
        ".KJJJJJJJJJJJJNNK.......",
        ".KJWJWJWKJKJKJNNK.......",
        "....KHHTSSDDSDKK.KKTHTK.",
        "....KTSTPTSTTDKKKKPTDKK.",
        "....KTTSTHTTSTPKKTTSKK..",
        "..KWWK.TSTHTTSTKTTDSKK..",
        "..KWWK.TSTHTTSTKHDDDSK..",
        "..KKKKKKDTTTSSTDDDTK....",
        "...KKKKTTDTDTHTDKKK.....",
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
            fillRect(7, 5, 4, 3, 'B')
            patch(7, 5, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(greymonPalette)
        SpritePose.EAT -> PixelGrid24(greymonBase).apply {
            patch(1, 9, listOf(
                "KJJJJJJJJJJJJNNK.......",
                "KKKKKKKKKKKKKKKK.......",
                "KJJWJWJWJWJWJNK........",
                "KKKKKKKKKKKKKKK........"
            ))
        }.toSprite(greymonPalette)
        SpritePose.ATTACK -> PixelGrid24(greymonBase).shift(-1, 0).apply {
            fillRect(6, 5, 4, 3, 'B')
            patch(6, 5, listOf(
                "KKKK",
                "_KEE",
                "__KK"
            ))
            patch(0, 9, listOf(
                "KJJWJWJWJWJWJNNK.......",
                "KKKKKKKKKKKKKKKK.......",
                "KJJWJWJWJWJWJNK........",
                "KKKKKKKKKKKKKKK........"
            ))
        }.toSprite(greymonPalette)
        SpritePose.SLEEP -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(7, 8, 4, 3, 'B')
            patch(7, 9, listOf("KKKK"))
        }.toSprite(greymonPalette)
        SpritePose.SAD -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(7, 8, 4, 3, 'B')
            patch(8, 8, listOf("EE"))
            set(7, 10, 'U')
            set(7, 11, 'U')
            set(6, 11, 'U')
        }.toSprite(greymonPalette)
        SpritePose.SICK -> PixelGrid24(greymonBase).squashDown(12).apply {
            fillRect(7, 8, 4, 3, 'B')
            patch(7, 8, listOf(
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
        ".....KKKGGGK............",
        "....KRRRRGGGK...........",
        "...KRRRRRRLGK...........",
        ".KKRRRESRRRGGK..........",
        ".RRRRRRRRRDLGK..........",
        ".RRRRRRRRRSGGKK.........",
        ".RRRRRRRRSSKGGGK........",
        ".KKKKKKRRRRSGGKK........",
        ".....KRRRRSSKGGGK.......",
        "....KBHRRRSSSLGGK.......",
        "...KBBBBRRRSSSGGK.......",
        "...KBBBBBRRRSRKGGK......",
        "...KBBBRRRRRRRSLGKK.....",
        "...KBBBRRRRRRRSSGGGK....",
        "....KBBBBBKRRRSSRLGKK...",
        "....KBBBBBKRRSSSRRGGGK..",
        ".....KBBBBKRRRSRRRRLGRK.",
        "......KKBBBRRRRRRRRRRRK.",
        ".......KRRKKRRRKRRRRRK..",
        "......KRRRKKRRRKKKKKK...",
        ".......KKK.KBBRK........",
        "............KKK.........",
        "........................"
    )

    fun tyranomon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(tyranomonBase).toSprite(tyranomonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(tyranomonBase).shift(0, 1).toSprite(tyranomonPalette)
        SpritePose.HAPPY -> PixelGrid24(tyranomonBase).shift(0, -1).apply {
            fillRect(6, 2, 4, 3, 'R')
            patch(6, 2, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.EAT -> PixelGrid24(tyranomonBase).apply {
            patch(1, 8, listOf(
                "KKKKKKK",
                "RWKWKRR",
                "RRRRRRK"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.ATTACK -> PixelGrid24(tyranomonBase).shift(-1, 0).apply {
            fillRect(5, 3, 4, 3, 'R')
            patch(5, 3, listOf(
                "KKKK",
                "CEER",
                "KKKK"
            ))
            patch(0, 8, listOf(
                "KRRRRRRK.",
                "KWKWKWKW.",
                "KRRRRRRK."
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.SLEEP -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(6, 6, 4, 3, 'R')
            patch(7, 6, listOf("KK"))
        }.toSprite(tyranomonPalette)
        SpritePose.SAD -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(6, 6, 4, 3, 'R')
            patch(7, 6, listOf("CE"))
            set(6, 8, 'U')
            set(6, 9, 'U')
            set(5, 9, 'U')
        }.toSprite(tyranomonPalette)
        SpritePose.SICK -> PixelGrid24(tyranomonBase).squashDown(12).apply {
            fillRect(6, 6, 4, 3, 'R')
            patch(6, 6, listOf(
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
