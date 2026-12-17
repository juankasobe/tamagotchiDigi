package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DigimonSpecies
import com.example.model.RivalDigimon
import com.example.sprites.RivalsAndItemSprites
import com.example.sprites.SpritePose
import com.example.sprites.SpriteRegistry
import com.example.sprites.drawPixelSprite
import com.example.ui.theme.LcdDayGrassDark
import com.example.ui.theme.LcdDayGrassLight
import com.example.ui.theme.LcdDaySkyBottom
import com.example.ui.theme.LcdDaySkyTop
import com.example.ui.theme.LcdDaySoil
import com.example.ui.theme.LcdNightGrassDark
import com.example.ui.theme.LcdNightGrassLight
import com.example.ui.theme.LcdNightSkyBottom
import com.example.ui.theme.LcdNightSkyTop
import com.example.ui.theme.LcdNightSoil
import com.example.viewmodel.BattlePhase
import com.example.viewmodel.DigiPetUiState
import com.example.viewmodel.FeedOption
import com.example.viewmodel.LcdScreenMode
import com.example.viewmodel.TrainingPhase

@Composable
fun LcdScreenViewport(
    state: DigiPetUiState,
    onCanvasTap: () -> Unit,
    onSelectFeedOption: (FeedOption) -> Unit,
    onSelectRival: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val pet = state.pet
    val isNight = pet != null && (!pet.lightsOn || pet.isSleeping)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1.18f)
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF0E1622))
            .border(2.dp, Color(0xFF0A0D13), RoundedCornerShape(10.dp))
            .testTag("lcd_screen_canvas")
            .semantics {
                contentDescription = "Pantalla LCD retro de ${state.species.displayName}"
            }
            .clickable(onClick = onCanvasTap)
    ) {
        // Layer 1: Crisp Color LCD Canvas scene
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawLcdBackdrop(
                isNight = isNight,
                isBattle = state.screenMode == LcdScreenMode.BATTLE_GAME || state.screenMode == LcdScreenMode.TRAINING_GAME,
                animTick = state.animTick
            )

            when (state.screenMode) {
                LcdScreenMode.HOME,
                LcdScreenMode.STATS,
                LcdScreenMode.FEED_MENU,
                LcdScreenMode.BATTLE_SELECT -> drawHomeScene(state, isNight)

                LcdScreenMode.EATING_ANIM -> drawEatingScene(state)
                LcdScreenMode.CLEANING_ANIM -> drawCleaningScene(state)
                LcdScreenMode.HEALING_ANIM -> drawHealingScene(state)
                LcdScreenMode.EVOLUTION_ANIM -> drawEvolutionScene(state)
                LcdScreenMode.TRAINING_GAME -> drawTrainingScene(state)
                LcdScreenMode.BATTLE_GAME -> drawBattleScene(state)
            }

            // Subtle authentic color LCD sub-pixel grid overlay
            drawLcdPixelGridOverlay()
        }

        // Layer 2: Crisp retro HUD / Overlay views for menus & minigames
        when (state.screenMode) {
            LcdScreenMode.HOME -> HomeHudOverlay(state)
            LcdScreenMode.STATS -> StatsLcdOverlay(state)
            LcdScreenMode.FEED_MENU -> FeedMenuLcdOverlay(
                selected = state.selectedFeedOption,
                onSelect = onSelectFeedOption
            )
            LcdScreenMode.BATTLE_SELECT -> BattleSelectLcdOverlay(
                selectedIndex = state.selectedRivalIndex,
                onSelect = onSelectRival
            )
            LcdScreenMode.TRAINING_GAME -> TrainingHudOverlay(state)
            LcdScreenMode.BATTLE_GAME -> BattleHudOverlay(state)
            LcdScreenMode.EVOLUTION_ANIM -> EvolutionBannerOverlay(state)
            else -> Unit
        }
    }
}

