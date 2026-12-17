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
    SAD,
    SICK
}

data class PixelSprite(
    val rows: List<String>,
    val palette: Map<Char, Color>
) {
    val height: Int get() = rows.size
    val width: Int get() = rows.maxOfOrNull { it.length } ?: 0
}

/**
 * Utility for building exact 24x24 pixel matrices and creating clean, pixel-accurate pose edits
 * (shifting, patching eyes/mouths/limbs, swapping shades) without ever breaking grid dimensions.
 */
class PixelGrid24(initialRows: List<String>) {
    private val grid: Array<CharArray> = Array(24) { r ->
        val src = initialRows.getOrElse(r) { "" }
        CharArray(24) { c -> if (c < src.length) src[c] else '.' }
    }

    fun set(x: Int, y: Int, ch: Char) {
        if (x in 0..23 && y in 0..23) {
            grid[y][x] = ch
        }
    }

    fun fillRect(x: Int, y: Int, w: Int, h: Int, ch: Char) {
        for (ry in y until (y + h)) {
            for (rx in x until (x + w)) {
                set(rx, ry, ch)
            }
        }
    }

    fun patch(startX: Int, startY: Int, pattern: List<String>) {
        pattern.forEachIndexed { dy, row ->
            row.forEachIndexed { dx, ch ->
                if (ch != '_') { // '_' preserves existing pixel
                    set(startX + dx, startY + dy, ch)
                }
            }
        }
    }

    fun shift(dx: Int, dy: Int): PixelGrid24 {
        val next = Array(24) { CharArray(24) { '.' } }
        for (y in 0..23) {
            for (x in 0..23) {
                val nx = x + dx
                val ny = y + dy
                if (nx in 0..23 && ny in 0..23) {
                    next[ny][nx] = grid[y][x]
                }
            }
        }
        return PixelGrid24(next.map { String(it) })
    }

    /**
     * Squashes the upper body gently down by 1-2 rows (useful for curled SLEEP or slumped SAD poses).
     */
    fun squashDown(splitRow: Int = 12): PixelGrid24 {
        val next = Array(24) { CharArray(24) { '.' } }
        for (y in 0 until splitRow) {
            val dstY = (y + 2).coerceAtMost(23)
            for (x in 0..23) {
                if (grid[y][x] != '.') next[dstY][x] = grid[y][x]
            }
        }
        for (y in splitRow..23) {
            val dstY = (y + 1).coerceAtMost(23)
            for (x in 0..23) {
                if (grid[y][x] != '.') next[dstY][x] = grid[y][x]
            }
        }
        return PixelGrid24(next.map { String(it) })
    }

    fun toSprite(palette: Map<Char, Color>): PixelSprite =
        PixelSprite(rows = grid.map { String(it) }, palette = palette)
}

object SpriteRegistry {
    fun getSpeciesSprite(species: DigimonSpecies, pose: SpritePose): PixelSprite {
        return when (species) {
            DigimonSpecies.DIGITAMA -> BabyAndAgumonSprites24.digitama(pose)
            DigimonSpecies.BOTAMON -> BabyAndAgumonSprites24.botamon(pose)
            DigimonSpecies.KOROMON -> BabyAndAgumonSprites24.koromon(pose)
            DigimonSpecies.AGUMON -> BabyAndAgumonSprites24.agumon(pose)
            DigimonSpecies.GREYMON -> DinoAndFlameChampionSprites24.greymon(pose)
            DigimonSpecies.TYRANOMON -> DinoAndFlameChampionSprites24.tyranomon(pose)
            DigimonSpecies.MERAMON -> DinoAndFlameChampionSprites24.meramon(pose)
            DigimonSpecies.DEVIMON -> DarkAndUltimateSprites24.devimon(pose)
            DigimonSpecies.NUMEMON -> DarkAndUltimateSprites24.numemon(pose)
            DigimonSpecies.METALGREYMON -> DarkAndUltimateSprites24.metalGreymon(pose)
            DigimonSpecies.MAMEMON -> DarkAndUltimateSprites24.mamemon(pose)
            DigimonSpecies.MONZAEMON -> DarkAndUltimateSprites24.monzaemon(pose)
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
    subPixelGap: Float = 0.05f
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
