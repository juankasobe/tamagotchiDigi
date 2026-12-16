package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.LocalHospital
import androidx.compose.material.icons.rounded.MonitorHeart
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.SportsMma
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.DigimonSpecies
import com.example.model.LcdIcon
import com.example.ui.theme.LcdAlertRed
import com.example.ui.theme.LcdBezelDark
import com.example.ui.theme.LcdBezelInner
import com.example.ui.theme.LcdIconActive
import com.example.ui.theme.LcdIconBarBg
import com.example.ui.theme.LcdIconInactive
import com.example.viewmodel.DigiPetUiState
import com.example.viewmodel.FeedOption

@Composable
fun VPetDeviceShell(
    state: DigiPetUiState,
    onButtonA: () -> Unit,
    onButtonB: () -> Unit,
    onButtonC: () -> Unit,
    onIconTapped: (LcdIcon) -> Unit,
    onCanvasTap: () -> Unit,
    onSelectFeedOption: (FeedOption) -> Unit,
    onSelectRival: (Int) -> Unit,
    onTriggerEvolution: () -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = state.shellTheme
    val primaryColor = Color(theme.primaryHex)
    val darkColor = Color(theme.darkHex)
    val highlightColor = Color(theme.highlightHex)
    val accentColor = Color(theme.accentHex)
    val buttonColor = Color(theme.buttonHex)
    val buttonBorder = Color(theme.buttonBorderHex)

    val outerShape = RoundedCornerShape(30.dp)

    Column(
        modifier = modifier
            .widthIn(max = 420.dp)
            .fillMaxWidth()
            .shadow(18.dp, outerShape, ambientColor = Color.Black, spotColor = Color.Black)
            .clip(outerShape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(highlightColor, primaryColor, darkColor)
                )
            )
            .drawBehind {
                // Classic Digimon V-Pet subtle brick-cage embossed texture
                val brickH = 22.dp.toPx()
                val brickW = 44.dp.toPx()
                val lineColor = Color(0x1C000000)
                val highlightLine = Color(0x14FFFFFF)
                var row = 0
                var y = 0f
                while (y < size.height) {
                    drawLine(lineColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 2f)
                    drawLine(highlightLine, Offset(0f, y + 2f), Offset(size.width, y + 2f), strokeWidth = 1f)
                    val offset = if (row % 2 == 0) 0f else brickW / 2f
                    var x = offset
                    while (x < size.width) {
                        drawLine(lineColor, Offset(x, y), Offset(x, y + brickH), strokeWidth = 2f)
                        x += brickW
                    }
                    y += brickH
                    row++
                }
            }
            .border(3.dp, darkColor, outerShape)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top hardware nameplate & attention LED
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Attention LED indicator
                val ledColor = when {
                    state.pet?.pendingEvolution == true -> Color(0xFFFFD54F)
                    state.needsAttention -> LcdAlertRed
                    else -> Color(0xFF42C974)
                }
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(ledColor)
                        .border(1.5.dp, Color(0x66000000), CircleShape)
                )
                Text(
                    text = stringResource(R.string.device_subtitle),
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor
                )
            }
            Text(
                text = "VER.1",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xCCFFFFFF)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Glossy Dark LCD Bezel housing top icons, color screen, and bottom icons
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(LcdBezelDark)
                .border(2.5.dp, LcdBezelInner, RoundedCornerShape(18.dp))
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Top 4 LCD action icons
            LcdIconRow(
                icons = LcdIcon.topRow,
                selectedIcon = state.selectedIcon,
                alertEvolution = false,
                alertSick = false,
                onIconTapped = onIconTapped
            )

            // Main crisp Color LCD Canvas screen
            LcdScreenViewport(
                state = state,
                onCanvasTap = onCanvasTap,
                onSelectFeedOption = onSelectFeedOption,
                onSelectRival = onSelectRival
            )

            // Bottom 4 LCD action icons
            LcdIconRow(
                icons = LcdIcon.bottomRow,
                selectedIcon = state.selectedIcon,
                alertEvolution = state.pet?.pendingEvolution == true,
                alertSick = state.pet?.isSick == true,
                onIconTapped = onIconTapped
            )
        }

        // Prominent Evolution / Hatch Call-to-Action when ready
        AnimatedVisibility(visible = state.pet?.pendingEvolution == true) {
            Button(
                onClick = onTriggerEvolution,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD54F),
                    contentColor = Color(0xFF1A140A)
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(top = 12.dp)
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("evolve_now_btn")
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = if (state.species == DigimonSpecies.DIGITAMA) {
                        "¡ECLOSIONAR DIGITAMA!"
                    } else {
                        "¡DIGIEVOLUCIONAR AHORA!"
                    },
                    style = MaterialTheme.typography.titleSmall
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Classic 3-button tactile hardware cluster (A / B / C)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            VPetHardwareButton(
                letter = "A",
                hint = stringResource(R.string.btn_a_hint),
                contentDesc = stringResource(R.string.cd_button_a),
                buttonColor = buttonColor,
                borderColor = buttonBorder,
                testTagName = "btn_a",
                onClick = onButtonA
            )
            VPetHardwareButton(
                letter = "B",
                hint = stringResource(R.string.btn_b_hint),
                contentDesc = stringResource(R.string.cd_button_b),
                buttonColor = buttonColor,
                borderColor = buttonBorder,
                testTagName = "btn_b",
                isPrimaryCenter = true,
                onClick = onButtonB
            )
            VPetHardwareButton(
                letter = "C",
                hint = stringResource(R.string.btn_c_hint),
                contentDesc = stringResource(R.string.cd_button_c),
                buttonColor = buttonColor,
                borderColor = buttonBorder,
                testTagName = "btn_c",
                onClick = onButtonC
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
    }
}

