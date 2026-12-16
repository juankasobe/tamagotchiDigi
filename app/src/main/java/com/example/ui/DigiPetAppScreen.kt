package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ui.components.DigiDexAndJournalPanel
import com.example.ui.components.VPetDeviceShell
import com.example.ui.theme.RetroAmber
import com.example.ui.theme.RetroEmerald
import com.example.ui.theme.RoomDarkBg
import com.example.ui.theme.RoomDarkSurface
import com.example.viewmodel.DigiPetUiState
import com.example.viewmodel.DigiPetViewModel
import com.example.viewmodel.LcdScreenMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DigiPetAppScreen(viewModel: DigiPetViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Handle system back cleanly when inside LCD submenus or DigiDex sheet
    BackHandler(enabled = state.showDigiDexSheet || state.screenMode != LcdScreenMode.HOME) {
        if (state.showDigiDexSheet) {
            viewModel.setDigiDexSheetVisible(false)
        } else {
            viewModel.onButtonC()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF1F2636), RoomDarkBg),
                    radius = 1200f
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isExpanded = maxWidth >= 700.dp

            if (isExpanded) {
                // Tablet / Foldable canonical two-pane layout
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        TopUtilityHeader(
                            state = state,
                            showDigiDexButton = false,
                            onToggleSound = viewModel::toggleSound,
                            onCycleShell = viewModel::cycleShellTheme,
                            onPinWidget = viewModel::requestPinHomeWidget,
                            onOpenDigiDex = { viewModel.setDigiDexSheetVisible(true) }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        VPetConsoleWithHandlers(state = state, viewModel = viewModel)
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(22.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(22.dp))
                    ) {
                        DigiDexAndJournalPanel(
                            state = state,
                            onTriggerEvolution = viewModel::triggerEvolutionSequence,
                            onRequestNewEgg = { viewModel.requestNewEggDialog(true) }
                        )
                    }
                }
            } else {
                // Vertical handheld mobile-first layout
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    TopUtilityHeader(
                        state = state,
                        showDigiDexButton = true,
                        onToggleSound = viewModel::toggleSound,
                        onCycleShell = viewModel::cycleShellTheme,
                        onPinWidget = viewModel::requestPinHomeWidget,
                        onOpenDigiDex = { viewModel.setDigiDexSheetVisible(true) }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    VPetConsoleWithHandlers(state = state, viewModel = viewModel)

                    Spacer(modifier = Modifier.height(14.dp))

                    CompactQuickInfoFooter(state = state)

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }

        // Non-intrusive retro notification pill
        AnimatedVisibility(
            visible = state.toastMessage != null,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 62.dp, start = 20.dp, end = 20.dp)
        ) {
            state.toastMessage?.let { msg ->
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xEE1A2333))
                        .border(1.5.dp, RetroAmber, RoundedCornerShape(12.dp))
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = msg,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFFFF8E1),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // DigiDex, Evolution Guide & Care Journal Bottom Sheet (mobile)
        if (state.showDigiDexSheet) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { viewModel.setDigiDexSheetVisible(false) },
                sheetState = sheetState,
                containerColor = RoomDarkSurface
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(520.dp)
                ) {
                    DigiDexAndJournalPanel(
                        state = state,
                        onTriggerEvolution = viewModel::triggerEvolutionSequence,
                        onRequestNewEgg = { viewModel.requestNewEggDialog(true) }
                    )
                }
            }
        }

        // Confirm reset to new Digitama dialog
        if (state.showResetConfirmDialog) {
            AlertDialog(
                onDismissRequest = { viewModel.requestNewEggDialog(false) },
                title = {
                    Text(
                        text = stringResource(R.string.confirm_reset_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                },
                text = {
                    Text(
                        text = stringResource(R.string.confirm_reset_body),
                        style = MaterialTheme.typography.bodyMedium
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = viewModel::confirmNewEgg,
                        modifier = Modifier.testTag("confirm_new_egg_btn")
                    ) {
                        Text(stringResource(R.string.action_confirm), color = RetroAmber)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { viewModel.requestNewEggDialog(false) }) {
                        Text(stringResource(R.string.action_cancel))
                    }
                }
            )
        }
    }
}

@Composable
private fun VPetConsoleWithHandlers(
    state: DigiPetUiState,
    viewModel: DigiPetViewModel
) {
    VPetDeviceShell(
        state = state,
        onButtonA = viewModel::onButtonA,
        onButtonB = viewModel::onButtonB,
        onButtonC = viewModel::onButtonC,
        onIconTapped = viewModel::onIconTapped,
        onCanvasTap = {
            when (state.screenMode) {
                LcdScreenMode.TRAINING_GAME -> viewModel.onTrainingAction()
                LcdScreenMode.BATTLE_GAME -> viewModel.onBattleChargeTap()
                LcdScreenMode.HOME -> viewModel.onButtonC()
                else -> Unit
            }
        },
        onSelectFeedOption = viewModel::selectFeedOption,
        onSelectRival = viewModel::selectRivalIndex,
        onTriggerEvolution = viewModel::triggerEvolutionSequence
    )
}

@Composable
private fun TopUtilityHeader(
    state: DigiPetUiState,
    showDigiDexButton: Boolean,
    onToggleSound: () -> Unit,
    onCycleShell: () -> Unit,
    onPinWidget: () -> Unit,
    onOpenDigiDex: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineSmall,
                color = RetroAmber
            )
            Text(
                text = "${state.species.displayName} • ${state.species.stage.displayName}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onPinWidget,
                modifier = Modifier.testTag("pin_widget_btn")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Widgets,
                    contentDescription = stringResource(R.string.cd_pin_widget),
                    tint = Color(0xFF59C3FF),
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(
                onClick = onToggleSound,
                modifier = Modifier.testTag("sound_toggle_btn")
            ) {
                Icon(
                    imageVector = if (state.pet?.soundEnabled != false) {
                        Icons.AutoMirrored.Rounded.VolumeUp
                    } else {
                        Icons.AutoMirrored.Rounded.VolumeOff
                    },
                    contentDescription = stringResource(R.string.cd_sound_toggle),
                    tint = if (state.pet?.soundEnabled != false) RetroEmerald else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(
                onClick = onCycleShell,
                modifier = Modifier.testTag("shell_theme_btn")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Palette,
                    contentDescription = stringResource(R.string.cd_shell_theme),
                    tint = Color(state.shellTheme.highlightHex),
                    modifier = Modifier.size(22.dp)
                )
            }

            if (showDigiDexButton) {
                IconButton(
                    onClick = onOpenDigiDex,
                    modifier = Modifier.testTag("digidex_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.MenuBook,
                        contentDescription = stringResource(R.string.cd_open_digidex),
                        tint = RetroAmber,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun CompactQuickInfoFooter(state: DigiPetUiState) {
    val pet = state.pet ?: return
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(RoomDarkSurface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        FooterStat("PODER", "${state.effectivePower} DP", RetroAmber)
        FooterStat("ENTRENOS", "${pet.trainingsStage}", RetroEmerald)
        FooterStat("VICTORIAS", "${state.winRate}%", Color(0xFF59C3FF))
        FooterStat("EVOL.", "${(state.evolutionProgress * 100).toInt()}%", Color(0xFFFF8A65))
    }
}

@Composable
private fun FooterStat(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.height(2.dp))
        Text(value, style = MaterialTheme.typography.labelMedium, color = color)
    }
}
