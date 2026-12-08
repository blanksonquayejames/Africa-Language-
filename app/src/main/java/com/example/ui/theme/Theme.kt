package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = OnTerracotta,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = SavannaGold,
    onSecondary = OnSavannaGold,
    secondaryContainer = SavannaGoldContainer,
    onSecondaryContainer = OnSavannaGoldContainer,
    tertiary = KenteEmerald,
    onTertiary = OnKenteEmerald,
    tertiaryContainer = KenteEmeraldContainer,
    onTertiaryContainer = OnKenteEmeraldContainer,
    background = WarmSandBackground,
    onBackground = OnWarmSand,
    surface = WarmSurface,
    onSurface = OnWarmSand,
    surfaceContainerLow = WarmSurfaceContainer,
    surfaceContainer = WarmSurfaceContainer,
    surfaceContainerHigh = WarmSurfaceContainerHigh,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = OnWarmSurfaceVariant,
    outline = WarmOutline,
    outlineVariant = WarmOutlineVariant,
    error = ErrorCrimson
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkTerracotta,
    onPrimary = DarkOnTerracotta,
    primaryContainer = DarkTerracottaContainer,
    onPrimaryContainer = DarkOnTerracottaContainer,
    secondary = DarkSavannaGold,
    onSecondary = DarkOnSavannaGold,
    secondaryContainer = DarkSavannaGoldContainer,
    onSecondaryContainer = DarkOnSavannaGoldContainer,
    tertiary = DarkKenteEmerald,
    onTertiary = DarkOnKenteEmerald,
    tertiaryContainer = DarkKenteEmeraldContainer,
    onTertiaryContainer = DarkOnKenteEmeraldContainer,
    background = AcaciaBackground,
    onBackground = OnAcacia,
    surface = AcaciaSurface,
    onSurface = OnAcacia,
    surfaceContainerLow = AcaciaSurfaceContainer,
    surfaceContainer = AcaciaSurfaceContainer,
    surfaceContainerHigh = AcaciaSurfaceContainerHigh,
    surfaceVariant = AcaciaSurfaceVariant,
    onSurfaceVariant = OnAcaciaSurfaceVariant,
    outline = AcaciaOutline,
    outlineVariant = AcaciaOutlineVariant,
    error = DarkErrorCrimson
)

val AfriLingoShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun AfriLingoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AfriLingoTypography,
        shapes = AfriLingoShapes,
        content = content
    )
}
