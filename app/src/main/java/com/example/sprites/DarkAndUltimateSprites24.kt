package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for MetalGreymon, Devimon, Numemon,
 * Mamemon, and Monzaemon with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 * ATTACK poses show posture/expression only; the game renders the fireball effect itself.
 */
object DarkAndUltimateSprites24 {

    private val devimonPalette = mapOf(
        'K' to Color(0xFF0D0F18),
        'N' to Color(0xFF28335C),
        'B' to Color(0xFF42548E),
        'P' to Color(0xFF1B1F38),
        'R' to Color(0xFFE53935),
        'W' to Color(0xFFEFF4FA),
        'M' to Color(0xFF9C1628),
        'U' to Color(0xFF4FC3F7)
    )

    private val devimonBase = listOf(
        "......KK........KK......",
        ".....KPK........KPK.....",
        ".....KPKKNNNNNNKKPK.....",
        ".......KNNNNNNNNK.......",
        "..KPPPKNBNNNNNNNNKPPPK..",
        ".KPPPPKNRRNNNNRRNKPPPPK.",
        ".KPPPPKNRRNNNNRRNKPPPPK.",
        ".KPPPPKNNNWWWWNNNKPPPPK.",
        ".KPPPPKNNWWNNWWNNKPPPPK.",
        ".KPPPPKNBNNRRNNBNKPPPPK.",
        ".KPPPPKNBNNRRNNBNKPPPPK.",
        ".KPPPPKNNNNRRNNNNKPPPPK.",
        ".KPPPP..KNNRRNNK..PPPPK.",
        ".KPPPP.KNBNNNNBNK.PPPPK.",
        ".KPPP..KNBNNNNBNK..PPPK.",
        ".KPP..KNNNK..KNNNK..PPK.",
        ".KPP..KBNBK..KBNBK..PPK.",
        ".KP...KNNNK..KNNNK...PK.",
        ".KP...KNNNK..KNNNK...PK.",
        ".KP...KNNNK..KNNNK...PK.",
        "......KNNNK..KNNNK......",
        "......KWWWK..KWWWK......",
        "......KWKWK..KWKWK......",
        "........................"
    )

    fun devimon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(devimonBase).toSprite(devimonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(devimonBase).shift(0, 1).toSprite(devimonPalette)
        SpritePose.HAPPY -> PixelGrid24(devimonBase).shift(0, -1).apply {
            fillRect(7, 4, 4, 2, 'N')
            fillRect(13, 4, 4, 2, 'N')
            patch(7, 4, listOf(
                ".WW.",
                "W__W"
            ))
            patch(13, 4, listOf(
                ".WW.",
                "W__W"
            ))
        }.toSprite(devimonPalette)
        SpritePose.EAT -> PixelGrid24(devimonBase).apply {
            patch(9, 7, listOf(
                "WWRRWW",
                "WMMMMW"
            ))
        }.toSprite(devimonPalette)
        SpritePose.ATTACK -> PixelGrid24(devimonBase).shift(-1, 0).apply {
            fillRect(7, 5, 3, 2, 'N')
            fillRect(12, 5, 3, 2, 'N')
            patch(7, 5, listOf(
                "RRR",
                "_RR"
            ))
            patch(12, 5, listOf(
                "RRR",
                "RR_"
            ))
            patch(8, 7, listOf(
                "WRRRRW",
                "WMRRMW"
            ))
        }.toSprite(devimonPalette)
        SpritePose.SLEEP -> PixelGrid24(devimonBase).squashDown(12).apply {
            fillRect(7, 7, 4, 2, 'N')
            fillRect(13, 7, 4, 2, 'N')
            patch(7, 8, listOf("WWWW"))
            patch(13, 8, listOf("WWWW"))
        }.toSprite(devimonPalette)
        SpritePose.SAD -> PixelGrid24(devimonBase).squashDown(12).apply {
            fillRect(8, 7, 2, 2, 'N')
            fillRect(14, 7, 2, 2, 'N')
            patch(8, 8, listOf("RR"))
            patch(14, 8, listOf("RR"))
            set(8, 9, 'U')
            set(8, 10, 'U')
            set(7, 10, 'U')
            set(15, 9, 'U')
        }.toSprite(devimonPalette)
        SpritePose.SICK -> PixelGrid24(devimonBase).squashDown(12).apply {
            fillRect(7, 7, 3, 3, 'N')
            fillRect(14, 7, 3, 3, 'N')
            patch(7, 7, listOf(
                "W_W",
                "_W_",
                "W_W"
            ))
            patch(14, 7, listOf(
                "W_W",
                "_W_",
                "W_W"
            ))
        }.toSprite(devimonPalette)
    }

