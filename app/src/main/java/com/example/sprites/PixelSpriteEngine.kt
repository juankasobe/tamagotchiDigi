package com.example.sprites

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import com.example.model.DigimonSpecies
import com.example.model.RivalDigimon

enum class SpritePose {
    IDLE_1,
    IDLE_2,
    HAPPY,
    EAT,
    ATTACK,
    SLEEP,
    SICK
}

data class PixelSprite(
    val rows: List<String>,
    val palette: Map<Char, Color>
) {
    val height: Int get() = rows.size
    val width: Int get() = rows.maxOfOrNull { it.length } ?: 0
}

object SpriteRegistry {
    fun getSpeciesSprite(species: DigimonSpecies, pose: SpritePose): PixelSprite {
        return when (species) {
            DigimonSpecies.DIGITAMA -> BabyAndAgumonSprites.digitama(pose)
            DigimonSpecies.BOTAMON -> BabyAndAgumonSprites.botamon(pose)
            DigimonSpecies.KOROMON -> BabyAndAgumonSprites.koromon(pose)
            DigimonSpecies.AGUMON -> BabyAndAgumonSprites.agumon(pose)
            DigimonSpecies.GREYMON -> ChampionAndUltimateSprites.greymon(pose)
            DigimonSpecies.TYRANOMON -> ChampionAndUltimateSprites.tyranomon(pose)
            DigimonSpecies.MERAMON -> ChampionAndUltimateSprites.meramon(pose)
            DigimonSpecies.DEVIMON -> ChampionAndUltimateSprites.devimon(pose)
            DigimonSpecies.NUMEMON -> ChampionAndUltimateSprites.numemon(pose)
            DigimonSpecies.METALGREYMON -> ChampionAndUltimateSprites.metalGreymon(pose)
            DigimonSpecies.MAMEMON -> ChampionAndUltimateSprites.mamemon(pose)
            DigimonSpecies.MONZAEMON -> ChampionAndUltimateSprites.monzaemon(pose)
        }
    }

    fun getRivalSprite(rival: RivalDigimon, attackPose: Boolean): PixelSprite {
        return RivalsAndItemSprites.rival(rival, attackPose)
    }
}

/**
 * Renders a pixel matrix crisply without bilinear blur, preserving authentic V-Pet Color LCD pixels.
 */
fun DrawScope.drawPixelSprite(
    sprite: PixelSprite,
    topLeft: Offset,
    pixelSize: Float,
    flipX: Boolean = false,
    silhouetteColor: Color? = null,
    subPixelGap: Float = 0.06f
) {
    val gap = (pixelSize * subPixelGap).coerceAtLeast(0f)
    val drawDim = (pixelSize - gap).coerceAtLeast(1f)
    val cols = sprite.width

    sprite.rows.forEachIndexed { rowIdx, row ->
        row.forEachIndexed { colIdx, ch ->
            if (ch != '.' && ch != ' ') {
                val baseColor = sprite.palette[ch]
                if (baseColor != null) {
                    val finalColor = silhouetteColor ?: baseColor
                    val targetCol = if (flipX) (cols - 1 - colIdx) else colIdx
                    drawRect(
                        color = finalColor,
                        topLeft = Offset(
                            x = topLeft.x + targetCol * pixelSize,
                            y = topLeft.y + rowIdx * pixelSize
                        ),
                        size = Size(drawDim, drawDim)
                    )
                }
            }
        }
    }
}
