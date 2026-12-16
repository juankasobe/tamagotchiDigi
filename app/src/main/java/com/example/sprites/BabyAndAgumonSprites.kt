package com.example.sprites

import androidx.compose.ui.graphics.Color

/**
 * Hand-crafted 16x16 color pixel sprites faithful to the original Bandai Digimon Color V-Pet
 * for the Digitama -> Botamon -> Koromon -> Agumon core line.
 */
object BabyAndAgumonSprites {

    private val eggPalette = mapOf(
        'K' to Color(0xFF1D1816), // crisp outline
        'W' to Color(0xFFFFF8E8), // warm cream highlight
        'C' to Color(0xFFF3E2BE), // egg body
        'S' to Color(0xFFD6BA8A), // egg shadow
        'O' to Color(0xFFF07B22), // Agumon orange spots
        'R' to Color(0xFFC44E15)  // deep spot shading
    )

    private val botamonPalette = mapOf(
        'K' to Color(0xFF121318), // pitch black outline
        'B' to Color(0xFF282C38), // soft black fur
        'G' to Color(0xFF444A5E), // fur highlight
        'Y' to Color(0xFFFFE042), // bright yellow eye
        'A' to Color(0xFFE6A100), // amber eye shade
        'P' to Color(0xFFFF7A9A), // tiny mouth
        'W' to Color(0xFFFFFFFF)
    )

    private val koromonPalette = mapOf(
        'K' to Color(0xFF23161C), // dark outline
        'L' to Color(0xFFFFB5C9), // light pink highlight
        'P' to Color(0xFFF482A3), // classic Koromon pink
        'D' to Color(0xFFCC587B), // pink shadow
        'R' to Color(0xFFD92638), // crimson eye
        'W' to Color(0xFFFFFFFF), // eye glint / teeth
        'M' to Color(0xFF9C1F34)  // open mouth interior
    )

    private val agumonPalette = mapOf(
        'K' to Color(0xFF1D1510), // crisp dark outline
        'H' to Color(0xFFFFC14A), // bright golden-orange highlight
        'O' to Color(0xFFF48C22), // iconic Agumon orange
        'D' to Color(0xFFC85C12), // warm deep orange shadow
        'G' to Color(0xFF33CC59), // classic emerald green eye
        'E' to Color(0xFF157A32), // dark green eye shade
        'W' to Color(0xFFFAF8F2), // white claws & eye highlight
        'R' to Color(0xFFD93829), // roaring mouth interior
        'Y' to Color(0xFFFFEE58)  // fire glint
    )

    // ───────────────────────────── DIGITAMA ─────────────────────────────

    private val digitamaIdle1 = PixelSprite(
        rows = listOf(
            "................",
            "......KKKK......",
            "....KKWWWWKK....",
            "...KWWWOOWCCK...",
            "..KWWWOORWCCCK..",
            "..KWWCCCCCOOCK..",
            ".KWWCCCOOCCCSCK.",
            ".KWCCCOORCCSSCK.",
            ".KCCCOOCCCSSSSK.",
            ".KCCCCCCCCSSSCK.",
            ".KCCOOCCCSSSSCK.",
            "..KCORCCCSSSSK..",
            "..KCCCCCSSSSSK..",
            "...KCCSSSSSSK...",
            "....KKKKKKKK....",
            "................"
        ),
        palette = eggPalette
    )

    private val digitamaIdle2 = PixelSprite(
        rows = listOf(
            "................",
            ".......KKKK.....",
            ".....KKWWWWKK...",
            "....KWWWOOWCCK..",
            "...KWWWOORWCCCK.",
            "...KWWCCCCCOOCK.",
            "..KWWCCCOOCCCSCK",
            "..KWCCCOORCCSSCK",
            "..KCCCOOCCCSSSSK",
            "..KCCCCCCCCSSSCK",
            "..KCCOOCCCSSSSCK",
            "...KCORCCCSSSSK.",
            "...KCCCCCSSSSSK.",
            "....KCCSSSSSSK..",
            ".....KKKKKKKK...",
            "................"
        ),
        palette = eggPalette
    )

