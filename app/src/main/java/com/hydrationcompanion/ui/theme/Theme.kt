package com.hydrationcompanion.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = WaterBlueDark,
    onPrimary = SurfaceWhite,
    primaryContainer = WaterBlueLight,
    onPrimaryContainer = TextPrimary,
    secondary = WaterBlue,
    onSecondary = SurfaceWhite,
    secondaryContainer = CardSurface,
    onSecondaryContainer = TextPrimary,
    background = SoftBackground,
    onBackground = TextPrimary,
    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = CardSurface,
    onSurfaceVariant = TextSecondary,
    outline = ProgressTrack
)

@Composable
fun HydrationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content
    )
}
