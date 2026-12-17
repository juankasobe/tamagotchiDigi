package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SportsMma
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import kotlinx.coroutines.delay
import com.example.R
import com.example.data.CareLogEntity
import com.example.data.DigiDexEntity
import com.example.engine.CareEvolutionEngine
import com.example.model.DigimonSpecies
import com.example.sprites.SpritePose
import com.example.sprites.SpriteRegistry
import com.example.sprites.drawPixelSprite
import com.example.ui.theme.RetroAmber
import com.example.ui.theme.RetroCoral
import com.example.ui.theme.RetroEmerald
import com.example.ui.theme.RetroOrange
import com.example.ui.theme.RetroSky
import com.example.viewmodel.DigiPetUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DigiDexAndJournalPanel(
    state: DigiPetUiState,
    onTriggerEvolution: () -> Unit,
    onRequestNewEgg: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        stringResource(R.string.tab_digidex),
        stringResource(R.string.tab_evolution_guide),
        stringResource(R.string.tab_care_log)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surface)
    ) {
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = RetroAmber
        ) {
            tabs.forEachIndexed { idx, title ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    modifier = Modifier.testTag("panel_tab_$idx"),
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1
                        )
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> DigiDexGridContent(
                digiDex = state.digiDex,
                activeSpecies = state.species
            )
            1 -> EvolutionTrackerContent(
                state = state,
                onTriggerEvolution = onTriggerEvolution,
                onRequestNewEgg = onRequestNewEgg
            )
            else -> CareJournalContent(logs = state.careLogs)
        }
    }
}

@Composable
private fun DigiDexGridContent(
    digiDex: List<DigiDexEntity>,
    activeSpecies: DigimonSpecies
) {
    val unlockedMap = remember(digiDex) { digiDex.associateBy { it.speciesName } }
    val unlockedCount = unlockedMap.values.count { it.unlocked }
    var previewAllSprites by remember { mutableStateOf(true) }
    var inspectingSpecies by remember { mutableStateOf<DigimonSpecies?>(null) }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "ENCICLOPEDIA DIGIMON",
                    style = MaterialTheme.typography.titleSmall,
                    color = RetroAmber
                )
                Text(
                    text = "Desbloqueados: $unlockedCount / ${DigimonSpecies.entries.size} • Toca para ver",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            FilterChip(
                selected = previewAllSprites,
                onClick = { previewAllSprites = !previewAllSprites },
                modifier = Modifier.testTag("toggle_preview_all_sprites"),
                label = {
                    Text(
                        text = if (previewAllSprites) "Preview ON" else "Siluetas",
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = if (previewAllSprites) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF332914),
                    selectedLabelColor = RetroAmber,
                    selectedLeadingIconColor = RetroAmber
                )
            )
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(DigimonSpecies.entries, key = { it.name }) { species ->
                val entry = unlockedMap[species.name]
                val isUnlocked = entry?.unlocked == true
                val showFullSprite = isUnlocked || previewAllSprites
                val isCurrent = species == activeSpecies

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCurrent) Color(0xFF2B271F) else MaterialTheme.colorScheme.surfaceVariant
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .border(
                            width = if (isCurrent) 2.dp else 1.dp,
                            color = if (isCurrent) RetroAmber else MaterialTheme.colorScheme.outline,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { inspectingSpecies = species }
                        .testTag("digidex_card_${species.name.lowercase()}")
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(72.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color(0xFF1A2940), Color(0xFF132030))
                                    )
                                )
                                .border(1.dp, Color(0xFF2B3E59), RoundedCornerShape(10.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(60.dp)) {
                                val sprite = SpriteRegistry.getSpeciesSprite(species, SpritePose.IDLE_1)
                                val px = size.width / maxOf(sprite.width, sprite.height).toFloat()
                                drawPixelSprite(
                                    sprite = sprite,
                                    topLeft = Offset.Zero,
                                    pixelSize = px,
                                    silhouetteColor = if (showFullSprite) null else Color(0xFF2E3B52)
                                )
                            }
                        }

                        Text(
                            text = if (showFullSprite) species.displayName else "???",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (showFullSprite) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${species.stage.displayName} • ${species.attribute}",
                            style = MaterialTheme.typography.labelSmall,
                            color = RetroSky
                        )
                        Text(
                            text = if (isUnlocked) species.description else species.evolutionHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }

    inspectingSpecies?.let { species ->
        EvolutionSpritePreviewDialog(
            species = species,
            isUnlocked = unlockedMap[species.name]?.unlocked == true,
            onDismiss = { inspectingSpecies = null }
        )
    }
}

