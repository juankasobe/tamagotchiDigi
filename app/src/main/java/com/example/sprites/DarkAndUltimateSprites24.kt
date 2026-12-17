package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 24x24 high-detail retro color sprites for MetalGreymon, Devimon, Numemon,
 * Mamemon, and Monzaemon with all 8 distinct poses (IDLE_1, IDLE_2, HAPPY, EAT, ATTACK, SLEEP, SAD, SICK).
 */
object DarkAndUltimateSprites24 {

    private val metalGreymonPalette = mapOf(
        'K' to Color(0xFF14131B), // crisp outline
        'S' to Color(0xFFDCE4EA), // gleaming chrome helmet & Trident Arm
        'M' to Color(0xFF8396A4), // metallic steel shading
        'W' to Color(0xFFFFFFFF), // chrome specular highlight & claws
        'O' to Color(0xFFF48C22), // vibrant orange body
        'H' to Color(0xFFFFC14A), // sunlit orange highlight
        'D' to Color(0xFFC25510), // deep orange shadow
        'T' to Color(0xFF1A5EAC), // royal blue tiger stripes
        'V' to Color(0xFF9C4DCC), // tattered purple cyber wings
        'P' to Color(0xFF5D257D), // dark wing shadow
        'R' to Color(0xFFE53935), // crimson wild mane & jaw
        'C' to Color(0xFF26E8FF), // Giga Destroyer cyan eye & core
        'Y' to Color(0xFFFFEE58), // energy spark
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val devimonPalette = mapOf(
        'K' to Color(0xFF0D0F18),
        'N' to Color(0xFF28335C), // dark navy body
        'B' to Color(0xFF42548E), // blue highlight
        'P' to Color(0xFF1B1F38), // bat wing membrane
        'R' to Color(0xFFE53935), // glowing crimson eyes & chest mark
        'W' to Color(0xFFEFF4FA), // pale claws & mask glint
        'M' to Color(0xFF9C1628), // mouth interior
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val numemonPalette = mapOf(
        'K' to Color(0xFF162413),
        'L' to Color(0xFFA9EA7C), // bright lime highlight
        'G' to Color(0xFF66BA47), // classic slug green
        'D' to Color(0xFF3E8228), // dark slug shadow
        'W' to Color(0xFFFFFFFF), // big bulging eyes
        'P' to Color(0xFFFF6E91), // derpy pink tongue
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val mamemonPalette = mapOf(
        'K' to Color(0xFF181A24),
        'W' to Color(0xFFF7F9FC), // pearly sphere highlight
        'S' to Color(0xFFD5DCE6), // sphere body
        'G' to Color(0xFF9EABC0), // sphere shadow
        'R' to Color(0xFFE53935), // red boxing gloves
        'D' to Color(0xFFA31D1A), // glove shadow
        'B' to Color(0xFF37474F), // boots
        'Y' to Color(0xFFFFEE58), // Smile Bomber glow
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    private val monzaemonPalette = mapOf(
        'K' to Color(0xFF21170E),
        'L' to Color(0xFFFFE57F), // warm yellow highlight
        'Y' to Color(0xFFFFC107), // teddy yellow
        'D' to Color(0xFFD18E00), // fur shadow
        'R' to Color(0xFFE53935), // glowing red eyes
        'P' to Color(0xFFFF80AB), // pink paw pads & heart
        'W' to Color(0xFFFFF8E1), // muzzle & belly patch
        'U' to Color(0xFF4FC3F7)  // sad teardrop
    )

    // ────────────────────────── METALGREYMON (24x24) ────────────────────
    // Chrome helmet + 3 metal horns, red mane, purple tattered cyber wings,
    // massive chrome Trident Arm claw, blue-striped orange body & cyan Giga core.

    private val metalGreymonBase = listOf(
        "...........K..K...KK..K.",
        "..........KWKKSK.KVVKVPK",
        ".....KKKK.KSSKSSKVVVVPPK",
        "..K.KSSSSKKSSRRRKVVVVPPK",
        ".KWKSSSSSSKSSRRKKVVVPPPK",
        ".KWSKSSCSMSSKRRKVVVPPPK.",
        "..KKKSSMMMSSKKKVVPPPK...",
        "...KSSMMMMSSSOOOTOKK....",
        "...KHOWKOWOOOOOOTOOOK...",
        "....KKKKKKCSSSSOTOOOKK..",
        "..KK.KHOOKCMCCSSOTOOOKK.",
        ".KWWK..KKSSMMMMSOTOOODKK",
        "KWWWSKKSSMMTOOOOOTOOODDK",
        ".KWWSSSSMKKTOOOOOOOTDDDK",
        "..KKKKKK..KDOOOOOOODDDKK",
        "..........KTOOOOKKTOOK..",
        ".........KHOOOOK..KOOOK.",
        "........KWHOOOOK..KWHOOK",
        "........KWWOOOOK..KWWOK.",
        "........KKKKKKK...KKKKK.",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val metalGreymonAttackRows = listOf(
        "..........K..K....KK..K.",
        ".........KWKKSK..KVVKVPK",
        "....KKKK.KSSKSSKKVVVVPPK",
        ".K.KSSSSKKSSRRRKVVVVVPPK",
        "KWKSSSSSSKSSRRKKVVVVPPPK",
        "KWSKSSCSMSSKRRKVVVVPPPK.",
        ".KKKSSMMMSSKKKVVVPPPK...",
        "..KSSMMMMSSSOOOOTOKK....",
        ".KCWRRROOOOOOOOOTOOOK...",
        "..KCWKKCCCCSSSOOTOOOKK..",
        "KWWK...KKCCYYCCSOTOOODKK",
        "KWWWSKKSSMMTOOOOOTOOODDK",
        "KWWWSSSSMKKTOOOOOOOTDDDK",
        ".KKKKKKK..KDOOOOOOODDDKK",
        "..........KTOOOOKKTOOK..",
        ".........KHOOOOK..KOOOK.",
        "........KWHOOOOK..KWHOOK",
        "........KWWOOOOK..KWWOK.",
        "........KKKKKKK...KKKKK.",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    private val metalGreymonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "...........K..K.........",
        "..........KWKKSK........",
        ".....KKKK.KSSKSSKKK.....",
        "..K.KSSSSKKSSRRKVVPK....",
        ".KWKSSSSSSKSSRRKVVPPK...",
        ".KWSKSSKKKMSSKKVVVPPK...",
        "..KKKSSMMMSSSOOVVPPKK...",
        "...KHOOOOOOOOOOTVPPKK...",
        "....KKSSMMTOOOOOTDDDK...",
        "....KWSSMMTOOOOOODDDDK..",
        ".....KKKKDOOOOOODDDDKK..",
        "........KWWOOOOKKWWOOOK.",
        "........KKKKKKKKKKKKKK..",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun metalGreymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(metalGreymonBase).shift(0, 2).toSprite(metalGreymonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(metalGreymonBase).shift(0, 3).toSprite(metalGreymonPalette)
        SpritePose.HAPPY -> PixelGrid24(metalGreymonBase).shift(0, 0).apply {
            patch(6, 5, listOf("SKKS"))
            patch(4, 8, listOf(
                "HOWRRRO",
                ".KKKKKO"
            ))
            patch(1, 8, listOf("KWWK", "KWWK"))
        }.toSprite(metalGreymonPalette)
        SpritePose.EAT -> PixelGrid24(metalGreymonBase).shift(0, 2).apply {
            patch(4, 10, listOf(
                "HOWRRRO",
                "KORRRRO",
                ".KKKKKO"
            ))
        }.toSprite(metalGreymonPalette)
        SpritePose.ATTACK -> PixelGrid24(metalGreymonAttackRows).shift(0, 2).toSprite(metalGreymonPalette)
        SpritePose.SLEEP -> PixelGrid24(metalGreymonSleepRows).shift(0, 2).toSprite(metalGreymonPalette)
        SpritePose.SAD -> PixelGrid24(metalGreymonBase).squashDown(11).apply {
            patch(6, 6, listOf(
                "SKKS",
                "SCCS",
                "SUUS"
            ))
        }.toSprite(metalGreymonPalette)
        SpritePose.SICK -> PixelGrid24(metalGreymonBase).squashDown(11).apply {
            patch(6, 6, listOf(
                "KSK",
                "SKS",
                "KSK"
            ))
        }.toSprite(metalGreymonPalette)
    }

    // ───────────────────────────── DEVIMON (24x24) ──────────────────────

    private val devimonBase = listOf(
        "........................",
        "..K......KKKKKK......K..",
        ".KPK....KBBBBBBK....KPK.",
        "KPPPK..KBNNNNNNBK..KPPPK",
        "KPPPPKKBNNRNNRNNBKKPPPPK",
        "KPPPPPKBNNNNNNNNBKPPPPPK",
        "KPPPPPKKNNRRRRNNKKPPPPPK",
        ".KPPPPK.KBNRRNBK.KPPPPK.",
        "..KPPPK.KBNRRNBK.KPPPK..",
        "...KKK.KKNNRRNNKK.KKK...",
        "......KWKNNNNNNKWK......",
        ".....KWWKNNNNNNKWWK.....",
        "......KK.KNNNNK.KK......",
        ".........KNNNNK.........",
        "........KNNKKNNK........",
        "........KNNKKNNK........",
        ".......KNNK..KNNK.......",
        ".......KNNK..KNNK.......",
        "......KNNNK..KNNNK......",
        "......KWNNK..KNNWK......",
        "......KKKK....KKKK......",
        "........................",
        "........................",
        "........................"
    )

    private val devimonSleepRows = listOf(
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        "........................",
        ".........KKKKKK.........",
        "........KBBBBBBK........",
        ".......KBNNNNNNBK.......",
        "......KPKNNKKNNKPK......",
        ".....KPPKNNNNNNKPPK.....",
        ".....KPPPKRRRRKPPPK.....",
        ".....KPPPKNRRNKPPPK.....",
        ".....KPPPKNNNNKPPPK.....",
        "......KPPKNNNNKPPK......",
        ".......KKKNNNNKKK.......",
        "........KNNKKNNK........",
        ".......KWNNKKNNWK.......",
        ".......KKKKKKKKKK.......",
        "........................",
        "........................",
        "........................",
        "........................"
    )

    fun devimon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(devimonBase).shift(0, 1).toSprite(devimonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(devimonBase).shift(0, 0).toSprite(devimonPalette)
        SpritePose.HAPPY -> PixelGrid24(devimonBase).shift(0, -1).apply {
            patch(9, 3, listOf(
                "RR..RR",
                "N....N",
                ".WWWW."
            ))
        }.toSprite(devimonPalette)
        SpritePose.EAT -> PixelGrid24(devimonBase).shift(0, 1).apply {
            patch(9, 6, listOf(
                "WMMMMW",
                ".MMMM."
            ))
        }.toSprite(devimonPalette)
        SpritePose.ATTACK -> PixelGrid24(devimonBase).shift(-1, 0).apply {
            patch(2, 9, listOf(
                "WWWRR",
                "WWWRR"
            ))
            patch(9, 4, listOf("RRNNRR"))
        }.toSprite(devimonPalette)
        SpritePose.SLEEP -> PixelGrid24(devimonSleepRows).shift(0, 2).toSprite(devimonPalette)
        SpritePose.SAD -> PixelGrid24(devimonBase).squashDown(11).apply {
            patch(9, 5, listOf(
                "KNNNNK",
                "NRNNRN",
                ".U..U."
            ))
        }.toSprite(devimonPalette)
        SpritePose.SICK -> PixelGrid24(devimonBase).squashDown(11).apply {
            patch(9, 5, listOf(
                "RN..NR",
                ".R..R.",
                "RN..NR"
            ))
        }.toSprite(devimonPalette)
    }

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

    // ───────────────────────────── MAMEMON (24x24) ──────────────────────

    private val mamemonBase = listOf(
        "........................",
        "........................",
        "........KKKKKKKK........",
        "......KKWWWWWWWWKK......",
        ".....KWWWSSSSSSWWWK.....",
        "....KWWSSSSSSSSSSGGK....",
        "...KWSSSSSSSSSSSSSGGK...",
        "...KSSSKKSSSSKKSSSSGK...",
        "...KSSSKKSSSSKKSSSSGK...",
        "..KKSSSSSSSSSSSSSSSGKK..",
        ".KRRKSSSSSSSSSSSSSSKRRK.",
        "KRRRDRSSSKKKKSSSSDRRRRK.",
        "KRRRDRSSSSSSSSSSSDRRRRK.",
        ".KKKKSSSSSSSSSSSSSKKKK..",
        "...KSSSSSSSSSSSSSSGGK...",
        "....KSSSSSSSSSSSSGGK....",
        ".....KKGGGGGGGGGGKK.....",
        ".......KBBKKKKBBK.......",
        "......KBBBK..KBBBK......",
        ".....KBBBBK..KBBBBK.....",
        ".....KKKKK....KKKKK.....",
        "........................",
        "........................",
        "........................"
    )

    fun mamemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(mamemonBase).shift(0, 1).toSprite(mamemonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(mamemonBase).shift(0, 0).toSprite(mamemonPalette)
        SpritePose.HAPPY -> PixelGrid24(mamemonBase).shift(0, -2).apply {
            patch(6, 5, listOf(
                ".KK....KK.",
                "K..K..K..K"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.EAT -> PixelGrid24(mamemonBase).shift(0, 1).apply {
            patch(9, 11, listOf(
                "KRRRRK",
                ".KRRK."
            ))
        }.toSprite(mamemonPalette)
        SpritePose.ATTACK -> PixelGrid24(mamemonBase).shift(-1, 0).apply {
            patch(0, 8, listOf(
                "YYRRK",
                "YRRDK",
                "YYRRK"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.SLEEP -> PixelGrid24(mamemonBase).squashDown(13).apply {
            patch(6, 9, listOf(
                "SSSSSS.SSSSS",
                "KKKKSS.KKKKK",
                "SSSSSS.SSSSS"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.SAD -> PixelGrid24(mamemonBase).squashDown(13).apply {
            patch(6, 9, listOf(
                "SSKKSSSSKKSS",
                "SSUUSSSSUUSS"
            ))
        }.toSprite(mamemonPalette)
        SpritePose.SICK -> PixelGrid24(mamemonBase).squashDown(13).apply {
            patch(6, 8, listOf(
                "KSK....KSK",
                "SKS....SKS",
                "KSK....KSK"
            ))
        }.toSprite(mamemonPalette)
    }

    // ──────────────────────────── MONZAEMON (24x24) ─────────────────────

    private val monzaemonBase = listOf(
        "........................",
        "....KKKK........KKKK....",
        "...KLLYYK......KYYLLK...",
        "...KYYLLKKKKKKKKLLYYK...",
        "....KLLYYYYYYYYYYLLK....",
        "...KLYYYYYYYYYYYYYYLK...",
        "...KYYYRYYYYYYYYRYYYK...",
        "...KYYYRYYWWWWYYRYYYK...",
        "...KYYYYYYWKKWYYYYYYK...",
        "....KYYYYYYWWYYYYYYK....",
        "..KKKYYYYYYYYYYYYYYKKK..",
        ".KYYYKYYYYWWWWYYYYKYYYK.",
        ".KPPYKYYYWWWWWWYYYKPPYK.",
        "..KKK.KYYWWWWWWYYK.KKK..",
        "......KYYYWWWWYYYK......",
        "......KYYYYYYYYYYK......",
        ".....KYYYDKKKKDYYYK.....",
        ".....KYYYK....KYYYK.....",
        "....KYYYK......KYYYK....",
        "....KPPYK......KYPPK....",
        "....KKKK........KKKK....",
        "........................",
        "........................",
        "........................"
    )

    fun monzaemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_1 -> PixelGrid24(monzaemonBase).shift(0, 1).toSprite(monzaemonPalette)
        SpritePose.IDLE_2 -> PixelGrid24(monzaemonBase).shift(0, 2).toSprite(monzaemonPalette)
        SpritePose.HAPPY -> PixelGrid24(monzaemonBase).shift(0, -1).apply {
            patch(6, 5, listOf(
                ".RR......RR.",
                "R..R....R..R"
            ))
            patch(1, 7, listOf("KPPK", "KYYK"))
            patch(19, 7, listOf("KPPK", "KYYK"))
        }.toSprite(monzaemonPalette)
        SpritePose.EAT -> PixelGrid24(monzaemonBase).shift(0, 1).apply {
            patch(9, 9, listOf(
                "KPPPPK",
                ".KPPK."
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.ATTACK -> PixelGrid24(monzaemonBase).shift(-1, 0).apply {
            patch(0, 9, listOf(
                "PP.PP",
                "PPPPP",
                ".PPP."
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.SLEEP -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            patch(6, 7, listOf(
                "YYYYYYYYYYYY",
                "KKKYYYYYYKKK",
                "YYYYYYYYYYYY"
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.SAD -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            patch(6, 7, listOf(
                "YRYYYYYYYYRY",
                "YUYYYYYYYYUY"
            ))
        }.toSprite(monzaemonPalette)
        SpritePose.SICK -> PixelGrid24(monzaemonBase).squashDown(12).apply {
            patch(6, 6, listOf(
                "KRK......KRK",
                "YKY......YKY",
                "KRK......KRK"
            ))
        }.toSprite(monzaemonPalette)
    }
}
