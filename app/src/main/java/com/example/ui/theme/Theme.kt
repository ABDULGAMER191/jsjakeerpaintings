package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = ForestEmerald,
    onPrimary = Color.White,
    primaryContainer = ForestEmeraldContainer,
    onPrimaryContainer = OnForestEmeraldContainer,
    secondary = TerracottaClay,
    onSecondary = Color.White,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = OnTerracottaContainer,
    tertiary = BrassGold,
    onTertiary = Color.White,
    tertiaryContainer = BrassGoldContainer,
    onTertiaryContainer = OnBrassGoldContainer,
    background = AlabasterCanvas,
    onBackground = CharcoalInk,
    surface = AlabasterCanvas,
    onSurface = CharcoalInk,
    surfaceVariant = WarmLinenSurface,
    onSurfaceVariant = MutedUmber,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = WarmLinenSurface,
    surfaceContainer = SandCardSurface,
    surfaceContainerHigh = Color(0xFFE3DACB),
    outline = SandstoneOutline,
    outlineVariant = Color(0xFFE2D9CA)
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = Color(0xFF0A241A),
    primaryContainer = DarkSageContainer,
    onPrimaryContainer = Color(0xFFD4EFE2),
    secondary = DarkTerracotta,
    onSecondary = Color(0xFF3E1404),
    secondaryContainer = DarkTerracottaContainer,
    onSecondaryContainer = Color(0xFFFFDBD0),
    tertiary = DarkBrass,
    onTertiary = Color(0xFF312104),
    tertiaryContainer = DarkBrassContainer,
    onTertiaryContainer = Color(0xFFF6E6C2),
    background = DarkForestCanvas,
    onBackground = WarmCreamInk,
    surface = DarkForestCanvas,
    onSurface = WarmCreamInk,
    surfaceVariant = DarkForestSurface,
    onSurfaceVariant = MutedStone,
    surfaceContainerLowest = Color(0xFF0C100E),
    surfaceContainerLow = DarkForestSurface,
    surfaceContainer = DarkForestCard,
    surfaceContainerHigh = Color(0xFF2D3832),
    outline = Color(0xFF47534C),
    outlineVariant = Color(0xFF2E3832)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun JakeerPaintingsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