@Composable
private fun EvolutionSpritePreviewDialog(
    species: DigimonSpecies,
    isUnlocked: Boolean,
    onDismiss: () -> Unit
) {
    // 0=Vivo, 1=Feliz, 2=Comer, 3=Ataque, 4=Dormir, 5=Triste, 6=Enfermo
    var selectedPoseMode by remember(species) { mutableIntStateOf(0) }
    var animFrame by remember { mutableIntStateOf(0) }

    LaunchedEffect(species) {
        while (true) {
            delay(440L)
            animFrame = (animFrame + 1) % 6
        }
    }

    val activePose = when (selectedPoseMode) {
        0 -> if (animFrame % 2 == 0) SpritePose.IDLE_1 else SpritePose.IDLE_2
        1 -> if (animFrame % 2 == 0) SpritePose.HAPPY else SpritePose.IDLE_1
        2 -> if (animFrame % 2 == 0) SpritePose.EAT else SpritePose.IDLE_1
        3 -> if (animFrame % 2 == 0) SpritePose.ATTACK else SpritePose.IDLE_1
        4 -> SpritePose.SLEEP
        5 -> SpritePose.SAD
        else -> SpritePose.SICK
    }
    val isNightPreview = selectedPoseMode == 4

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 8.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(2.dp, RetroAmber, RoundedCornerShape(20.dp))
                .testTag("evolution_preview_dialog")
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = species.displayName.uppercase(),
                            style = MaterialTheme.typography.titleMedium,
                            color = RetroAmber
                        )
                        Text(
                            text = "${species.stage.displayName} • ${species.attribute} • ${species.basePower} DP",
                            style = MaterialTheme.typography.labelSmall,
                            color = RetroSky
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "Cerrar vista previa",
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                // Enlarged 24x24 Color LCD sprite preview stage with live emotion FX
                Box(
                    modifier = Modifier
                        .size(width = 220.dp, height = 176.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.verticalGradient(
                                if (isNightPreview) {
                                    listOf(Color(0xFF101935), Color(0xFF1E2D56), Color(0xFF1F4236))
                                } else {
                                    listOf(Color(0xFF8CD3FF), Color(0xFFCDEEFF), Color(0xFF70C468))
                                }
                            )
                        )
                        .border(3.dp, Color(0xFF1A2333), RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val sprite = SpriteRegistry.getSpeciesSprite(species, activePose)
                        val targetDim = minOf(size.width, size.height) * 0.72f
                        val spritePx = targetDim / maxOf(sprite.width, sprite.height).toFloat()
                        val spriteW = spritePx * sprite.width
                        val spriteH = spritePx * sprite.height
                        val fxPx = targetDim / 16f

                        val spriteX = if (selectedPoseMode == 2 || selectedPoseMode == 3) {
                            size.width * 0.58f - spriteW / 2f
                        } else {
                            (size.width - spriteW) / 2f
                        }
                        val bounceY = if (activePose == SpritePose.HAPPY) -fxPx * 1.1f else 0f
                        val spriteY = size.height * 0.86f - spriteH + bounceY

                        // Ground shadow
                        drawRect(
                            color = Color(0x44000000),
                            topLeft = Offset(spriteX + spriteW * 0.16f, size.height * 0.84f),
                            size = androidx.compose.ui.geometry.Size(spriteW * 0.68f, fxPx * 0.8f)
                        )

                        drawPixelSprite(
                            sprite = sprite,
                            topLeft = Offset(spriteX, spriteY),
                            pixelSize = spritePx
                        )

                        // Pose-specific ambient FX
                        when (selectedPoseMode) {
                            1 -> {
                                // Happy heart & golden sparkle
                                val fx = if (animFrame % 2 == 0) {
                                    com.example.sprites.RivalsAndItemSprites.happyHeart
                                } else {
                                    com.example.sprites.RivalsAndItemSprites.happySparkle
                                }
                                drawPixelSprite(
                                    sprite = fx,
                                    topLeft = Offset(spriteX + spriteW * 0.82f, spriteY - fxPx * 1.4f),
                                    pixelSize = fxPx * 0.65f
                                )
                            }
                            2 -> {
                                // Animated 3-bite meat in front of Digimon
                                val meat = when (animFrame % 3) {
                                    0 -> com.example.sprites.RivalsAndItemSprites.meatFull
                                    1 -> com.example.sprites.RivalsAndItemSprites.meatHalf
                                    else -> com.example.sprites.RivalsAndItemSprites.meatBone
                                }
                                drawPixelSprite(
                                    sprite = meat,
                                    topLeft = Offset(size.width * 0.10f, size.height * 0.80f - fxPx * 6.5f),
                                    pixelSize = fxPx * 0.78f
                                )
                            }
                            3 -> {
                                // Elemental attack fireball burst
                                val fb = com.example.sprites.RivalsAndItemSprites.fireballSprite(
                                    coreColor = Color(species.attackColorHex),
                                    big = animFrame % 2 == 0
                                )
                                val shiftX = if (animFrame % 2 == 0) 0f else -fxPx * 2.2f
                                drawPixelSprite(
                                    sprite = fb,
                                    topLeft = Offset(size.width * 0.12f + shiftX, size.height * 0.44f),
                                    pixelSize = fxPx * 0.85f
                                )
                            }
                            4 -> {
                                // Pixel moon + floating Zzz
                                val zU = fxPx * 0.55f
                                val zOff = (animFrame % 3) * zU
                                val zColor = Color(0xFF90CAF9)
                                val zx = spriteX + spriteW * 0.78f
                                val zy = spriteY - zOff
                                drawRect(zColor, Offset(zx, zy), androidx.compose.ui.geometry.Size(zU * 3f, zU))
                                drawRect(zColor, Offset(zx + zU * 2f, zy + zU), androidx.compose.ui.geometry.Size(zU, zU))
                                drawRect(zColor, Offset(zx + zU, zy + zU * 2f), androidx.compose.ui.geometry.Size(zU, zU))
                                drawRect(zColor, Offset(zx, zy + zU * 3f), androidx.compose.ui.geometry.Size(zU * 3f, zU))
                            }
                            5 -> {
                                // Sad animated rain cloud
                                val cloud = if (animFrame % 2 == 0) {
                                    com.example.sprites.RivalsAndItemSprites.sadCloudFrame1
                                } else {
                                    com.example.sprites.RivalsAndItemSprites.sadCloudFrame2
                                }
                                drawPixelSprite(
                                    sprite = cloud,
                                    topLeft = Offset(spriteX + spriteW * 0.74f, spriteY - fxPx * 2.2f),
                                    pixelSize = fxPx * 0.72f
                                )
                            }
                            6 -> {
                                // Sick floating skull
                                val bob = if (animFrame % 2 == 0) 0f else -fxPx * 0.8f
                                drawPixelSprite(
                                    sprite = com.example.sprites.RivalsAndItemSprites.skullSprite,
                                    topLeft = Offset(spriteX + spriteW * 0.78f, spriteY - fxPx * 2.2f + bob),
                                    pixelSize = fxPx * 0.70f
                                )
                            }
                        }
                    }
                }

                // 7-pose selector cleanly arranged in two balanced rows
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    val row1 = listOf(0 to "Vivo", 1 to "Feliz", 2 to "Comer", 3 to "Ataque")
                    val row2 = listOf(4 to "Dormir", 5 to "Triste", 6 to "Enfermo")

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        row1.forEach { (idx, label) ->
                            FilterChip(
                                selected = selectedPoseMode == idx,
                                onClick = { selectedPoseMode = idx },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preview_pose_$idx"),
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                }
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        row2.forEach { (idx, label) ->
                            FilterChip(
                                selected = selectedPoseMode == idx,
                                onClick = { selectedPoseMode = idx },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("preview_pose_$idx"),
                                label = {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelSmall,
                                        maxLines = 1
                                    )
                                }
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        text = "Ataque: ${species.signatureAttack}",
                        style = MaterialTheme.typography.labelMedium,
                        color = RetroOrange
                    )
                    Text(
                        text = species.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isUnlocked) "✓ Especie descubierta" else "Cómo evolucionar: ${species.evolutionHint}",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isUnlocked) RetroEmerald else RetroAmber
                    )
                }
            }
        }
    }
}

