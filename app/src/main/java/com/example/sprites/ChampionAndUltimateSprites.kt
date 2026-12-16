package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 16x16 color pixel sprites for Champion and Ultimate evolutions of Agumon:
 * Greymon, Tyranomon, Meramon, Devimon, Numemon, MetalGreymon, Mamemon, and Monzaemon.
 */
object ChampionAndUltimateSprites {

    private val greymonPalette = mapOf(
        'K' to Color(0xFF1A1412),
        'B' to Color(0xFF8B542F), // brown bone helmet
        'N' to Color(0xFF5D351B), // helmet dark shade
        'W' to Color(0xFFFAF6EC), // ivory horns & claws
        'O' to Color(0xFFF48C22), // orange scales
        'H' to Color(0xFFFFC14A), // orange highlight
        'D' to Color(0xFFC45812), // orange shadow
        'T' to Color(0xFF1D62AD), // iconic blue tiger stripes
        'G' to Color(0xFF42E370), // green eye
        'R' to Color(0xFFD93829)  // jaw mouth
    )

    private val tyranomonPalette = mapOf(
        'K' to Color(0xFF1A1314),
        'R' to Color(0xFFD93829), // scarlet scales
        'L' to Color(0xFFFF6652), // bright red highlight
        'D' to Color(0xFF991F18), // dark red shadow
        'C' to Color(0xFFF5E3B3), // cream belly
        'G' to Color(0xFF4CE062), // green eye
        'S' to Color(0xFF2E7D32), // dorsal green spikes
        'W' to Color(0xFFFAFAFA)  // teeth & claws
    )

    private val meramonPalette = mapOf(
        'K' to Color(0xFF26120B),
        'Y' to Color(0xFFFFF176), // white-yellow core flame
        'A' to Color(0xFFFFB300), // amber flame
        'O' to Color(0xFFFF6D00), // fiery orange body
        'R' to Color(0xFFD82E18), // deep red flame shadow
        'W' to Color(0xFFFFFFFF)  // glowing eyes
    )

    private val devimonPalette = mapOf(
        'K' to Color(0xFF0E1018),
        'N' to Color(0xFF273157), // dark indigo body
        'B' to Color(0xFF3E4E82), // blue highlight
        'P' to Color(0xFF1C2038), // deep wing membrane
        'R' to Color(0xFFE53935), // crimson eyes & chest mark
        'W' to Color(0xFFEAEFF5)  // pale claws / mask glint
    )

    private val numemonPalette = mapOf(
        'K' to Color(0xFF172614),
        'L' to Color(0xFFA7E87A), // bright slug green
        'G' to Color(0xFF66BA47), // slug body
        'D' to Color(0xFF3F8429), // slug shadow
        'W' to Color(0xFFFFFFFF), // big eyes
        'P' to Color(0xFFFF6E91)  // pink tongue
    )

    private val metalGreymonPalette = mapOf(
        'K' to Color(0xFF16151C),
        'S' to Color(0xFFCFD8DC), // steel helmet & claw
        'M' to Color(0xFF8C9EA8), // dark metal shade
        'O' to Color(0xFFF48C22), // orange body
        'T' to Color(0xFF1C62AD), // blue stripes
        'V' to Color(0xFF8E44AD), // purple cyber wings
        'P' to Color(0xFF5B2C6F), // wing shadow
        'C' to Color(0xFF26E6FF), // cyan energy / eye
        'R' to Color(0xFFE53935), // red mane
        'W' to Color(0xFFFFFFFF)
    )

    private val mamemonPalette = mapOf(
        'K' to Color(0xFF1A1C24),
        'W' to Color(0xFFF5F7FA), // bright pearly top
        'S' to Color(0xFFD5DCE6), // sphere body
        'G' to Color(0xFFA2AEBF), // sphere shadow
        'R' to Color(0xFFE53935), // red boxing gloves
        'D' to Color(0xFFA31D1A), // glove shadow
        'B' to Color(0xFF37474F)  // boots
    )

    private val monzaemonPalette = mapOf(
        'K' to Color(0xFF21180E),
        'L' to Color(0xFFFFE57F), // soft yellow highlight
        'Y' to Color(0xFFFFC107), // teddy yellow
        'D' to Color(0xFFD49200), // fur shadow
        'R' to Color(0xFFE53935), // glowing red eyes
        'P' to Color(0xFFFF80AB), // paw / heart accent
        'W' to Color(0xFFFFF8E1)  // muzzle & belly patch
    )

    // ───────────────────────────── GREYMON ──────────────────────────────