    private val numemonPalette = mapOf(
        'K' to Color(0xFF162413),
        'L' to Color(0xFFA9EA7C), // bright lime highlight
        'G' to Color(0xFF66BA47), // classic slug green
        'D' to Color(0xFF3E8228), // dark slug shadow
        'W' to Color(0xFFFFFFFF), // big bulging eyes
        'P' to Color(0xFFFF6E91), // derpy pink tongue
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    // ───────────────────────────── NUMEMON (24x24) ──────────────────────

    private val numemonBase = listOf(
        "........................",
        "........................",
        "........................",
        "......KKKK....KKKK......",
        ".....KWWWWK..KWWWWK.....",
        ".....KWWKWK..KWWKWK.....",
        ".....KWWWWK..KWWWWK.....",
        "......KKLK....KLKK......",
        ".......KLK....KLK.......",
        "......KLLKKKKKKLLK......",
        ".....KLLGGGGGGGGLLK.....",
        "....KLLGGGGGGGGGGGDK....",
        "...KLLGGGGGGGGGGGGDDK...",
        "...KGGGGGKPPPPKGGGGDK...",
        "..KGGGGGGPPPPPPGGGGDDK..",
        "..KGGGGGGGGGGGGGGGGDDK..",
        ".KGGGGGGGGGGGGGGGGGGDDK.",
        ".KGGGDDDDDDDDDDDDDDDDDK.",
        "..KKKKKKKKKKKKKKKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val numemonSleepRows = listOf(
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
        "......KKKK....KKKK......",
        ".....KWWWWK..KWWWWK.....",
        ".....KKKKKK..KKKKKK.....",
        ".....KLLGGGGGGGGLLK.....",
        "....KLLGGGGGGGGGGGDK....",
        "...KGGGGGGGGGGGGGGDDK...",
        "..KGGGGGGGGGGGGGGGGDDK..",
        ".KGGGGGGGGGGGGGGGGGGDDK.",
        ".KGGGDDDDDDDDDDDDDDDDDK.",
        "..KKKKKKKKKKKKKKKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun numemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(numemonBase).shift(0, 2).toSprite(numemonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(numemonBase).squashDown(13).shift(0, 1).toSprite(numemonPalette)
        SpritePose.HAPPY -> PixelGrid24(numemonBase).shift(0, -1).apply {
            patch(6, 3, listOf(
                ".KK....KK.",
                "K..K..K..K"
            ))
            patch(8, 12, listOf(
                "PPPPPPPP",
                ".PPPPPP."
            ))
        }.toSprite(numemonPalette)
        SpritePose.EAT -> PixelGrid24(numemonBase).shift(0, 2).apply {
            patch(8, 14, listOf(
                "KPPPPPPK",
                "KPPPPPPK",
                ".KPPPPK."
            ))
        }.toSprite(numemonPalette)
        SpritePose.ATTACK -> PixelGrid24(numemonBase).shift(-1, 1).apply {
            patch(8, 13, listOf(
                "KPPPPPPK",
                "PPPPPPPP"
            ))
        }.toSprite(numemonPalette)
        SpritePose.SLEEP -> PixelGrid24(numemonSleepRows).shift(0, 2).toSprite(numemonPalette)
        SpritePose.SAD -> PixelGrid24(numemonBase).squashDown(12).apply {
            patch(5, 6, listOf(
                "KWWWWK..KWWWWK",
                ".KUUWK..KUUWK."
            ))
        }.toSprite(numemonPalette)
        SpritePose.SICK -> PixelGrid24(numemonBase).squashDown(12).apply {
            patch(6, 5, listOf(
                "KWK....KWK",
                "WKW....WKW",
                "KWK....KWK"
            ))
        }.toSprite(numemonPalette)
    }

    private val metalgreymonPalette = mapOf(
        'K' to Color(0xFF081018),
        'S' to Color(0xFFC8C8C8),
        'G' to Color(0xFFA8A8A8),
        'M' to Color(0xFF787878),
        'D' to Color(0xFF585868),
        'W' to Color(0xFFFFFFFF),
        'H' to Color(0xFFA89868),
        'J' to Color(0xFFD8C898),
        'P' to Color(0xFF4A44A8),
        'V' to Color(0xFF2A2A70),
        'R' to Color(0xFFB83818),
        'F' to Color(0xFFE82820),
        'O' to Color(0xFFF89818),
        'A' to Color(0xFFFFB020),
        'B' to Color(0xFFD86808),
        'T' to Color(0xFF0A4090),
        'C' to Color(0xFF1878F0),
        'U' to Color(0xFF4FC3F7)
    )

    private val metalgreymonBase = listOf(
        "........................",
        "...................K....",
        ".........K........KHK...",
        "........KHKKKKKKKKKHK...",
        "........KHKMGGGMGMKHK...",
        "........KHMGGCKGGSHHK...",
        "..K.KK.KRMMMSTKMGGGMK...",
        ".KVKVVKKRRRMGGDGGGGGK...",
        ".KVWPVVVKRKMMGMGGMGMK...",
        "..KKKKWVKKFMKBHMGMMMK...",
        ".KKK.KVVKKBMBOOBJWHK....",
        ".BORK.KKKKDBOBOOOBK.....",
        ".KPOBKVVBRDBBBBKKKK.....",
        "..KBDKVBBBDMGMKDGMMK....",
        "..KBKKKBOBKMMGKMGGGSKK..",
        "...KKRTBODHKBKKBMMMKMGK.",
        "...KRRRTJDMGOBTKKKMMKK..",
        "....KRRBTHMBOBOK..KMK...",
        ".....KKOAORBRBOK...K....",
        ".....KOOOBKKBBBK.K......",
        ".....KOOOK.KBBOOKWK.....",
        "....KBJJASKKRBOSSK......",
        ".....KKKKK..KKKKK.......",
        "........................"
    )

    fun metalGreymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(metalgreymonBase).toSprite(metalgreymonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(metalgreymonBase).shift(0, 1).toSprite(metalgreymonPalette)
        SpritePose.HAPPY -> PixelGrid24(metalgreymonBase).shift(0, -1).apply {
            fillRect(12, 4, 4, 3, 'G')
            patch(12, 4, listOf(
                ".KK.",
                "K__K"
            ))
        }.toSprite(metalgreymonPalette)
        SpritePose.EAT -> PixelGrid24(metalgreymonBase).apply {
            patch(10, 11, listOf(
                "KKKKKKKK",
                "KWKWKWKK"
            ))
        }.toSprite(metalgreymonPalette)
        SpritePose.ATTACK -> PixelGrid24(metalgreymonBase).shift(-1, 0).apply {
            fillRect(11, 5, 4, 3, 'G')
            patch(12, 5, listOf("CC"))
            patch(11, 6, listOf("KKKK"))
            patch(8, 11, listOf(
                "KKKKKKKKK",
                "KWKWKWKK."
            ))
        }.toSprite(metalgreymonPalette)
        SpritePose.SLEEP -> PixelGrid24(metalgreymonBase).squashDown(12).apply {
            fillRect(12, 7, 4, 3, 'G')
            patch(12, 8, listOf("KKKK"))
        }.toSprite(metalgreymonPalette)
        SpritePose.SAD -> PixelGrid24(metalgreymonBase).squashDown(12).apply {
            fillRect(12, 7, 4, 3, 'G')
            patch(13, 7, listOf("CC"))
            set(12, 10, 'U')
            set(12, 11, 'U')
            set(11, 11, 'U')
        }.toSprite(metalgreymonPalette)
        SpritePose.SICK -> PixelGrid24(metalgreymonBase).squashDown(12).apply {
            fillRect(12, 7, 4, 3, 'G')
            patch(12, 7, listOf(
                "K_K",
                "_K_",
                "K_K"
            ))
        }.toSprite(metalgreymonPalette)
    }

    private val mamemonPalette = mapOf(
        'K' to Color(0xFF181A24),
        'W' to Color(0xFFF7F9FC),
        'S' to Color(0xFFD5DCE6),
        'G' to Color(0xFF9EABC0),
        'R' to Color(0xFFE53935),
        'D' to Color(0xFFA31D1A),
        'B' to Color(0xFF37474F),
        'M' to Color(0xFF7A1620),
        'P' to Color(0xFFFF7A9A),
        'U' to Color(0xFF4FC3F7)
    )

    private val mamemonBase = listOf(
        "........................",
        "........................",
        "........KKKKKKKK........",
        ".....KWWWSSSSSSSGGK.....",
        "....KWWWSSSSSSSSGGGK....",
        "...KWWWWSSSSSSSSSGGGK...",
        "..KWWWWSSSSSSSSSSGGGGK..",
        "..KWWWSSSSSSSSSSSGGGGK..",
        "..KWWWSSKKKSSKKKSGGGGK..",
        "..KWWSSSKWKSSKWKSGGGGK..",
        "..KKK.SSKKKSSKKKSG.KKK..",
        ".KRRRKSSSSSSSSSSSGKRRRK.",
        ".KWRRKSSKSSSSSSKSGKRRWK.",
        ".KRRDKSSSKMMMMKSSGKDDRK.",
        "..KKK.SSSSKPPKSSSG.KKK..",
        "...KWSSSSSSSSSSSGGGGK...",
        "....KWSSSSSSSSSSGGGK....",
        "......KSSSSSSSSGGK......",
        ".....KKKK......KKKK.....",
        "....KBBBBK....KBBBBK....",
        "....KBSBBK....KBSBBK....",
        "....KBSBBK....KBSBBK....",
        "....KKKKKK....KKKKKK....",
        "........................"
    )

    fun mamemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(mamemonBase).toSprite(mamemonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(mamemonBase).shift(0, 1).toSprite(mamemonPalette)
        SpritePose.HAPPY -> PixelGrid24(mamemonBase).shift(0, -1).apply {
            fillRect(7, 7, 5, 4, 'S')
            fillRect(13, 7, 5, 4, 'S')
            patch(7, 7, listOf(
                ".KK.",
                "K__K"
            ))
            patch(13, 7, listOf(
                ".KK.",
                "K__K"
            ))
            patch(7, 10, listOf(
                "K________K",
                "_KMWWWWMK_",
                "_KMPPPPMK_",
                "__KMPPMK__",
                "___KKKK___"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.EAT -> PixelGrid24(mamemonBase).apply {
            patch(7, 11, listOf(
                "K________K",
                "_KMMMMMMK_",
                "_KMPPPPMK_",
                "__KPPPPK__",
                "___KKKK___"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.ATTACK -> PixelGrid24(mamemonBase).shift(-1, 0).apply {
            fillRect(7, 8, 5, 4, 'S')
            fillRect(13, 8, 5, 4, 'S')
            patch(7, 8, listOf(
                "KKK",
                "KWR",
                "KKK"
            ))
            patch(13, 8, listOf(
                "KKK",
                "RWK",
                "KKK"
            ))
            patch(8, 12, listOf(
                "K______K",
                "KMMMMMMK",
                "KMKPPKMK",
                "_KKKKKK_"
            ))
            fillRect(1, 9, 4, 6, 'S')
            patch(1, 8, listOf(
                ".KKKK.",
                "KRRRRK",
                "KWRRRK",
                "KRRRDK",
                "KRRDDK",
                ".KKKK."
            ))
        }.toSprite(mamemonPalette)
        SpritePose.SLEEP -> PixelGrid24(mamemonBase).squashDown(12).apply {
            fillRect(7, 10, 5, 4, 'S')
            fillRect(13, 10, 5, 4, 'S')
            patch(7, 11, listOf("KKKK"))
            patch(13, 11, listOf("KKKK"))
        }.toSprite(mamemonPalette)
        SpritePose.SAD -> PixelGrid24(mamemonBase).squashDown(12).apply {
            fillRect(7, 10, 5, 4, 'S')
            fillRect(13, 10, 5, 4, 'S')
            patch(7, 10, listOf(
                "KKKK",
                "KKKK",
                "_KK_"
            ))
            patch(13, 10, listOf(
                "KKKK",
                "KKKK",
                "_KK_"
            ))
            set(8, 14, 'U')
            set(8, 15, 'U')
            set(9, 14, 'U')
            set(15, 14, 'U')
            set(15, 15, 'U')
            patch(8, 15, listOf(
                "K______K",
                "_KKKKKK_"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.SICK -> PixelGrid24(mamemonBase).squashDown(12).apply {
            fillRect(7, 10, 5, 4, 'S')
            fillRect(13, 10, 5, 4, 'S')
            patch(7, 10, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
            patch(13, 10, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
        }.toSprite(mamemonPalette)
    }

    private val monzaemonPalette = mapOf(
        'K' to Color(0xFF21170E),
        'L' to Color(0xFFFFE57F),
        'Y' to Color(0xFFFFC107),
        'D' to Color(0xFFD18E00),
        'W' to Color(0xFFFFF8E1),
        'P' to Color(0xFFFF80AB),
        'M' to Color(0xFF7A4A14),
        'U' to Color(0xFF4FC3F7)
    )

    private val monzaemonBase = listOf(
        "........................",
        "..KKKK............KKKK..",
        ".KLLYYK..........KYYLLK.",
        ".KLYDYKKKKKKKKKKKKYYDLK.",
        ".KLYDYKLYYYYYYYYDKYYDLK.",
        ".KYYDYKYYYYYYYYYYKYYDDK.",
        "..KYYK.YYYYYYYYYY.KYYK..",
        "..KLLYYYYYYYYYYYYYYDDK..",
        "..KLLYYYYYYYYYYYYYYDDK..",
        "..KLYYYYYWWWWWWYYYYDDK..",
        "..KLYKKYWWWWWWWWYKKDDK..",
        "..KYYKKYWWWKKWWWYKKDDK..",
        "..KYYYYYWWWKKWWWYYYDDK..",
        "...KYYYYYWWKKWWYYYDDK...",
        "..KKK.YYWWKWWKWWDD.KKK..",
        ".KLLYKYYWWWWWWWWDDKYYLK.",
        ".KLYYKYYWWWWWWWWDDKYYYK.",
        ".KYYYKYYWWWWWWWWDDKYYYK.",
        ".KPPPKYYWWWWWWWWDDKPPPK.",
        "..KK.KKKK.WWWW.KKKK.KK..",
        "....KYYYYKYYWWKYYDYK....",
        "....KYPPYK....KYPPYK....",
        "....KKKKKK....KKKKKK....",
        "........................"
    )

    fun monzaemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(monzaemonBase).toSprite(monzaemonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(monzaemonBase).shift(0, 1).toSprite(monzaemonPalette)
        SpritePose.HAPPY -> PixelGrid24(monzaemonBase).shift(0, -1).apply {
            fillRect(4, 8, 4, 4, 'Y')
            fillRect(16, 8, 3, 4, 'Y')
            patch(4, 9, listOf(
                ".K.",
                "K_K"
            ))
            patch(16, 9, listOf(
                ".K.",
                "K_K"
            ))
            fillRect(3, 11, 2, 1, 'P')
            fillRect(19, 11, 2, 1, 'P')
        }.toSprite(monzaemonPalette)
        SpritePose.EAT -> PixelGrid24(monzaemonBase).apply {
            patch(8, 12, listOf(
                "WKKKKKKW",
                "WKMMMMKW",
                "_WKPPKW_"
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.ATTACK -> PixelGrid24(monzaemonBase).shift(-1, 0).apply {
            fillRect(3, 9, 4, 3, 'Y')
            fillRect(16, 9, 4, 3, 'Y')
            patch(3, 9, listOf(
                "KK__",
                "_KK_"
            ))
            patch(16, 9, listOf(
                "__KK",
                "_KK_"
            ))
            patch(7, 11, listOf(
                "WKKKKKKW",
                "KWMMMMWK",
                "KWMWWMWK",
                "_WKKKKW_"
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.SLEEP -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            fillRect(4, 11, 4, 4, 'Y')
            fillRect(16, 11, 4, 4, 'Y')
            patch(4, 12, listOf("KKKK"))
            patch(16, 12, listOf("KKKK"))
        }.toSprite(monzaemonPalette)
        SpritePose.SAD -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            fillRect(4, 11, 4, 4, 'Y')
            fillRect(16, 11, 4, 4, 'Y')
            patch(4, 12, listOf(
                "KKKK",
                "_KK_"
            ))
            patch(16, 12, listOf(
                "KKKK",
                "_KK_"
            ))
            set(5, 15, 'U')
            set(5, 16, 'U')
            set(6, 15, 'U')
            set(17, 15, 'U')
            set(17, 16, 'U')
            patch(9, 16, listOf("KWKKWK"))
        }.toSprite(monzaemonPalette)
        SpritePose.SICK -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            fillRect(3, 11, 5, 5, 'Y')
            fillRect(16, 11, 5, 5, 'Y')
            patch(4, 11, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
            patch(16, 11, listOf(
                "K__K",
                "_KK_",
                "_KK_",
                "K__K"
            ))
        }.toSprite(monzaemonPalette)
    }
}