@Composable
private fun LcdIconRow(
    icons: List<LcdIcon>,
    selectedIcon: LcdIcon,
    alertEvolution: Boolean,
    alertSick: Boolean,
    onIconTapped: (LcdIcon) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(LcdIconBarBg)
            .padding(horizontal = 4.dp, vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        icons.forEach { icon ->
            val isSelected = icon == selectedIcon
            val isAlert = (icon == LcdIcon.EVOLUTION && alertEvolution) || (icon == LcdIcon.MEDICINE && alertSick)
            val tint = when {
                isAlert -> LcdAlertRed
                isSelected -> LcdIconActive
                else -> LcdIconInactive
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (isSelected) Color(0xFF283852) else Color.Transparent)
                    .clickable { onIconTapped(icon) }
                    .testTag("icon_${icon.name.lowercase()}")
                    .semantics { contentDescription = icon.shortLabel },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = vectorForLcdIcon(icon),
                    contentDescription = icon.shortLabel,
                    tint = tint,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = icon.shortLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = tint,
                    maxLines = 1,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

private fun vectorForLcdIcon(icon: LcdIcon): ImageVector = when (icon) {
    LcdIcon.STATUS -> Icons.Rounded.MonitorHeart
    LcdIcon.FEED -> Icons.Rounded.Restaurant
    LcdIcon.TRAIN -> Icons.Rounded.FitnessCenter
    LcdIcon.BATTLE -> Icons.Rounded.SportsMma
    LcdIcon.CLEAN -> Icons.Rounded.CleaningServices
    LcdIcon.LIGHTS -> Icons.Rounded.Bedtime
    LcdIcon.MEDICINE -> Icons.Rounded.LocalHospital
    LcdIcon.EVOLUTION -> Icons.Rounded.AutoAwesome
}

@Composable
private fun VPetHardwareButton(
    letter: String,
    hint: String,
    contentDesc: String,
    buttonColor: Color,
    borderColor: Color,
    testTagName: String,
    isPrimaryCenter: Boolean = false,
    onClick: () -> Unit
) {
    val haptics = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.91f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 500f),
        label = "vpet_btn_scale"
    )
    val diameter = if (isPrimaryCenter) 64.dp else 56.dp

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .scale(scale)
                .size(diameter)
                .shadow(if (isPressed) 2.dp else 8.dp, CircleShape)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Color(0xFFFFF4C2), buttonColor, borderColor),
                        center = Offset(28f, 22f),
                        radius = 120f
                    )
                )
                .border(2.5.dp, Color(0x88362506), CircleShape)
                .testTag(testTagName)
                .semantics { contentDescription = contentDesc }
                .clickable(
                    interactionSource = interactionSource,
                    indication = null
                ) {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = letter,
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF2E2006)
            )
        }
        Text(
            text = hint,
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xDDFFF8E1)
        )
    }
}