private fun DrawScope.drawLcdBackdrop(isNight: Boolean, isBattle: Boolean, animTick: Int) {
    val w = size.width
    val h = size.height
    val groundY = h * 0.72f

    if (isBattle) {
        // Classic digital colosseum sky & grid floor
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF19243B), Color(0xFF283A5E)),
                startY = 0f,
                endY = groundY
            ),
            size = Size(w, groundY)
        )
        drawRect(
            color = Color(0xFF223047),
            topLeft = Offset(0f, groundY),
            size = Size(w, h - groundY)
        )
        drawRect(
            color = Color(0xFF42608C),
            topLeft = Offset(0f, groundY),
            size = Size(w, h * 0.03f)
        )
        // Cyber horizon grid lines
        val stepX = w / 8f
        for (i in 1..7) {
            drawLine(
                color = Color(0xFF33496B),
                start = Offset(i * stepX, groundY),
                end = Offset(i * stepX, h),
                strokeWidth = 2f
            )
        }
        return
    }

    // Day / Night pixel sky
    drawRect(
        brush = Brush.verticalGradient(
            colors = if (isNight) listOf(LcdNightSkyTop, LcdNightSkyBottom) else listOf(LcdDaySkyTop, LcdDaySkyBottom),
            startY = 0f,
            endY = groundY
        ),
        size = Size(w, groundY)
    )

    val unit = (w / 48f).coerceAtLeast(3f)
    if (isNight) {
        // Pixel stars & crescent moon
        val starColor = Color(0xFFFFF59D)
        val stars = listOf(0.14f to 0.16f, 0.34f to 0.24f, 0.56f to 0.14f, 0.84f to 0.28f, 0.72f to 0.18f)
        stars.forEachIndexed { idx, (sx, sy) ->
            val twinkle = (animTick + idx) % 3 != 0
            if (twinkle) {
                drawRect(starColor, Offset(w * sx, h * sy), Size(unit, unit))
            }
        }
        // Crescent moon
        drawRect(Color(0xFFFFEE58), Offset(w * 0.78f, h * 0.12f), Size(unit * 3f, unit * 3f))
        drawRect(LcdNightSkyTop, Offset(w * 0.78f + unit, h * 0.12f), Size(unit * 2f, unit * 2f))
    } else {
        // Pixel clouds gently drifting
        val drift = ((animTick % 24) * unit * 0.5f)
        drawPixelCloud(Offset(((w * 0.12f + drift) % (w + unit * 6)) - unit * 4, h * 0.16f), unit)
        drawPixelCloud(Offset(((w * 0.62f + drift * 0.7f) % (w + unit * 6)) - unit * 4, h * 0.23f), unit * 0.85f)
    }

    // Pixelated meadow ground
    val grassLight = if (isNight) LcdNightGrassLight else LcdDayGrassLight
    val grassDark = if (isNight) LcdNightGrassDark else LcdDayGrassDark
    val soil = if (isNight) LcdNightSoil else LcdDaySoil

    drawRect(grassLight, Offset(0f, groundY), Size(w, h * 0.10f))
    drawRect(grassDark, Offset(0f, groundY + h * 0.10f), Size(w, h * 0.08f))
    drawRect(soil, Offset(0f, groundY + h * 0.18f), Size(w, h - (groundY + h * 0.18f)))

    // Pixel grass notches for authentic retro charm
    val notchW = unit * 2f
    var x = 0f
    var toggle = false
    while (x < w) {
        if (toggle) {
            drawRect(grassDark, Offset(x, groundY), Size(notchW, unit))
        }
        x += notchW
        toggle = !toggle
    }
}

private fun DrawScope.drawPixelCloud(origin: Offset, unit: Float) {
    val cloudColor = Color(0xEEFFFFFF)
    drawRect(cloudColor, Offset(origin.x + unit, origin.y), Size(unit * 4f, unit * 2f))
    drawRect(cloudColor, Offset(origin.x, origin.y + unit), Size(unit * 6f, unit * 1.4f))
}

