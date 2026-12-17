package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for Greymon, Tyranomon, and Meramon
 * with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 */
object DinoAndFlameChampionSprites24 {

    private val greymonPalette = mapOf(
        'K' to Color(0xFF1A120E), // crisp outline
        'B' to Color(0xFF8C532B), // brown skull helmet
        'N' to Color(0xFF5A3116), // helmet dark shade
        'W' to Color(0xFFFCF8EE), // ivory horns, teeth & claws
        'O' to Color(0xFFF48C22), // vibrant orange scales
        'H' to Color(0xFFFFC44D), // sunlit orange highlight
        'D' to Color(0xFFC25510), // deep orange shadow
        'T' to Color(0xFF1B5EAD), // iconic blue tiger stripes
        'G' to Color(0xFF39DE6A), // fierce green eye
        'R' to Color(0xFFD93025), // jaw interior
        'Y' to Color(0xFFFFEE58), // Mega Flame core
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val tyranomonPalette = mapOf(
        'K' to Color(0xFF1A1112),
        'R' to Color(0xFFD93628), // iconic scarlet scales
        'L' to Color(0xFFFF6854), // bright crimson highlight
        'D' to Color(0xFF941C16), // deep red shadow
        'C' to Color(0xFFF6E6B8), // broad cream belly plates
        'B' to Color(0xFFD6C08A), // belly plate shadow
        'G' to Color(0xFF4CE062), // fierce emerald eye
        'S' to Color(0xFF2E9E44), // emerald dorsal spikes
        'W' to Color(0xFFFAFAFA), // sharp white fangs & claws
        'Y' to Color(0xFFFFEE58), // Fire Breath core
        'M' to Color(0xFF8C1414), // open mouth interior
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val meramonPalette = mapOf(
        'K' to Color(0xFF26100A),
        'W' to Color(0xFFFFFFFF), // white-hot eye & core
        'Y' to Color(0xFFFFF176), // bright yellow flame
        'A' to Color(0xFFFFB300), // amber fire
        'O' to Color(0xFFFF6D00), // blazing orange body
        'R' to Color(0xFFD82B16), // deep crimson flame edge
        'D' to Color(0xFF8C2512), // dimmed ember (sleep/sad)
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    // ───────────────────────────── GREYMON (24x24) ──────────────────────

    private val greymonBase = listOf(
        "..............K..K......",
        ".............KWKKWK.....",
        "......KKKKKK.KWWKWWK....",
        "..K..KBBBBBBKKBWWBKK....",
        ".KWKKBBBBBBBBBBBBBBK....",
        ".KWWKBBBBWGBBNBBBBBK....",
        "..KKKBBBBBGNBNBBBBK.....",
        "...KBBBBBBNNNNBBOOK.....",
        "...KHOWKOWOOOOOOTOK.....",
        "....KKKKKKOOOOOOTOOK....",
        ".....KHOOOOOOOOOOOOKK...",
        "......KKKKTOOOOOOOTOOK..",
        "....KKHOOOOOOOOOOOTODKK.",
        "...KWWKHOOOOOTOOOOOTDDDK",
        "....KKKDOOOOOTOOOOOTDDDK",
        "......KDOOOOOOOOOOODDDKK",
        "......KTOOOOOKKTOOOOK...",
        ".....KHOOOOOK..KOOOOK...",
        ".....KOOOOOOK..KTOOOK...",
        "....KWHOOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................",
        "........................"
    )

    private val greymonAttackRows = listOf(
        ".............K..K.......",
        "............KWKKWK......",
        ".....KKKKKK.KWWKWWK.....",
        ".K..KBBBBBBKKBWWBKK.....",
        "KWKKBBBBBBBBBBBBBBK.....",
        "KWWKBBBBWGBBNBBBBBK.....",
        ".KKKBBBBBGNBNBBBBK......",
        "..KBBBBBBNNNNBBOOK......",
        ".KYWWRRROOOOOOOTOK......",
        "..KYWRRROOOOOOOTOOK.....",
        "....KOWKKOOOOOOOOKKK....",
        "...KWWK..KKHOOOOOOTODKK.",
        "..KWWOKKKHOOOOTOOOOOTDDK",
        "...KKKDOOOOOOOTOOOOOTDDK",
        "......KDOOOOOOOOOOODDDKK",
        "......KTOOOOOKKTOOOOK...",
        ".....KHOOOOOK..KOOOOK...",
        "....KWHOOOOOK..KWHOOOK..",
        "....KWWOOOOOK..KWWOOOK..",
        "....KKKKKKKK...KKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val greymonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "..............K..K......",
        ".............KWKKWK.....",
        "......KKKKKK.KWWKWWK....",
        "..K..KBBBBBBKKBWWBKK....",
        ".KWKKBBBBBBBBBBBBBBK....",
        ".KWWKBBBBKKKBNBBBBBK....",
        "..KKKBBBBNNNNBBOOKKKK...",
        "...KHOOOOOOOOOOOOTOOKK..",
        "....KKOOOOOOTOOOOOTODKK.",
        ".....KDOOOOOTOOOOOTDDDDK",
        ".....KDOOOOOOOOOOODDDDKK",
        "....KWWOOOOOOKKWWOOOOOK.",
        "....KKKKKKKKKKKKKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun greymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(greymonBase).shift(0, 1).toSprite(greymonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(greymonBase).shift(0, 2).toSprite(greymonPalette)
        SpritePose.HAPPY -> PixelGrid24(greymonBase).shift(0, -1).apply {
            patch(8, 4, listOf(
                "BKKB",
                "KBBK"
            ))
            patch(4, 7, listOf(
                "HOWRRRO",
                ".KKKKKO"
            ))
            patch(2, 10, listOf(
                "KWWK",
                "KWWK"
            ))
        }.toSprite(greymonPalette)
        SpritePose.EAT -> PixelGrid24(greymonBase).shift(0, 1).apply {
            patch(4, 9, listOf(
                "HOWRRRO",
                "KORRRRO",
                ".KKKKKO"
            ))
        }.toSprite(greymonPalette)
        SpritePose.ATTACK -> PixelGrid24(greymonAttackRows).shift(0, 1).toSprite(greymonPalette)
        SpritePose.SLEEP -> PixelGrid24(greymonSleepRows).shift(0, 2).toSprite(greymonPalette)
        SpritePose.SAD -> PixelGrid24(greymonBase).squashDown(12).apply {
            patch(7, 6, listOf(
                "BKKB",
                "BGNB",
                "BUUB"
            ))
        }.toSprite(greymonPalette)
        SpritePose.SICK -> PixelGrid24(greymonBase).squashDown(12).apply {
            patch(7, 6, listOf(
                "KBK",
                "BKB",
                "KBK"
            ))
        }.toSprite(greymonPalette)
    }

    // ──────────────────────────── TYRANOMON (24x24) ─────────────────────

    private val tyranomonBase = listOf(
        "........................",
        ".......KKKKKKKK.K.......",
        ".....KKLLRRRRRRKSK......",
        "....KLLLRRRRRRRKSSK.....",
        "...KLLLRWGRRRRRRKSK.....",
        "..KLLRRRGGKRRRRRKK......",
        "..KRRRRRRRRRRRRKSK......",
        "..KRRWRRWRRWRRRKSSK.....",
        "...KKKKKKKKKRRRKSK......",
        ".........KKCRRRKK.......",
        "......KKKCCCRRRKSK......",
        "....KKRRCCCCRRRRKSSK....",
        "...KWWKCCCCCRRRRRKDK....",
        "....KKKCBCCCRRRRRRDDK...",
        "......KCCBCCRRRRRRDDDK..",
        "......KCCCCCRRRRRDDDDK..",
        "......KRRRRRKKRRRRDDK...",
        ".....KLRRRRKK.KRRRRK....",
        ".....KRRRRRK..KRRRRK....",
        "....KWRRRRRK..KWRRRK....",
        "....KWWRRRRK..KWWRRK....",
        "....KKKKKKKK..KKKKKK....",
        "........................",
        "........................"
    )

    private val tyranomonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        ".......KKKKKKKK.K.......",
        ".....KKLLRRRRRRKSK......",
        "....KLLLRRRRRRRKSSK.....",
        "...KLLLRKKKRRRRRKSK.....",
        "..KLLRRRRRRRRRRRKKK.....",
        "..KRRRRRRRRRRRRRRKSK....",
        "...KKKCCCCCRRRRRRRKDK...",
        ".....KCBCCCRRRRRRRDDDK..",
        ".....KCCCCCRRRRRRDDDDK..",
        ".....KRRRRRRRRRRRDDDKK..",
        "....KWWRRRRRKKWWRRRRRK..",
        "....KKKKKKKKKKKKKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun tyranomon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(tyranomonBase).shift(0, 1).toSprite(tyranomonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(tyranomonBase).shift(0, 2).toSprite(tyranomonPalette)
        SpritePose.HAPPY -> PixelGrid24(tyranomonBase).shift(0, -1).apply {
            patch(7, 3, listOf(
                "RKKR",
                "KRRK"
            ))
            patch(3, 6, listOf(
                "RRWMMMMMW",
                ".KKMMMMMK"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.EAT -> PixelGrid24(tyranomonBase).shift(0, 1).apply {
            patch(2, 6, listOf(
                "KRRWMMMMMM",
                "KRRMMMMMMM",
                ".KKWMMMMWK"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.ATTACK -> PixelGrid24(tyranomonBase).shift(-1, 0).apply {
            patch(1, 5, listOf(
                "KYYWMMMMMM",
                "KYYWMMMMMM",
                ".KKYMMMMMK"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.SLEEP -> PixelGrid24(tyranomonSleepRows).shift(0, 2).toSprite(tyranomonPalette)
        SpritePose.SAD -> PixelGrid24(tyranomonBase).squashDown(11).apply {
            patch(7, 5, listOf(
                "RKKR",
                "RGGR",
                "RUUR"
            ))
        }.toSprite(tyranomonPalette)
        SpritePose.SICK -> PixelGrid24(tyranomonBase).squashDown(11).apply {
            patch(7, 5, listOf(
                "KRK",
                "RKR",
                "KRK"
            ))
        }.toSprite(tyranomonPalette)
    }

    // ───────────────────────────── MERAMON (24x24) ──────────────────────

    private val meramonBase = listOf(
        ".........Y....Y.........",
        ".......Y.AY..YA.Y.......",
        "......YAAYYWWYYAAY......",
        ".....YAOYYYYYYYYOAY.....",
        ".....KROOYYYYYYOORK.....",
        "....KROOWWAAAWWOORK.....",
        "....KROOAAAAAAAAORK.....",
        ".....KROOAAYYAAORK......",
        "..Y..KKROOAAAAOORK..Y...",
        ".YAYKOOORAAYYAAROOOYAY..",
        "YAAKOAOORAYWWYAROOAOAAY.",
        "KOOKROOORAAYYAAROOORKOOK",
        "KRRKROOOORAAAAROOOORKRRK",
        ".KK.KROOOORRRROOOORK.KK.",
        ".....KROOOAAAAOOORK.....",
        ".....KROOOKKKKOOORK.....",
        ".....KROOK....KOORK.....",
        "....KROOK......KOORK....",
        "....KRRRK......KRRRK....",
        "...KRRRRK......KRRRRK...",
        "...KRRRRK......KRRRRK...",
        "...KKKKK........KKKKK...",
        "........................",
        "........................"
    )

    private val meramonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        ".........A..A...........",
        ".......AAOOOOAA.........",
        "......KROOOOOORK........",
        ".....KROODDDDDORK.......",
        "....KROOKKKDDKKKORK.....",
        "....KROODDDDDDDDORK.....",
        "....KRRDDDDDDDDDRRK.....",
        ".....KRRDDDDDDDRRK......",
        "......KRRRRRRRRRK.......",
        ".......KKKKKKKKK........",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun meramon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(meramonBase).shift(0, 1).toSprite(meramonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(meramonBase).shift(0, 0).apply {
            // Animated dancing flames at crown
            patch(7, 0, listOf(
                "Y..Y..Y..Y",
                ".AAYYYYAA."
            ))
        }.toSprite(meramonPalette)
        SpritePose.HAPPY -> PixelGrid24(meramonBase).shift(0, -1).apply {
            patch(7, 4, listOf(
                ".YY....YY.",
                "Y..Y..Y..Y"
            ))
            patch(0, 6, listOf(
                "YAY",
                "KAK",
                "KOK"
            ))
            patch(21, 6, listOf(
                "YAY",
                "KAK",
                "KOK"
            ))
        }.toSprite(meramonPalette)
        SpritePose.EAT -> PixelGrid24(meramonBase).shift(0, 1).apply {
            patch(9, 7, listOf(
                "KWWWWK",
                "KYYYYK"
            ))
        }.toSprite(meramonPalette)
        SpritePose.ATTACK -> PixelGrid24(meramonBase).shift(-1, 0).apply {
            patch(0, 8, listOf(
                "YYWWYY",
                "YWWWWY",
                "YYWWYY"
            ))
            patch(8, 5, listOf(
                "WWAAWW",
                "KYYYYK"
            ))
        }.toSprite(meramonPalette)
        SpritePose.SLEEP -> PixelGrid24(meramonSleepRows).shift(0, 2).toSprite(meramonPalette)
        SpritePose.SAD -> PixelGrid24(meramonBase).squashDown(11).apply {
            // Dimmed top flame & blue tear drops
            patch(6, 2, listOf(
                "..DDDDDDDD..",
                ".DDOOOOOODD."
            ))
            patch(7, 7, listOf(
                "KWWAAWWK",
                "KUUAAUUK"
            ))
        }.toSprite(meramonPalette)
        SpritePose.SICK -> PixelGrid24(meramonBase).squashDown(11).apply {
            patch(7, 6, listOf(
                "KWKAAKWK",
                "DKDAAKDK",
                "KWKAAKWK"
            ))
        }.toSprite(meramonPalette)
    }
}
