package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Navy900,
    onPrimary = WashiWhite,
    primaryContainer = Navy100,
    onPrimaryContainer = Navy900,
    secondary = ToriiRed,
    onSecondary = WashiWhite,
    secondaryContainer = ToriiRedSoft,
    onSecondaryContainer = ToriiRedDark,
    tertiary = MatchaSuccess,
    onTertiary = WashiWhite,
    tertiaryContainer = MatchaSoft,
    onTertiaryContainer = MatchaSuccess,
    background = WashiCream,
    onBackground = InkPrimary,
    surface = WashiWhite,
    onSurface = InkPrimary,
    surfaceVariant = WashiSand,
    onSurfaceVariant = InkSecondary,
    outline = WashiBorder,
    outlineVariant = Navy50,
    error = ToriiRedDark,
    onError = WashiWhite
)

private val DarkColors = darkColorScheme(
    primary = DarkTextPrimary,
    onPrimary = Navy950,
    primaryContainer = Navy700,
    onPrimaryContainer = DarkTextPrimary,
    secondary = ToriiRedLight,
    onSecondary = Navy950,
    secondaryContainer = ToriiRedContainerDark,
    onSecondaryContainer = ToriiRedSoft,
    tertiary = MatchaSoft,
    onTertiary = MatchaSuccess,
    tertiaryContainer = MatchaDarkContainer,
    onTertiaryContainer = MatchaSoft,
    background = DarkBg,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkBorder,
    outlineVariant = Navy800,
    error = ToriiRedLight,
    onError = Navy950
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NihongoMasterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