private fun DrawScope.drawHomeScene(state: DigiPetUiState, isNight: Boolean) {
    val pet = state.pet ?: return
    val pose = com.example.engine.CareEvolutionEngine.resolveHomePose(pet, state.animTick, state.overridePose)
    val sprite = SpriteRegistry.getSpeciesSprite(state.species, pose)

    val targetSpriteDim = minOf(size.width, size.height) * 0.58f
    val spritePx = (targetSpriteDim / maxOf(sprite.width, sprite.height).toFloat()).coerceAtLeast(3f)
    val spriteW = spritePx * sprite.width
    val spriteH = spritePx * sprite.height
    val fxPx = (targetSpriteDim / 16f).coerceAtLeast(3.5f)

    val centerX = size.width * state.petXNormalized
    val bounceY = if (pose == SpritePose.HAPPY) -fxPx * 1.4f else 0f
    val topLeft = Offset(
        x = centerX - spriteW / 2f,
        y = size.height * 0.78f - spriteH + bounceY
    )

    // Soft pixel ground shadow
    drawRect(
        color = Color(0x44000000),
        topLeft = Offset(centerX - spriteW * 0.34f, size.height * 0.77f),
        size = Size(spriteW * 0.68f, fxPx * 0.85f)
    )

    // Evolution sparkle halo if ready
    if (pet.pendingEvolution) {
        val sparkleColor = if (state.animTick % 2 == 0) Color(0xFFFFEE58) else Color(0xFFFFB74D)
        drawRect(sparkleColor, Offset(topLeft.x - fxPx, topLeft.y + fxPx * 2), Size(fxPx, fxPx))
        drawRect(sparkleColor, Offset(topLeft.x + spriteW + fxPx * 0.4f, topLeft.y + fxPx), Size(fxPx, fxPx))
        drawRect(sparkleColor, Offset(centerX, topLeft.y - fxPx * 1.5f), Size(fxPx, fxPx))
    }

    drawPixelSprite(
        sprite = sprite,
        topLeft = topLeft,
        pixelSize = spritePx,
        flipX = state.facingRight
    )

    // Emotion FX: Happy heart & sparkle
    if (pose == SpritePose.HAPPY && state.species != DigimonSpecies.DIGITAMA) {
        val bob = if (state.animTick % 2 == 0) 0f else -fxPx
        val fx = if (state.animTick % 2 == 0) RivalsAndItemSprites.happyHeart else RivalsAndItemSprites.happySparkle
        drawPixelSprite(
            sprite = fx,
            topLeft = Offset(topLeft.x + spriteW * 0.82f, topLeft.y - fxPx * 2.5f + bob),
            pixelSize = fxPx * 0.65f
        )
    }

    // Emotion FX: Sad animated rain cloud when stats are critically low
    if (pose == SpritePose.SAD) {
        val cloud = if (state.animTick % 2 == 0) RivalsAndItemSprites.sadCloudFrame1 else RivalsAndItemSprites.sadCloudFrame2
        drawPixelSprite(
            sprite = cloud,
            topLeft = Offset(topLeft.x + spriteW * 0.72f, topLeft.y - fxPx * 3.5f),
            pixelSize = fxPx * 0.7f
        )
    }

    // Draw poop piles neatly on the right side of the grass
    val poopPixel = fxPx * 0.68f
    val poopSprite = if (state.animTick % 2 == 0) RivalsAndItemSprites.poopFrame1 else RivalsAndItemSprites.poopFrame2
    for (i in 0 until pet.poopCount.coerceAtMost(4)) {
        val px = size.width * 0.80f - (i % 2) * (poopPixel * 9f)
        val py = size.height * 0.77f - poopPixel * 8f - (i / 2) * (poopPixel * 7f)
        drawPixelSprite(poopSprite, Offset(px, py), poopPixel)
    }

    // Draw sickness skull badge floating above right
    if (pet.isSick) {
        val skullPx = fxPx * 0.65f
        val bob = if (state.animTick % 2 == 0) 0f else -skullPx
        drawPixelSprite(
            sprite = RivalsAndItemSprites.skullSprite,
            topLeft = Offset(topLeft.x + spriteW * 0.85f, topLeft.y - skullPx * 4f + bob),
            pixelSize = skullPx
        )
    }

    // Draw pixel Zzz when sleeping
    if (isNight && pet.isSleeping) {
        val zColor = Color(0xFF90CAF9)
        val zUnit = fxPx * 0.55f
        val offsetTick = (state.animTick % 3) * zUnit
        drawPixelZ(Offset(topLeft.x + spriteW * 0.8f, topLeft.y - offsetTick), zUnit, zColor)
        drawPixelZ(Offset(topLeft.x + spriteW * 1.05f, topLeft.y - zUnit * 4f - offsetTick), zUnit * 0.8f, zColor)
    }
}

private fun DrawScope.drawPixelZ(origin: Offset, u: Float, color: Color) {
    drawRect(color, Offset(origin.x, origin.y), Size(u * 3f, u))
    drawRect(color, Offset(origin.x + u * 2f, origin.y + u), Size(u, u))
    drawRect(color, Offset(origin.x + u, origin.y + u * 2f), Size(u, u))
    drawRect(color, Offset(origin.x, origin.y + u * 3f), Size(u * 3f, u))
}