@Composable
private fun EvolutionTrackerContent(
    state: DigiPetUiState,
    onTriggerEvolution: () -> Unit,
    onRequestNewEgg: () -> Unit
) {
    val pet = state.pet ?: return
    val predictedNext = remember(pet) { CareEvolutionEngine.determineNextSpecies(pet) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("PROGRESO DE ETAPA", style = MaterialTheme.typography.titleSmall, color = RetroAmber)
                        Text(
                            text = "${(state.evolutionProgress * 100).toInt()}%",
                            style = MaterialTheme.typography.titleSmall,
                            color = RetroEmerald
                        )
                    }

                    LinearProgressIndicator(
                        progress = { state.evolutionProgress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = RetroOrange,
                        trackColor = Color(0xFF151C28)
                    )

                    Text(
                        text = if (state.species.canEvolveFurther()) {
                            "Con tus cuidados actuales, tu siguiente forma proyectada se acerca a una ruta de etapa ${predictedNext.stage.displayName}."
                        } else {
                            "¡Alcanzaste la cúspide evolutiva con ${state.species.displayName}!"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (pet.pendingEvolution && state.species.canEvolveFurther()) {
                        Button(
                            onClick = onTriggerEvolution,
                            colors = ButtonDefaults.buttonColors(containerColor = RetroAmber, contentColor = Color(0xFF1A140A)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(stringResource(R.string.action_evolve_now), style = MaterialTheme.typography.titleSmall)
                        }
                    }
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("FACTORES DIARIOS DE EVOLUCIÓN", style = MaterialTheme.typography.titleSmall, color = RetroSky)
                    MetricRow("Fallos de cuidado (etapa)", "${pet.careMistakesStage}", if (pet.careMistakesStage <= 1) RetroEmerald else RetroCoral)
                    MetricRow("Entrenamientos (etapa)", "${pet.trainingsStage}", RetroAmber)
                    MetricRow("Victorias Coliseo", "${pet.battlesWon}/${pet.battlesTotal} (${state.winRate}%)", RetroEmerald)
                    MetricRow("Poder de Combate", "${state.effectivePower} DP", RetroOrange)
                    MetricRow("Desechos en pantalla", "${pet.poopCount}", if (pet.poopCount == 0) RetroEmerald else RetroCoral)
                }
            }
        }

        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("RUTAS DESDE AGUMON", style = MaterialTheme.typography.titleSmall, color = RetroAmber)
                    Text("• Greymon: 0-1 fallos, 3+ entrenos y ≥60% victorias.", style = MaterialTheme.typography.bodySmall)
                    Text("• Tyranomon: cuidados equilibrados y 1-3 fallos.", style = MaterialTheme.typography.bodySmall)
                    Text("• Meramon: 4+ entrenamientos con 2-3 fallos.", style = MaterialTheme.typography.bodySmall)
                    Text("• Devimon: 2+ batallas con 3+ fallos de cuidado.", style = MaterialTheme.typography.bodySmall)
                    Text("• Numemon: 4+ fallos o desechos acumulados (¡evoluciona a Monzaemon si lo redimes!).", style = MaterialTheme.typography.bodySmall)
                    Text("• MetalGreymon: desde Greymon/Tyranomon con ≤2 fallos, 4+ entrenos y ≥70% victorias.", style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        item {
            OutlinedButton(
                onClick = onRequestNewEgg,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("new_egg_btn")
            ) {
                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(stringResource(R.string.action_new_egg), style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun MetricRow(label: String, value: String, valueColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.labelMedium, color = valueColor)
    }
}

@Composable
private fun CareJournalContent(logs: List<CareLogEntity>) {
    if (logs.isEmpty()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.History,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(44.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.empty_care_log),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    val timeFmt = remember { SimpleDateFormat("HH:mm • dd/MM", Locale.getDefault()) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(logs, key = { it.id }) { item ->
            val (icon, tint) = when (item.category) {
                "FEED" -> Icons.Rounded.Restaurant to RetroOrange
                "TRAIN" -> Icons.Rounded.FitnessCenter to RetroAmber
                "BATTLE" -> Icons.Rounded.SportsMma to RetroCoral
                "CLEAN" -> Icons.Rounded.CleaningServices to RetroSky
                "HEAL" -> Icons.Rounded.LocalHospital to RetroEmerald
                "SLEEP" -> Icons.Rounded.Bedtime to Color(0xFF90CAF9)
                "MISTAKE" -> Icons.Rounded.Warning to RetroCoral
                else -> Icons.Rounded.AutoAwesome to RetroAmber
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = tint,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(20.dp)
                    )
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(item.title, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface)
                            Text(
                                text = timeFmt.format(Date(item.timestampEpochMs)),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(
                            text = item.detail,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