    private val digitamaCrack = PixelSprite(
        rows = listOf(
            ".....KKKKKK.....",
            "...KKWWWWWWKK...",
            "..KWWWOOWCCCCK..",
            ".KWWWOORKWCCCCK.",
            ".KWWCCCKKCCOOCK.",
            ".KWCCCKCCKCCSCK.",
            ".KCCCKKKCCKSSCK.",
            ".KCKKCCKKCKSSSK.",
            ".KCCCCCCCCSSSCK.",
            ".KCCOOCCCSSSSCK.",
            "..KCORCCCSSSSK..",
            "..KCCCCCSSSSSK..",
            "...KCCSSSSSSK...",
            "....KKKKKKKK....",
            "................",
            "................"
        ),
        palette = eggPalette
    )

    fun digitama(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2 -> digitamaIdle2
        SpritePose.HAPPY, SpritePose.ATTACK -> digitamaCrack
        else -> digitamaIdle1
    }

    // ───────────────────────────── BOTAMON ──────────────────────────────

    private val botamonIdle1 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "................",
            ".....K..K..K....",
            "....KGBKBGK.....",
            "...KGGGBBBBK....",
            "..KGBBBBBBBBK...",
            "..KBBYABBBYAK...",
            "..KBBYYBBBYYK...",
            "..KBBBBBBBBBK...",
            "..KBBBBBBBBBK...",
            "...KBBBBBBBK....",
            "....KKKKKKK.....",
            "................",
            "................"
        ),
        palette = botamonPalette
    )

    private val botamonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "................",
            "................",
            "....K..K..K.....",
            "...KGBKBGKBK....",
            "..KGGGBBBBBBK...",
            ".KGBBBBBBBBBBK..",
            ".KBBYABBBYABBK..",
            ".KBBYYBBBYYBBK..",
            ".KBBBBBBBBBBBK..",
            "..KBBBBBBBBBK...",
            "...KKKKKKKKK....",
            "................",
            "................"
        ),
        palette = botamonPalette
    )

    private val botamonHappy = PixelSprite(
        rows = listOf(
            "................",
            ".....K..K..K....",
            "....KGBKBGK.....",
            "...KGGGBBBBK....",
            "..KGBBBBBBBBK...",
            "..KBYYKBBYYBK...",
            "..KBYKBBBBYKK...",
            "..KBBBBPPBBBK...",
            "..KBBBBBBBBBK...",
            "...KBBBBBBBK....",
            "....KKKKKKK.....",
            "................",
            "................",
            "................",
            "................",
            "................"
        ),
        palette = botamonPalette
    )

    private val botamonEat = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            ".....K..K..K....",
            "....KGBKBGK.....",
            "...KGGGBBBBK....",
            "..KGBBBBBBBBK...",
            "..KBBYABBBYAK...",
            "..KBBBBBBBBBK...",
            "..KBBPPPPPBBK...",
            "..KBBPPPPPBBK...",
            "..KBBBBBBBBBK...",
            "...KBBBBBBBK....",
            "....KKKKKKK.....",
            "................",
            "................"
        ),
        palette = botamonPalette
    )

    private val botamonSleep = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "................",
            "................",
            "....K..K..K.....",
            "...KGBKBGKBK....",
            "..KGGGBBBBBBK...",
            ".KGBBBBBBBBBBK..",
            ".KBBKKKBBKKKBK..",
            ".KBBBBBBBBBBBK..",
            ".KBBBBBBBBBBBK..",
            "..KBBBBBBBBBK...",
            "...KKKKKKKKK....",
            "................",
            "................"
        ),
        palette = botamonPalette
    )

    fun botamon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2 -> botamonIdle2
        SpritePose.HAPPY, SpritePose.ATTACK -> botamonHappy
        SpritePose.EAT -> botamonEat
        SpritePose.SLEEP, SpritePose.SICK -> botamonSleep
        else -> botamonIdle1
    }

    // ───────────────────────────── KOROMON ──────────────────────────────

    private val koromonIdle1 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "....KK....KK....",
            "...KLLK..KLLK...",
            "..KLPPLKKLPPLK..",
            "..KLPPPPPPPPLK..",
            ".KLPPPPPPPPPPLK.",
            ".KPPWRPPPWRPPPK.",
            ".KPPRRPPPRRPPPK.",
            ".KPPPPPPPPPPPDK.",
            "..KPPPKKKPPPDK..",
            "..KPPPPPPPPDDK..",
            "...KPPPPPDDDK...",
            "....KKKKKKKK....",
            "................",
            "................"
        ),
        palette = koromonPalette
    )

    private val koromonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "...KK......KK...",
            "..KLLKK..KKLLK..",
            ".KLPPLLKKLLPPLK.",
            ".KLPPPPPPPPPPLK.",
            ".KPPWRPPPWRPPPK.",
            ".KPPRRPPPRRPPPK.",
            ".KPPPPPPPPPPPDK.",
            ".KPPPKKKKKPPDDK.",
            "..KPPPPPPPPDDK..",
            "...KPPPPDDDDK...",
            "....KKKKKKKK....",
            "................",
            "................"
        ),
        palette = koromonPalette
    )

    private val koromonHappy = PixelSprite(
        rows = listOf(
            "....KK....KK....",
            "...KLLK..KLLK...",
            "..KLPPLKKLPPLK..",
            "..KLPPPPPPPPLK..",
            ".KLPPPPPPPPPPLK.",
            ".KPPKKKPPKKKPPK.",
            ".KPPPPPPPPPPPDK.",
            ".KPPWMMMMMWPPDK.",
            ".KPPPMMMMMPPPDK.",
            "..KPPPPPPPPDDK..",
            "...KPPPPPDDDK...",
            "....KKKKKKKK....",
            "................",
            "................",
            "................",
            "................"
        ),
        palette = koromonPalette
    )

    private val koromonEat = PixelSprite(
        rows = listOf(
            "................",
            "....KK....KK....",
            "...KLLK..KLLK...",
            "..KLPPLKKLPPLK..",
            "..KLPPPPPPPPLK..",
            ".KLPPPPPPPPPPLK.",
            ".KPPWRPPPWRPPPK.",
            ".KPPRRPPPRRPPPK.",
            ".KPPWMMMMMWPPDK.",
            ".KPPWMMMMMWPPDK.",
            "..KPPPMMMMPDDK..",
            "..KPPPPPPPPDDK..",
            "...KPPPPPDDDK...",
            "....KKKKKKKK....",
            "................",
            "................"
        ),
        palette = koromonPalette
    )

    private val koromonSleep = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "...KK......KK...",
            "..KLLKK..KKLLK..",
            ".KLPPLLKKLLPPLK.",
            ".KLPPPPPPPPPPLK.",
            ".KPPKKKPPKKKPPK.",
            ".KPPPPPPPPPPPDK.",
            ".KPPPPPPPPPPDDK.",
            "..KPPPPPPPPDDK..",
            "...KPPPPDDDDK...",
            "....KKKKKKKK....",
            "................",
            "................",
            "................"
        ),
        palette = koromonPalette
    )

    fun koromon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2 -> koromonIdle2
        SpritePose.HAPPY, SpritePose.ATTACK -> koromonHappy
        SpritePose.EAT -> koromonEat
        SpritePose.SLEEP, SpritePose.SICK -> koromonSleep
        else -> koromonIdle1
    }

    // ───────────────────────────── AGUMON ───────────────────────────────
    // Authentic V-Pet Color silhouette facing left: large snout, emerald eye,
    // sturdy reptilian body, 3-clawed arms, stout tail, chunky clawed feet.

    private val agumonIdle1 = PixelSprite(
        rows = listOf(
            ".....KKKKKK.....",
            "...KKHHOOOOK....",
            "..KHHHOOOOOOK...",
            ".KHHOWGOOOOOOK..",
            ".KHOOOGEOOOOOK..",
            ".KOOOOOOOOOOOK..",
            ".KOOOKKKKKOOOK..",
            "..KKKK..KOOOK...",
            "......KKOOOOKK..",
            "....KKOOOOOOOKK.",
            "...KWKOOOOOOOOKK",
            "....KDOOOOOOODDK",
            ".....KDOOOODDDKK",
            ".....KOOOKKOOK..",
            "....KWOOOKWOOOK.",
            "....KKKKK.KKKKK."
        ),
        palette = agumonPalette
    )

    private val agumonIdle2 = PixelSprite(
        rows = listOf(
            "................",
            ".....KKKKKK.....",
            "...KKHHOOOOK....",
            "..KHHHOOOOOOK...",
            ".KHHOWGOOOOOOK..",
            ".KHOOOGEOOOOOK..",
            ".KOOOOOOOOOOOK..",
            ".KOOKRKKKKOOOK..",
            "..KKKK..KOOOK...",
            "....KKKOOOOOKK..",
            "...KWKOOOOOOOOKK",
            "....KDOOOOOOODDK",
            ".....KDOOOODDDKK",
            "....KOOOK.KOOK..",
            "...KWOOOK.WOOOK.",
            "...KKKKK..KKKKK."
        ),
        palette = agumonPalette
    )

    private val agumonHappy = PixelSprite(
        rows = listOf(
            "....KKKKKK......",
            "..KKHHOOOOK.....",
            ".KHHHOOOOOOK....",
            "KHHOKKOOOOOOK...",
            "KHOOGEOOOOOOK...",
            "KOOORRRROOOOK...",
            ".KKRRRRKKOOOK...",
            "..KKKKK.KOOOK...",
            "..KWK.KKOOOOKK..",
            "...KDOOOOOOOOKK.",
            "....KDOOOOOODDK.",
            ".....KDOOOODDDK.",
            "....KOOOK.KOOOK.",
            "...KWOOOK.KWOOOK",
            "...KKKKK..KKKKK.",
            "................"
        ),
        palette = agumonPalette
    )

    private val agumonEat = PixelSprite(
        rows = listOf(
            ".....KKKKKK.....",
            "...KKHHOOOOK....",
            "..KHHHOOOOOOK...",
            ".KHHOWGOOOOOOK..",
            ".KHOOOGEOOOOOK..",
            ".KOORRRRROOOOK..",
            ".KORRRRRRROOOK..",
            "..KKRRRRKKOOOK..",
            "....KKKKKOOOKK..",
            "...KWKOOOOOOOOKK",
            "....KDOOOOOOODDK",
            ".....KDOOOODDDKK",
            ".....KOOOKKOOK..",
            "....KWOOOKWOOOK.",
            "....KKKKK.KKKKK.",
            "................"
        ),
        palette = agumonPalette
    )

    private val agumonAttack = PixelSprite(
        rows = listOf(
            "....KKKKKK......",
            "..KKHHOOOOK.....",
            ".KHHHOOOOOOK....",
            "KHHOWGOOOOOOK...",
            "KHOOGEOOOOOOK...",
            "KYYRRRRRROOOK...",
            "KYYRRRRRROOOK...",
            ".KKKRRRRKKOOKK..",
            "..KWKOOOOOOOOKK.",
            "...KDOOOOOOOODDK",
            "....KDOOOOOODDDK",
            ".....KDOOOODDDKK",
            "....KOOOK.KOOOK.",
            "...KWOOOK.KWOOOK",
            "...KKKKK..KKKKK.",
            "................"
        ),
        palette = agumonPalette
    )

    private val agumonSleep = PixelSprite(
        rows = listOf(
            "................",
            "................",
            "................",
            "................",
            ".....KKKKKK.....",
            "...KKHHOOOOK....",
            "..KHHHOOOOOOK...",
            ".KHHKKKOOOOOOK..",
            ".KOOOOOOOOOOOK..",
            ".KOOOOOOOOOOOKK.",
            "..KKOOOOOOOODDDK",
            "...KDOOOOOODDDKK",
            "...KDOOOOOODDDK.",
            "....KWOOOKWOOOK.",
            "....KKKKKKKKKK..",
            "................"
        ),
        palette = agumonPalette
    )

    private val agumonSick = PixelSprite(
        rows = listOf(
            "................",
            ".....KKKKKK.....",
            "...KKOOOOOOK....",
            "..KOOOOOOOOOK...",
            ".KOOOKOKOOOOOK..",
            ".KOOOOOKOOOOOK..",
            ".KOOOKOKOOOOOK..",
            "..KKKK..KOOOK...",
            "......KKOOOOKK..",
            "....KKDOOOOOOKK.",
            "...KWKDOOOOOODDK",
            "....KDDDOOOODDDK",
            ".....KDDDDDDDDK.",
            ".....KDOOKKDOK..",
            "....KWDOOKWDOOK.",
            "....KKKKK.KKKKK."
        ),
        palette = agumonPalette
    )

    fun agumon(pose: SpritePose): PixelSprite = when (pose) {
        SpritePose.IDLE_2 -> agumonIdle2
        SpritePose.HAPPY -> agumonHappy
        SpritePose.EAT -> agumonEat
        SpritePose.ATTACK -> agumonAttack
        SpritePose.SLEEP -> agumonSleep
        SpritePose.SICK -> agumonSick
        else -> agumonIdle1
    }
}
