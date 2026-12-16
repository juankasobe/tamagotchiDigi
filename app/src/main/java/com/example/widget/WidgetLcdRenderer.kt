package com.example.widget

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import androidx.compose.ui.graphics.toArgb
import com.example.data.PetStateEntity
import com.example.engine.CareEvolutionEngine
import com.example.model.DigimonSpecies
import com.example.sprites.PixelSprite
import com.example.sprites.RivalsAndItemSprites
import com.example.sprites.SpritePose
import com.example.sprites.SpriteRegistry

/**
 * Renders the authentic Digimon Color V-Pet pixel-art LCD scene onto a crisp Bitmap
 * for the Android Home Screen AppWidget using exact SpriteRegistry 16x16 matrices.
 */
object WidgetLcdRenderer {

    fun renderLcdBitmap(pet: PetStateEntity, widthPx: Int = 240, heightPx: Int = 200): Bitmap {
        val bitmap = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        val paint = Paint(0).apply {
            isAntiAlias = false
            isFilterBitmap = false
            style = Paint.Style.FILL
        }

        val species = CareEvolutionEngine.speciesOf(pet)
        val isNight = !pet.lightsOn || pet.isSleeping
        val groundY = heightPx * 0.74f

        // 1. Day / Night pixel sky gradient
        val skyPaint = Paint(0).apply {
            shader = LinearGradient(
                0f,
                0f,
                0f,
                groundY,
                if (isNight) 0xFF101935.toInt() else 0xFF8CD3FF.toInt(),
                if (isNight) 0xFF1E2D56.toInt() else 0xFFC8ECFF.toInt(),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, widthPx.toFloat(), groundY, skyPaint)

        val unit = (widthPx / 32f).coerceAtLeast(4f)
        if (isNight) {
            // Pixel stars & moon
            paint.color = 0xFFFFF59D.toInt()
            canvas.drawRect(widthPx * 0.14f, heightPx * 0.16f, widthPx * 0.14f + unit, heightPx * 0.16f + unit, paint)
            canvas.drawRect(widthPx * 0.44f, heightPx * 0.12f, widthPx * 0.44f + unit, heightPx * 0.12f + unit, paint)
            canvas.drawRect(widthPx * 0.28f, heightPx * 0.28f, widthPx * 0.28f + unit, heightPx * 0.28f + unit, paint)

            paint.color = 0xFFFFEE58.toInt()
            val moonX = widthPx * 0.76f
            val moonY = heightPx * 0.12f
            canvas.drawRect(moonX, moonY, moonX + unit * 3f, moonY + unit * 3f, paint)
            paint.color = 0xFF101935.toInt()
            canvas.drawRect(moonX + unit, moonY, moonX + unit * 3f, moonY + unit * 2f, paint)
        } else {
            // Pixel cloud
            paint.color = 0xEEFFFFFF.toInt()
            canvas.drawRect(widthPx * 0.12f + unit, heightPx * 0.14f, widthPx * 0.12f + unit * 5f, heightPx * 0.14f + unit * 2f, paint)
            canvas.drawRect(widthPx * 0.12f, heightPx * 0.14f + unit, widthPx * 0.12f + unit * 6f, heightPx * 0.14f + unit * 2.5f, paint)
        }

        // 2. Retro pixelated meadow ground
        paint.color = if (isNight) 0xFF264D3E.toInt() else 0xFF74C96C.toInt()
        canvas.drawRect(0f, groundY, widthPx.toFloat(), groundY + heightPx * 0.10f, paint)
        paint.color = if (isNight) 0xFF1B382E.toInt() else 0xFF4FA14C.toInt()
        canvas.drawRect(0f, groundY + heightPx * 0.10f, widthPx.toFloat(), groundY + heightPx * 0.18f, paint)
        paint.color = if (isNight) 0xFF2C221E.toInt() else 0xFF7B5738.toInt()
        canvas.drawRect(0f, groundY + heightPx * 0.18f, widthPx.toFloat(), heightPx.toFloat(), paint)

        // 3. Digimon 16x16 pixel-art sprite
        val pixelSize = (minOf(widthPx, heightPx) / 21f).coerceAtLeast(5f)
        val spriteDim = pixelSize * 16f
        val pose = when {
            pet.isSleeping -> SpritePose.SLEEP
            pet.isSick -> SpritePose.SICK
            pet.pendingEvolution -> SpritePose.HAPPY
            else -> SpritePose.IDLE_1
        }
        val sprite = SpriteRegistry.getSpeciesSprite(species, pose)
        val centerX = if (pet.poopCount > 0) widthPx * 0.42f else widthPx * 0.50f
        val originX = centerX - spriteDim / 2f
        val originY = heightPx * 0.80f - spriteDim

        // Shadow
        paint.color = 0x44000000
        canvas.drawRect(
            centerX - spriteDim * 0.34f,
            heightPx * 0.78f,
            centerX + spriteDim * 0.34f,
            heightPx * 0.78f + pixelSize,
            paint
        )

        // Evolution sparkles if ready
        if (pet.pendingEvolution) {
            paint.color = 0xFFFFEE58.toInt()
            canvas.drawRect(originX - pixelSize, originY + pixelSize * 2, originX, originY + pixelSize * 3, paint)
            canvas.drawRect(originX + spriteDim + 2f, originY + pixelSize, originX + spriteDim + pixelSize + 2f, originY + pixelSize * 2, paint)
            canvas.drawRect(centerX, originY - pixelSize * 1.4f, centerX + pixelSize, originY - pixelSize * 0.4f, paint)
        }

        drawSpriteOnCanvas(canvas, sprite, originX, originY, pixelSize, paint)

        // 4. Poop icons if present
        if (pet.poopCount > 0 && species != DigimonSpecies.DIGITAMA) {
            val poopPx = pixelSize * 0.62f
            for (i in 0 until pet.poopCount.coerceAtMost(3)) {
                val px = widthPx * 0.74f - (i % 2) * (poopPx * 5.5f)
                val py = heightPx * 0.80f - poopPx * 8f - (i / 2) * (poopPx * 6.5f)
                drawSpriteOnCanvas(canvas, RivalsAndItemSprites.poopFrame1, px, py, poopPx, paint)
            }
        }

        // 5. Sickness skull
        if (pet.isSick) {
            val skullPx = pixelSize * 0.60f
            drawSpriteOnCanvas(
                canvas,
                RivalsAndItemSprites.skullSprite,
                originX + spriteDim * 0.78f,
                originY - skullPx * 2f,
                skullPx,
                paint
            )
        }

        // 6. Sleeping pixel Z
        if (isNight && pet.isSleeping) {
            val zU = pixelSize * 0.55f
            val zx = originX + spriteDim * 0.78f
            val zy = originY - zU
            paint.color = 0xFF90CAF9.toInt()
            canvas.drawRect(zx, zy, zx + zU * 3f, zy + zU, paint)
            canvas.drawRect(zx + zU * 2f, zy + zU, zx + zU * 3f, zy + zU * 2f, paint)
            canvas.drawRect(zx + zU, zy + zU * 2f, zx + zU * 2f, zy + zU * 3f, paint)
            canvas.drawRect(zx, zy + zU * 3f, zx + zU * 3f, zy + zU * 4f, paint)
        }

        // 7. Subtle LCD pixel scanline grid
        paint.color = 0x10000000
        var gx = 0f
        while (gx < widthPx) {
            canvas.drawRect(gx, 0f, gx + 1f, heightPx.toFloat(), paint)
            gx += pixelSize
        }
        var gy = 0f
        while (gy < heightPx) {
            canvas.drawRect(0f, gy, widthPx.toFloat(), gy + 1f, paint)
            gy += pixelSize
        }

        return bitmap
    }

    private fun drawSpriteOnCanvas(
        canvas: Canvas,
        sprite: PixelSprite,
        topLeftX: Float,
        topLeftY: Float,
        pixelSize: Float,
        paint: Paint
    ) {
        val gap = (pixelSize * 0.05f).coerceAtLeast(0f)
        val dim = (pixelSize - gap).coerceAtLeast(1f)
        sprite.rows.forEachIndexed { rowIdx, row ->
            row.forEachIndexed { colIdx, ch ->
                if (ch != '.' && ch != ' ') {
                    val color = sprite.palette[ch]
                    if (color != null) {
                        paint.color = color.toArgb()
                        val left = topLeftX + colIdx * pixelSize
                        val top = topLeftY + rowIdx * pixelSize
                        canvas.drawRect(left, top, left + dim, top + dim, paint)
                    }
                }
            }
        }
    }
}
