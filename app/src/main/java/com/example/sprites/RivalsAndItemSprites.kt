package com.example.sprites

import androidx.compose.ui.graphics.Color
import com.example.model.RivalDigimon

/**
 * Color pixel-art sprites for the 5 Colosseum rivals and classic V-Pet items/effects
 * (Meat, Protein Pill, Poop, Skull, Syringe, Fireballs, Digital Wall).
 */
object RivalsAndItemSprites {

    private val betamonPalette = mapOf(
        'K' to Color(0xFF15211A),
        'R' to Color(0xFFE53935), // red dorsal fin
        'L' to Color(0xFF81E68C), // bright green
        'G' to Color(0xFF43B55B), // amphibian green
        'D' to Color(0xFF287A3B), // shadow green
        'Y' to Color(0xFFFFE066), // yellow belly
        'W' to Color(0xFFFFFFFF)
    )

    private val gazimonPalette = mapOf(
        'K' to Color(0xFF161321),
        'P' to Color(0xFF8B7AC7), // violet fur
        'D' to Color(0xFF56478E), // dark violet
        'L' to Color(0xFFBDB0EB), // pale lavender highlight
        'Y' to Color(0xFFFFD54F), // fierce yellow eye
        'W' to Color(0xFFFFFFFF)
    )

    private val ogremonPalette = mapOf(
        'K' to Color(0xFF152014),
        'G' to Color(0xFF55A646), // green ogre skin
        'D' to Color(0xFF336E2A), // dark green shadow
        'W' to Color(0xFFF5F3EB), // white hair & bone club
        'B' to Color(0xFF795548), // loincloth leather
        'R' to Color(0xFFE53935)  // fierce eyes
    )

    private val kuwagamonPalette = mapOf(
        'K' to Color(0xFF1F0E0E),
        'R' to Color(0xFFD93829), // crimson shell
        'L' to Color(0xFFFF6E5E), // shell highlight
        'D' to Color(0xFF8C1D18), // shell dark
        'S' to Color(0xFFE0E6ED), // silver pincers
        'Y' to Color(0xFFFFEB3B)  // eyes
    )

    private val andromonPalette = mapOf(
        'K' to Color(0xFF121821),
        'S' to Color(0xFFCFD8DC), // bright steel
        'M' to Color(0xFF78909C), // metallic shadow
        'B' to Color(0xFF29B6F6), // cyber blue cables
        'R' to Color(0xFFFF1744), // red visor eye
        'G' to Color(0xFF455A64)  // dark armor joints
    )

    private val betamonSprite = PixelSprite(
        rows = listOf(
            "................",
            ".......R........",
            "......KRRK......",
            ".....KRRRRK.....",
            "....KLRRRRLK....",
            "...KLLGGGGLLK...",
            "..KLWGGGGGGGDK..",
            ".KGGKGGGGGGGGDK.",
            ".KGGGGGGGGGGGDK.",
            ".KGGYYYYYYYYDDK.",
            "..KYYYYYYYYDDK..",
            "..KGGK....KGGK..",
            ".KGGGK....KGGGK.",
            ".KKKK......KKKK.",
            "................",
            "................"
        ),
        palette = betamonPalette
    )

    private val gazimonSprite = PixelSprite(
        rows = listOf(
            "....KK....KK....",
            "...KLPK..KPLK...",
            "...KPPK..KPPK...",
            "..KLPPKKKKPPLK..",
            "..KPPPPPPPPPPK..",
            ".KPPYPPPPPYYPK..",
            ".KPPWPPPPPPWPK..",
            "..KPPPPPPPPPDK..",
            "...KKPPPPPPDDKK.",
            "..KWKPPPPPPPDDDK",
            "...KDPPPPPPPDDKK",
            "....KPPPKKPPPK..",
            "...KWPPPKKWPPPK.",
            "...KKKKK..KKKKK.",
            "................",
            "................"
        ),
        palette = gazimonPalette
    )

    private val ogremonSprite = PixelSprite(
        rows = listOf(
            "..W...WWWW...W..",
            ".KWWKWWWWWWKWWK.",
            "..KKWGGGGGGWKK..",
            "...KGRGGGGRGK...",
            "...KGGGGGGGGK...",
            "W.KKGGWWWWGGKK..",
            "WWKGGGGGGGGGGK..",
            "WWKGGDGGGGDGGK..",
            ".KK.KGGGGGGK.KK.",
            "....KBBBBBBK....",
            "....KBBKKBBK....",
            "...KGGK..KGGK...",
            "...KDGK..KGDK...",
            "..KDDGK..KGDDK..",
            "..KKKK....KKKK..",
            "................"
        ),
        palette = ogremonPalette
    )

    private val kuwagamonSprite = PixelSprite(
        rows = listOf(
            ".KSK........KSK.",
            "KSSSK......KSSSK",
            "KSSSKK....KKSSSK",
            ".KSSKLLKKLLKSSK.",
            "..KKLLRRRRLLKK..",
            "..KLRRYRRYRRLK..",
            ".KLRRRRRRRRRRLK.",
            "KLLKRRRRRRRRKLLK",
            "KRRKRRDDDDDRKRRK",
            ".KK.KRRRRRRK.KK.",
            "...KRRK..KRRK...",
            "..KRRK....KRRK..",
            "..KDK......KDK..",
            ".KKK........KKK.",
            "................",
            "................"
        ),
        palette = kuwagamonPalette
    )

    private val andromonSprite = PixelSprite(
        rows = listOf(
            ".....KKKKKK.....",
            "....KSSSSSSK....",
            "...KSSMRRMSSK...",
            "...KSSMMMMSSK...",
            "..KKSSBBBBSSKK..",
            ".KSSKSSMMSSKSSK.",
            ".KSMKSSBBSSKMSK.",
            ".KGGKSMMMMSKGGK.",
            "..KK.KBBBBK.KK..",
            "....KSSKKSSK....",
            "....KSMKKMSK....",
            "...KSSK..KSSK...",
            "...KMMK..KMMK...",
            "..KGGGK..KGGGK..",
            "..KKKK....KKKK..",
            "................"
        ),
        palette = andromonPalette
    )

    fun rival(rival: RivalDigimon, attackPose: Boolean): PixelSprite {
        // Subtle 1px shift handled at draw time; crisp iconic silhouettes per rival
        return when (rival) {
            RivalDigimon.BETAMON -> betamonSprite
            RivalDigimon.GAZIMON -> gazimonSprite
            RivalDigimon.OGREMON -> ogremonSprite
            RivalDigimon.KUWAGAMON -> kuwagamonSprite
            RivalDigimon.ANDROMON -> andromonSprite
        }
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