    private val greymonIdle1 = PixelSprite(
        rows = listOf(
            "....W...KK.W....",
            "...KWWKKBBKWK...",
            "..KBBBBBBBBBK...",
            ".WKBGBNBBBBKK...",
            "KWWBBBBBNBOOK...",
            ".KKOORROOOTOK...",
            "...KKKOOOTOOOK..",
            ".....KHOOOOOOKK.",
            "...KKTOOOOOOTOKK",
            "..KWKHOOOOOOTODK",
            "...KDOOTOOOOTDDK",
            "....KDOOOOOOODDK",
            "....KTOOKKTOOK..",
            "...KHOOOKHOOOK..",
            "..KWOOOOKWOOOOK.",
            "..KKKKKK.KKKKKK."
        ),
        palette = greymonPalette
    )

    private val greymonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            "....W...KK.W....",
            "...KWWKKBBKWK...",
            "..KBBBBBBBBBK...",
            ".WKBGBNBBBBKK...",
            "KWWBBBBBNBOOK...",
            ".KKORRRROOOTOK..",
            "...KKKOOOTOOOK..",
            "...KKHOOOOOOOKK.",
            "..KWKTOOOOOOTOKK",
            "...KDOOTOOOOTDDK",
            "....KDOOOOOOODDK",
            "...KTOOK..KTOOK.",
            "..KWOOOK..WOOOK.",
            "..KKKKKK..KKKKK.",
            "................"
        ),
        palette = greymonPalette
    )

    private val greymonAttack = PixelSprite(
        rows = listOf(
            "...W...KK.W.....",
            "..KWWKKBBKWK....",
            ".KBBBBBBBBBK....",
            "WKBGBNBBBBKK....",
            "KWWBBBBNBOOK....",
            "KKRRRRRROTOK....",
            ".KKRRRRROTOOK...",
            "..KWKHOOOOOOKK..",
            "...KTOOOOOOOTOKK",
            "....KDOOTOOOTDDK",
            ".....KDOOOOODDDK",
            "....KTOOK.KTOOK.",
            "...KWOOOK.KWOOOK",
            "...KKKKK..KKKKK.",
            "................",
            "................"
        ),
        palette = greymonPalette
    )

    fun greymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2 -> greymonIdle2
        SpritePose.ATTACK, SpritePose.HAPPY, SpritePose.EAT -> greymonAttack
        else -> greymonIdle1
    }

    // ──────────────────────────── TYRANOMON ─────────────────────────────

    private val tyranomonIdle1 = PixelSprite(
        rows = listOf(
            "....KKKKKK......",
            "..KKLLRRRRKS....",
            ".KLLLRRRRRKSS...",
            "KLLWGRRRRRRKS...",
            "KLRRRWRRRRRKS...",
            "KRRWRRWRRRRKK...",
            ".KKKKKKKRRRKS...",
            ".....KKCCRRRKS..",
            "...KKKCCCRRRKKK.",
            "..KWKCCCCRRRRRDK",
            "...KDCCCCRRRRDDK",
            "....KCCCRRRRDDKK",
            "....KRRRKKRRRK..",
            "...KWRRRKWRRRK..",
            "...KKKKK.KKKKK..",
            "................"
        ),
        palette = tyranomonPalette
    )

    private val tyranomonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            "....KKKKKK......",
            "..KKLLRRRRKS....",
            ".KLLLRRRRRKSS...",
            "KLLWGRRRRRRKS...",
            "KRRRRRRRRRRKS...",
            "KRRWRWWRRRRKK...",
            ".KKKKKKCCRRKS...",
            "...KKKCCCRRRKKK.",
            "..KWKCCCCRRRRRDK",
            "...KDCCCCRRRRDDK",
            "....KCCCRRRRDDKK",
            "...KRRRK..KRRRK.",
            "..KWRRRK..WRRRK.",
            "..KKKKK...KKKKK.",
            "................"
        ),
        palette = tyranomonPalette
    )

    fun tyranomon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> tyranomonIdle2
        else -> tyranomonIdle1
    }

    // ───────────────────────────── MERAMON ──────────────────────────────

    private val meramonIdle1 = PixelSprite(
        rows = listOf(
            "......Y..Y......",
            "....Y.AYYA.Y....",
            "...YAAYYYYAAY...",
            "...KAOYYYYOAK...",
            "..KROOWAAWOORK..",
            "..KROOAAAAOORK..",
            "...KROOOOOORK...",
            ".YKKROAYYAORKKY.",
            "YAAKOOAYYAOOKAAY",
            "KOOKROOOOOORKOOK",
            ".KK.KROOOORK.KK.",
            "....KROKKORK....",
            "...KROK..KORK...",
            "...KRRK..KRRK...",
            "..KRRRK..KRRRK..",
            "..KKKK....KKKK.."
        ),
        palette = meramonPalette
    )

    private val meramonIdle2 = PixelSprite(
        rows = listOf(
            ".....Y....Y.....",
            "....YAY..YAY....",
            "...AAYYYYYYAA...",
            "..KAOYYYYYYOAK..",
            "..KROOWAAWOORK..",
            "..KROOAAAAOORK..",
            ".Y.KROOOOOORK.Y.",
            "YAAKOOAYYAOOKAAY",
            "KOOKROOOOOORKOOK",
            ".KK.KROOOORK.KK.",
            "....KROOOORK....",
            "....KROKKORK....",
            "...KRRK..KRRK...",
            "..KRRRK..KRRRK..",
            "..KKKK....KKKK..",
            "................"
        ),
        palette = meramonPalette
    )

    fun meramon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> meramonIdle2
        else -> meramonIdle1
    }

    // ───────────────────────────── DEVIMON ──────────────────────────────

    private val devimonIdle1 = PixelSprite(
        rows = listOf(
            "..K...KKKK...K..",
            ".KPK.KBBBBK.KPK.",
            "KPPPKBNNNNBKPPPK",
            "KPPPKNRNNRNKPPPK",
            "KPPPKNNNNNNKPPPK",
            ".KPPPKRRRRKPPPK.",
            ".KPPKBNRRNBKPPK.",
            "..KKKNNRRNNKKK..",
            "...KWKNNNNKWK...",
            "....KNNNNNNK....",
            "....KNNKKNNK....",
            "....KNNKKNNK....",
            "...KNNK..KNNK...",
            "...KNNK..KNNK...",
            "..KWNNK..KNNWK..",
            "..KKKK....KKKK.."
        ),
        palette = devimonPalette
    )

    private val devimonIdle2 = PixelSprite(
        rows = listOf(
            "......KKKK......",
            "K....KBBBBK....K",
            "KPK.KBNNNNBK.KPK",
            "KPPPKNRNNRNKPPPK",
            "KPPPKNNNNNNKPPPK",
            "KPPPKKRRRRKKPPPK",
            ".KPPKBNRRNBKPPK.",
            "..KKKNNRRNNKKK..",
            "..KWKNNNNNKWK...",
            "....KNNNNNNK....",
            "....KNNKKNNK....",
            "...KNNK..KNNK...",
            "...KNNK..KNNK...",
            "..KWNNK..KNNWK..",
            "..KKKK....KKKK..",
            "................"
        ),
        palette = devimonPalette
    )

    fun devimon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> devimonIdle2
        else -> devimonIdle1
    }

    // ───────────────────────────── NUMEMON ──────────────────────────────

    private val numemonIdle1 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "...KKK....KKK...",
            "..KWWWK..KWWWK..",
            "..KWKWK..KWKWK..",
            "..KWWWK..KWWWK..",
            "...KLK....KLK...",
            "...KLKKKKKKLK...",
            "..KLLGGGGGGLLK..",
            ".KLLGGGGGGGGGDK.",
            ".KGGGKPPPPKGGDK.",
            ".KGGGGPPPPGGGDK.",
            "KGGGGGGGGGGGGDDK",
            "KGGGDDDDDDDDDDDK",
            ".KKKKKKKKKKKKKK.",
            "................"
        ),
        palette = numemonPalette
    )

    private val numemonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "..KKK......KKK..",
            ".KWWWK....KWWWK.",
            ".KWKWK....KWKWK.",
            ".KWWWK....KWWWK.",
            "..KLKKKKKKKLK...",
            ".KLLGGGGGGGGLLK.",
            ".KGGGGGGGGGGGDK.",
            "KGGGGKPPPPKGGGDK",
            "KGGGGGGGGGGGGDDK",
            "KGGGDDDDDDDDDDDK",
            ".KKKKKKKKKKKKKK.",
            "................",
            "................"
        ),
        palette = numemonPalette
    )

    fun numemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> numemonIdle2
        else -> numemonIdle1
    }

    // ────────────────────────── METALGREYMON ────────────────────────────

    private val metalGreymonIdle1 = PixelSprite(
        rows = listOf(
            "...K..KK.K..KK..",
            "..KSSKSSKRRKVVK.",
            ".KSSSSSSKRRKVVPK",
            "WKSCSMSSKVVVVPPK",
            "KKSMSSSMKVVVPPK.",
            ".KKOORROOOTOKKK.",
            "...KKKOOOTOOOK..",
            "..KKSSOOOOOOOKK.",
            ".KWSMTOOOOOOTOKK",
            "..KSSOOOTOOOTODK",
            "...KDOOOOOOOODDK",
            "....KTOOKKTOOK..",
            "...KOOOOKOOOOK..",
            "..KWOOOOKWOOOOK.",
            "..KKKKKK.KKKKKK.",
            "................"
        ),
        palette = metalGreymonPalette
    )

    private val metalGreymonAttack = PixelSprite(
        rows = listOf(
            "..K..KK.K...KK..",
            ".KSSKSSKRRKKVVK.",
            "KSSSSSSKRRKVVPPK",
            "KSCSMSSKVVVVPPPK",
            "KSMSSSMKVVVPPPK.",
            "KKCCCRROOOTOKKK.",
            ".KKCCROOOTOOOK..",
            ".KWSMOOOOOOOOKK.",
            "KWWSMTOOOOOOTOKK",
            "..KSSOOOTOOOTODK",
            "...KDOOOOOOOODDK",
            "...KTOOK..KTOOK.",
            "..KWOOOK..WOOOK.",
            "..KKKKK...KKKKK.",
            "................",
            "................"
        ),
        palette = metalGreymonPalette
    )

    fun metalGreymon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> metalGreymonAttack
        else -> metalGreymonIdle1
    }

    // ───────────────────────────── MAMEMON ──────────────────────────────

    private val mamemonIdle1 = PixelSprite(
        rows = listOf(
            "................",
            ".....KKKKKK.....",
            "...KKWWWWWWKK...",
            "..KWWSSSSSSWWK..",
            ".KWSSSSSSSSSSGK.",
            ".KSSKKSSSSKKSSK.",
            ".KSSSSSSSSSSSGK.",
            "KKRRSSSSSSSSRRKK",
            "KRRDRSSSSSSDRRRK",
            "KRRDRSSKKSSDRRRK",
            ".KKKSSSSSSSSKKK.",
            "..KSSSSSSSSGGK..",
            "...KKGGGGGGKK...",
            "....KBBKKBBK....",
            "...KBBBK.KBBBK..",
            "...KKKK...KKKK.."
        ),
        palette = mamemonPalette
    )

    private val mamemonIdle2 = PixelSprite(
        rows = listOf(
            ".....KKKKKK.....",
            "...KKWWWWWWKK...",
            "..KWWSSSSSSWWK..",
            ".KWSSSSSSSSSSGK.",
            ".KSSKKSSSSKKSSK.",
            "KKRRSSSSSSSSRRKK",
            "KRRDRSSSSSSDRRRK",
            "KRRDRSSKKSSDRRRK",
            ".KKKSSSSSSSSKKK.",
            "..KSSSSSSSSGGK..",
            "...KKGGGGGGKK...",
            "...KBBK..KBBK...",
            "..KBBBK..KBBBK..",
            "..KKKK....KKKK..",
            "................",
            "................"
        ),
        palette = mamemonPalette
    )

    fun mamemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> mamemonIdle2
        else -> mamemonIdle1
    }

    // ──────────────────────────── MONZAEMON ─────────────────────────────

    private val monzaemonIdle1 = PixelSprite(
        rows = listOf(
            "..KKK......KKK..",
            ".KLYYK....KYYLK.",
            ".KYYLKKKKKKLYYK.",
            "..KLYYYYYYYYLK..",
            "..KYYRYYYYRYYK..",
            "..KYYYWKKWYYYK..",
            "..KYYYYWWYYYYK..",
            ".KKYYYYYYYYYYKK.",
            "KYYKYYWWWWYYKYYK",
            "KPYKYYWWWWYYKYPK",
            ".KK.KYYWWYYK.KK.",
            "....KYYYYYYK....",
            "...KYYDKKDYYK...",
            "...KYYK..KYYK...",
            "..KPPYK..KYPPK..",
            "..KKKK....KKKK.."
        ),
        palette = monzaemonPalette
    )

    private val monzaemonIdle2 = PixelSprite(
        rows = listOf(
            "..KKK......KKK..",
            ".KLYYK....KYYLK.",
            ".KYYLKKKKKKLYYK.",
            "..KLYYYYYYYYLK..",
            "..KYYRYYYYRYYK..",
            "..KYYYWKKWYYYK..",
            "KKKYYYYWWYYYYKKK",
            "KPYKYYYYYYYYKYPK",
            ".KKKYYWWWWYYKKK.",
            "...KYYWWWWYYK...",
            "....KYYWWYYK....",
            "....KYYYYYYK....",
            "...KYYDKKDYYK...",
            "..KPPYK..KYPPK..",
            "..KKKK....KKKK..",
            "................"
        ),
        palette = monzaemonPalette
    )

    fun monzaemon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2, SpritePose.ATTACK, SpritePose.HAPPY -> monzaemonIdle2
        else -> monzaemonIdle1
    }
}