private fun DrawScope.drawEatingScene(state: DigiPetUiState) {
    val pose = state.overridePose ?: SpritePose.EAT
    val petSprite = SpriteRegistry.getSpeciesSprite(state.species, pose)
    val targetSpriteDim = minOf(size.width, size.height) * 0.58f
    val spritePx = (targetSpriteDim / maxOf(petSprite.width, petSprite.height).toFloat()).coerceAtLeast(3f)
    val spriteH = spritePx * petSprite.height
    val fxPx = (targetSpriteDim / 16f).coerceAtLeast(3.5f)

    // Pet on right facing left toward food
    val petOrigin = Offset(size.width * 0.48f, size.height * 0.78f - spriteH)
    drawPixelSprite(petSprite, petOrigin, spritePx, flipX = false)

    // Food on left
    val foodSprite = if (state.eatIsProtein) {
        RivalsAndItemSprites.proteinPill
    } else {
        when (state.eatStage) {
            0 -> RivalsAndItemSprites.meatFull
            1 -> RivalsAndItemSprites.meatHalf
            else -> RivalsAndItemSprites.meatBone
        }
    }
    val foodPx = fxPx * 0.9f
    val foodOrigin = Offset(size.width * 0.16f, size.height * 0.76f - foodPx * 8f)
    drawPixelSprite(foodSprite, foodOrigin, foodPx)
}

private fun DrawScope.drawCleaningScene(state: DigiPetUiState) {
    drawHomeScene(state, isNight = false)
    val waveX = size.width * (1f - state.cleanWaveProgress)
    val waveW = size.width * 0.22f
    drawRect(
        color = Color(0xCC4FC3F7),
        topLeft = Offset(waveX - waveW * 0.5f, 0f),
        size = Size(waveW, size.height)
    )
    drawRect(
        color = Color(0xEEFFFFFF),
        topLeft = Offset(waveX - waveW * 0.5f, 0f),
        size = Size(waveW * 0.25f, size.height)
    )
}

private fun DrawScope.drawHealingScene(state: DigiPetUiState) {
    drawHomeScene(state, isNight = false)
    val px = (minOf(size.width, size.height) / 28f).coerceAtLeast(4f)
    val bob = if (state.animTick % 2 == 0) 0f else -px * 1.5f
    drawPixelSprite(
        sprite = RivalsAndItemSprites.syringeSprite,
        topLeft = Offset(size.width * 0.20f, size.height * 0.34f + bob),
        pixelSize = px * 1.1f
    )
    // Green healing cross sparkles
    val c = Color(0xFF69F0AE)
    drawRect(c, Offset(size.width * 0.74f, size.height * 0.30f + bob), Size(px * 3f, px))
    drawRect(c, Offset(size.width * 0.74f + px, size.height * 0.30f - px + bob), Size(px, px * 3f))
}

private fun DrawScope.drawEvolutionScene(state: DigiPetUiState) {
    val anim = state.evolutionAnim ?: return
    val showNew = anim.finished || (anim.step >= 6 && anim.step % 2 == 0)
    val displaySpecies = if (showNew) anim.toSpecies else anim.fromSpecies
    val pose = if (anim.finished) SpritePose.HAPPY else SpritePose.IDLE_1
    val sprite = SpriteRegistry.getSpeciesSprite(displaySpecies, pose)

    val targetSpriteDim = minOf(size.width, size.height) * 0.62f
    val spritePx = (targetSpriteDim / maxOf(sprite.width, sprite.height).toFloat()).coerceAtLeast(3f)
    val spriteW = spritePx * sprite.width
    val spriteH = spritePx * sprite.height
    val topLeft = Offset((size.width - spriteW) / 2f, size.height * 0.76f - spriteH)

    // Radiant background flash
    if (!anim.finished && anim.step % 2 == 1) {
        drawRect(Color(0x55FFF9C4), Offset.Zero, size)
    }

    val silhouette = if (!anim.finished && anim.step % 2 == 1) Color(0xFFFFF59D) else null
    drawPixelSprite(sprite, topLeft, spritePx, silhouetteColor = silhouette)
}

