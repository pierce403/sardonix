package com.greenart7c3.nostrsigner.desktop.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.greenart7c3.nostrsigner.desktop.core.SettingsStore

val Shapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(0.dp),
)

val ButtonBorder = RoundedCornerShape(20.dp)

val primaryColor = Color(0xFFCC4250)
val primaryVariant = Color(0xFF9E2B39)
val secondaryColor = Color(0xFFE07A82)
val orange = Color(0xFFB83342)

private val obsidianBackground = Color(0xFF14111F)

private val DarkColorPalette = darkColorScheme(
    primary = primaryColor,
    onPrimary = Color.White,
    secondary = secondaryColor,
    onSecondary = Color(0xFF2B0910),
    tertiary = Color(0xFFD9917E),
    onTertiary = Color(0xFF2C120C),
    primaryContainer = Color(0xFF5C1925),
    onPrimaryContainer = Color(0xFFFFDAD9),
    secondaryContainer = Color(0xFF452333),
    onSecondaryContainer = Color(0xFFFFDAD9),
    background = obsidianBackground,
    onBackground = Color(0xFFF5EEF2),
    surface = Color(0xFF1C172B),
    onSurface = Color(0xFFF5EEF2),
    surfaceVariant = Color(0xFF28213A),
    onSurfaceVariant = Color(0xFFCBBEC9),
    surfaceContainerLowest = Color(0xFF0F0C18),
    surfaceContainerLow = Color(0xFF181425),
    surfaceContainer = Color(0xFF1F1A2F),
    surfaceContainerHigh = Color(0xFF27213B),
    surfaceContainerHighest = Color(0xFF322B4A),
    outline = Color(0xFF514663),
    outlineVariant = Color(0xFF362E47),
)

private val LightColorPalette = lightColorScheme(
    primary = orange,
    onPrimary = Color.White,
    secondary = primaryVariant,
    onSecondary = Color.White,
    tertiary = Color(0xFF8C4A3E),
    onTertiary = Color.White,
    primaryContainer = Color(0xFFF7CDD2),
    onPrimaryContainer = Color(0xFF420912),
    secondaryContainer = Color(0xFFF3D1D6),
    onSecondaryContainer = Color(0xFF3B0C14),
    background = Color(0xFFFFFBFA),
    onBackground = Color(0xFF1D1419),
    surface = Color(0xFFF8E3E6),
    onSurface = Color(0xFF1D1419),
    surfaceVariant = Color(0xFFF3E0E3),
    onSurfaceVariant = Color(0xFF57434A),
    surfaceContainerLow = Color(0xFFFCF0F2),
    surfaceContainer = Color(0xFFF8E3E6),
    surfaceContainerHigh = Color(0xFFF2D6DA),
    surfaceContainerHighest = Color(0xFFEBC8CD),
)

@Composable
fun NostrSignerTheme(content: @Composable () -> Unit) {
    val settings by SettingsStore.settings.collectAsState()
    val darkTheme = settings.darkTheme ?: isSystemInDarkTheme()
    val colors = if (darkTheme) DarkColorPalette else LightColorPalette

    MaterialTheme(
        colorScheme = colors,
        shapes = Shapes,
        content = content,
    )
}
