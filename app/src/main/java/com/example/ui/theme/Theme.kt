package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ColorContainerOrange = androidx.compose.ui.graphics.Color(0xFF47250D)

private val DigiPetColorScheme = darkColorScheme(
    primary = RetroOrange,
    onPrimary = RoomDarkBg,
    primaryContainer = ColorContainerOrange,
    onPrimaryContainer = TextPrimaryLight,
    secondary = RetroAmber,
    onSecondary = RoomDarkBg,
    secondaryContainer = RoomDarkSurfaceVariant,
    onSecondaryContainer = TextPrimaryLight,
    tertiary = RetroEmerald,
    onTertiary = RoomDarkBg,
    background = RoomDarkBg,
    onBackground = TextPrimaryLight,
    surface = RoomDarkSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = RoomDarkSurfaceVariant,
    onSurfaceVariant = TextSecondaryLight,
    outline = RoomOutline,
    error = RetroCoral,
    onError = TextPrimaryLight
)

@Composable
fun DigiPetTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DigiPetColorScheme,
        typography = DigiPetTypography,
        content = content
    )
}