private fun DrawScope.drawTrainingScene(state: DigiPetUiState) {
    val t = state.training
    val groundY = size.height * 0.74f

    // Player Digimon on right facing left
    val petPose = when (t.phase) {
        TrainingPhase.FIRING -> SpritePose.ATTACK
        TrainingPhase.RESULT -> if (t.hits >= 3) SpritePose.HAPPY else SpritePose.SAD
        else -> if (state.animTick % 2 == 0) SpritePose.IDLE_1 else SpritePose.IDLE_2
    }
    val petSprite = SpriteRegistry.getSpeciesSprite(state.species, petPose)
    val targetSpriteDim = minOf(size.width, size.height) * 0.54f
    val spritePx = (targetSpriteDim / maxOf(petSprite.width, petSprite.height).toFloat()).coerceAtLeast(3f)
    val spriteH = spritePx * petSprite.height
    val fxPx = (targetSpriteDim / 16f).coerceAtLeast(3.5f)

    val petOrigin = Offset(size.width * 0.58f, groundY - spriteH)
    drawPixelSprite(petSprite, petOrigin, spritePx, flipX = false)

    // Digital brick target wall on left (shrinks as blocks break)
    if (t.wallBlocksLeft > 0) {
        val wallPx = fxPx * 1.15f
        val wallOrigin = Offset(size.width * 0.12f, groundY - wallPx * 10f)
        drawPixelSprite(RivalsAndItemSprites.digitalWall, wallOrigin, wallPx)
    }

    // Animated projectile flying from right (pet) to left (wall)
    if (t.phase == TrainingPhase.FIRING) {
        val startX = petOrigin.x - fxPx * 2f
        val endX = size.width * 0.18f
        val curX = startX + (endX - startX) * t.projectileProgress
        val fireball = RivalsAndItemSprites.fireballSprite(
            coreColor = Color(state.species.attackColorHex),
            big = t.lastShotWasCrit
        )
        drawPixelSprite(fireball, Offset(curX, groundY - spriteH * 0.65f), fxPx * 0.95f)
    }
}

private fun DrawScope.drawBattleScene(state: DigiPetUiState) {
    val b = state.battle
    val groundY = size.height * 0.75f
    val targetSpriteDim = minOf(size.width, size.height) * 0.50f
    val fxPx = (targetSpriteDim / 16f).coerceAtLeast(3.2f)

    // Player Digimon on right facing left
    val playerPose = when (b.phase) {
        BattlePhase.CLASH -> SpritePose.ATTACK
        BattlePhase.FINISHED -> if (b.playerWonBattle) SpritePose.HAPPY else SpritePose.SAD
        else -> if (state.animTick % 2 == 0) SpritePose.IDLE_1 else SpritePose.IDLE_2
    }
    val playerSprite = SpriteRegistry.getSpeciesSprite(state.species, playerPose)
    val playerPx = (targetSpriteDim / maxOf(playerSprite.width, playerSprite.height).toFloat()).coerceAtLeast(2.5f)
    val playerH = playerPx * playerSprite.height
    val playerOrigin = Offset(size.width * 0.60f, groundY - playerH)
    val playerHurtFlash = b.phase == BattlePhase.ROUND_RESULT && !b.playerWonRound && state.animTick % 2 == 0
    drawPixelSprite(
        sprite = playerSprite,
        topLeft = playerOrigin,
        pixelSize = playerPx,
        flipX = false,
        silhouetteColor = if (playerHurtFlash) Color(0xFFFF5252) else null
    )

    // Rival Digimon on left facing right
    val rivalSprite = SpriteRegistry.getRivalSprite(b.rival, attackPose = b.phase == BattlePhase.CLASH)
    val rivalPx = (targetSpriteDim / maxOf(rivalSprite.width, rivalSprite.height).toFloat()).coerceAtLeast(3f)
    val rivalW = rivalPx * rivalSprite.width
    val rivalH = rivalPx * rivalSprite.height
    val rivalOrigin = Offset(size.width * 0.10f, groundY - rivalH)
    val rivalHurtFlash = b.phase == BattlePhase.ROUND_RESULT && b.playerWonRound && state.animTick % 2 == 0
    drawPixelSprite(
        sprite = rivalSprite,
        topLeft = rivalOrigin,
        pixelSize = rivalPx,
        flipX = true,
        silhouetteColor = if (rivalHurtFlash) Color(0xFFFF5252) else null
    )

    // Projectiles clashing in the middle
    if (b.phase == BattlePhase.CLASH) {
        val midX = size.width * 0.45f
        val pFire = RivalsAndItemSprites.fireballSprite(Color(state.species.attackColorHex), big = b.playerWonRound)
        val rFire = RivalsAndItemSprites.fireballSprite(Color(b.rival.attackColorHex), big = !b.playerWonRound)

        val pStart = playerOrigin.x - fxPx * 2f
        val rStart = rivalOrigin.x + rivalW - fxPx * 2f

        val pEnd = if (b.playerWonRound) rivalOrigin.x + rivalW * 0.4f else midX
        val rEnd = if (b.playerWonRound) midX else playerOrigin.x + targetSpriteDim * 0.2f

        val pX = pStart + (pEnd - pStart) * b.clashProgress
        val rX = rStart + (rEnd - rStart) * b.clashProgress

        if (b.clashProgress < 0.65f || b.playerWonRound) {
            drawPixelSprite(pFire, Offset(pX, groundY - playerH * 0.62f), fxPx * 0.9f)
        }
        if (b.clashProgress < 0.65f || !b.playerWonRound) {
            drawPixelSprite(rFire, Offset(rX, groundY - rivalH * 0.62f), fxPx * 0.9f)
        }
    }
}

private fun DrawScope.drawLcdPixelGridOverlay() {
    val step = (size.width / 48f).coerceAtLeast(4f)
    val gridColor = Color(0x0D000000)
    var x = 0f
    while (x < size.width) {
        drawLine(gridColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
        x += step
    }
    var y = 0f
    while (y < size.height) {
        drawLine(gridColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
        y += step
    }
}

// ─────────────────────── RETRO LCD OVERLAYS ─────────────────────────

@Composable
private fun HomeHudOverlay(state: DigiPetUiState) {
    val pet = state.pet ?: return
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        // Top-left species & stage tag
        Row(
            modifier = Modifier
                .align(Alignment.TopStart)
                .background(Color(0x99101824), RoundedCornerShape(6.dp))
                .padding(horizontal = 6.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = state.species.displayName.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFFF8E1),
                maxLines = 1
            )
        }

        // Top-right mini vitals strip (Hunger & Strength hearts)
        if (state.species != DigimonSpecies.DIGITAMA) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .background(Color(0x99101824), RoundedCornerShape(6.dp))
                    .padding(horizontal = 6.dp, vertical = 3.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "H:${pet.hunger}/4",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (pet.hunger <= 1) Color(0xFFFF5252) else Color(0xFFFFB74D)
                )
                Text(
                    text = "F:${pet.strength}/4",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (pet.strength == 0) Color(0xFFFF5252) else Color(0xFF69F0AE)
                )
            }
        }

        // Bottom hint when Digitama, Evolution Ready, or Sad
        if (pet.pendingEvolution) {
            Text(
                text = if (state.species == DigimonSpecies.DIGITAMA) "¡LISTO PARA ECLOSIONAR!" else "¡EVOLUCIÓN LISTA!",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF1A140A),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .background(Color(0xEEFFD54F), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            )
        } else if (state.species == DigimonSpecies.DIGITAMA) {
            Text(
                text = "PULSA B PARA DAR CALOR",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFFF8E1),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .background(Color(0xAA101824), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            )
        } else if (com.example.engine.CareEvolutionEngine.isSad(pet)) {
            Text(
                text = "TRISTE • ¡NECESITA CUIDADO!",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFFE0E0),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .background(Color(0xCC5D2030), RoundedCornerShape(6.dp))
                    .padding(horizontal = 8.dp, vertical = 3.dp)
            )
        }
    }
}

@Composable
private fun StatsLcdOverlay(state: DigiPetUiState) {
    val pet = state.pet ?: return
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE8131D2B))
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = state.species.displayName.uppercase(),
                style = MaterialTheme.typography.titleSmall,
                color = Color(0xFFFFD54F)
            )
            Text(
                text = "${state.statsPage + 1}/3 [A/B]",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF90CAF9)
            )
        }

        when (state.statsPage) {
            0 -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatMeterRow("HAMBRE", pet.hunger, 4, Color(0xFFFF9800))
                    StatMeterRow("FUERZA", pet.strength, 4, Color(0xFF4CAF50))
                    StatMeterRow("ESFUERZO", pet.effort, 4, Color(0xFF29B6F6))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("EDAD: ${state.ageDays}D", style = MaterialTheme.typography.labelMedium, color = Color.White)
                        Text("PESO: ${pet.weight}G", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    }
                }
            }
            1 -> {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("ETAPA: ${state.species.stage.displayName.uppercase()}", style = MaterialTheme.typography.labelMedium, color = Color(0xFFFFCC80))
                    Text("PODER: ${state.effectivePower} DP", style = MaterialTheme.typography.labelMedium, color = Color(0xFF69F0AE))
                    Text("VICTORIAS: ${pet.battlesWon}/${pet.battlesTotal} (${state.winRate}%)", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    Text("ENTRENOS ETAPA: ${pet.trainingsStage}", style = MaterialTheme.typography.labelMedium, color = Color.White)
                    Text(
                        text = "FALLOS CUIDADO: ${pet.careMistakesStage}",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (pet.careMistakesStage <= 1) Color(0xFF69F0AE) else Color(0xFFFF8A80)
                    )
                }
            }
            else -> {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("PROGRESO EVOLUTIVO", style = MaterialTheme.typography.labelMedium, color = Color(0xFFFFD54F))
                    LinearProgressIndicator(
                        progress = { state.evolutionProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = Color(0xFFFFB74D),
                        trackColor = Color(0xFF28354A)
                    )
                    Text(
                        text = if (state.species.canEvolveFurther()) {
                            "${(state.evolutionProgress * 100).toInt()}% • ${state.species.evolutionHint}"
                        } else {
                            "¡Etapa Definitiva alcanzada!"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFD6E2F0),
                        maxLines = 4,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }

        Text(
            text = "C: VOLVER • A/B: SIGUIENTE",
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF7D92B0),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun StatMeterRow(label: String, filled: Int, max: Int, activeColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = Color.White)
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            for (i in 1..max) {
                Box(
                    modifier = Modifier
                        .size(width = 18.dp, height = 10.dp)
                        .background(
                            color = if (i <= filled) activeColor else Color(0xFF28354A),
                            shape = RoundedCornerShape(2.dp)
                        )
                )
            }
        }
    }
}

@Composable
private fun FeedMenuLcdOverlay(
    selected: FeedOption,
    onSelect: (FeedOption) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xE8131D2B))
            .padding(14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text("ELEGIR ALIMENTO", style = MaterialTheme.typography.titleSmall, color = Color(0xFFFFD54F))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            FeedOption.entries.forEach { option ->
                val active = option == selected
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (active) Color(0xFF2A3D58) else Color(0xFF1A2638))
                        .border(
                            width = if (active) 2.dp else 1.dp,
                            color = if (active) Color(0xFFFFD54F) else Color(0xFF314461),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable { onSelect(option) }
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = (if (active) "▶ " else "  ") + option.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (active) Color(0xFFFFF8E1) else Color(0xFFAEC0D6)
                    )
                    Text(
                        text = if (option == FeedOption.MEAT) "+1 HAMBRE" else "+1 FUERZA",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (option == FeedOption.MEAT) Color(0xFFFFAB40) else Color(0xFF69F0AE)
                    )
                }
            }
        }

        Text(
            text = "B: DAR ALIMENTO • C: VOLVER",
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF7D92B0),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun BattleSelectLcdOverlay(
    selectedIndex: Int,
    onSelect: (Int) -> Unit
) {
    val rival = RivalDigimon.entries[selectedIndex]
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xEB131D2B))
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("COLISEO DIGITAL", style = MaterialTheme.typography.titleSmall, color = Color(0xFFFF7043))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFF1E2D45), RoundedCornerShape(8.dp))
                    .border(1.dp, Color(0xFF3E567A), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(44.dp)) {
                    val sprite = SpriteRegistry.getRivalSprite(rival, false)
                    val px = size.width / maxOf(sprite.width, sprite.height).toFloat()
                    val spriteW = px * sprite.width
                    val spriteH = px * sprite.height
                    drawPixelSprite(
                        sprite = sprite,
                        topLeft = Offset((size.width - spriteW) / 2f, (size.height - spriteH) / 2f),
                        pixelSize = px
                    )
                }
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(rival.displayName.uppercase(), style = MaterialTheme.typography.titleSmall, color = Color.White)
                Text("${rival.stageLabel} • ${rival.power} DP", style = MaterialTheme.typography.labelSmall, color = Color(0xFFFFCC80))
                Text("★".repeat(rival.difficultyStars) + "☆".repeat(5 - rival.difficultyStars), style = MaterialTheme.typography.labelSmall, color = Color(0xFFFFD54F))
            }
        }

        // Quick rival selector dots
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            RivalDigimon.entries.forEachIndexed { idx, _ ->
                Box(
                    modifier = Modifier
                        .size(width = 22.dp, height = 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (idx == selectedIndex) Color(0xFFFFD54F) else Color(0xFF2B3D57))
                        .clickable { onSelect(idx) }
                )
            }
        }

        Text(
            text = "A: RIVAL • B: LUCHAR • C: SALIR",
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFF8FA7C7)
        )
    }
}

@Composable
private fun TrainingHudOverlay(state: DigiPetUiState) {
    val t = state.training
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        // Top banner
        Text(
            text = t.bannerText,
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFFFFF8E1),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .background(Color(0xBB101824), RoundedCornerShape(6.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        )

        // Bottom power gauge bar with critical golden zone
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color(0xCC101824), RoundedCornerShape(6.dp))
                .padding(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("PODER", style = MaterialTheme.typography.labelSmall, color = Color(0xFF90CAF9))
                Text("ACIERTOS: ${t.hits}/${t.totalRounds}", style = MaterialTheme.typography.labelSmall, color = Color(0xFFFFD54F))
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Color(0xFF243248))
            ) {
                // Critical zone marker (80%-100%)
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .fillMaxWidth(0.20f)
                        .height(12.dp)
                        .background(Color(0x55FFD54F))
                )
                // Active power bar
                val barColor = when {
                    t.gaugeValue >= 0.80f -> Color(0xFFFFD54F)
                    t.gaugeValue >= 0.48f -> Color(0xFF4CAF50)
                    else -> Color(0xFFFF7043)
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(t.gaugeValue.coerceIn(0.02f, 1f))
                        .height(12.dp)
                        .background(barColor)
                )
            }
        }
    }
}

@Composable
private fun BattleHudOverlay(state: DigiPetUiState) {
    val b = state.battle
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        // Top HP bars (Rival left, Player right)
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .background(Color(0xAA101824), RoundedCornerShape(6.dp))
                    .padding(horizontal = 6.dp, vertical = 3.dp)
            ) {
                Text(b.rival.displayName.uppercase(), style = MaterialTheme.typography.labelSmall, color = Color(0xFFFF8A80))
                Text("♥".repeat(b.rivalHp) + "♡".repeat(3 - b.rivalHp), fontSize = 11.sp, color = Color(0xFFFF5252))
            }
            Column(
                modifier = Modifier
                    .background(Color(0xAA101824), RoundedCornerShape(6.dp))
                    .padding(horizontal = 6.dp, vertical = 3.dp),
                horizontalAlignment = Alignment.End
            ) {
                Text(state.species.displayName.uppercase(), style = MaterialTheme.typography.labelSmall, color = Color(0xFF69F0AE))
                Text("♥".repeat(b.playerHp) + "♡".repeat(3 - b.playerHp), fontSize = 11.sp, color = Color(0xFF69F0AE))
            }
        }

        // Bottom banner & Charge meter
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(Color(0xCC101824), RoundedCornerShape(6.dp))
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = b.bannerText,
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFFFF8E1),
                maxLines = 1
            )
            if (b.phase == BattlePhase.CHARGING) {
                LinearProgressIndicator(
                    progress = { b.chargeLevel },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFFFFB74D),
                    trackColor = Color(0xFF243248)
                )
            } else if (b.phase == BattlePhase.FINISHED) {
                Text(
                    text = "PULSA B O TOCA PARA CONTINUAR",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFD54F)
                )
            }
        }
    }
}

@Composable
private fun EvolutionBannerOverlay(state: DigiPetUiState) {
    val anim = state.evolutionAnim ?: return
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text(
            text = if (anim.finished) {
                "¡${anim.toSpecies.displayName.uppercase()}!"
            } else if (anim.fromSpecies == DigimonSpecies.DIGITAMA) {
                "ECLOSIONANDO..."
            } else {
                "¡DIGIEVOLUCIÓN!"
            },
            style = MaterialTheme.typography.titleSmall,
            color = Color(0xFF1A140A),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .background(Color(0xEEFFD54F), RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
