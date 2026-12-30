package com.greenart7c3.nostrsigner.ui.theme

import android.app.Activity
import android.os.Build
import android.view.Window
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.graphics.toColorInt
import androidx.core.view.WindowCompat
import com.greenart7c3.nostrsigner.Amber
import com.greenart7c3.nostrsigner.AmberLog
import com.greenart7c3.nostrsigner.models.ThemeMode

val Shapes =
    Shapes(
        small = RoundedCornerShape(4.dp),
        medium = RoundedCornerShape(4.dp),
        large = RoundedCornerShape(0.dp),
    )

val Size35dp = 35.dp

val ButtonBorder = RoundedCornerShape(20.dp)
val Size20Modifier = Modifier.size(20.dp)

val primaryColor = Color(0xFFB83342)
val primaryVariant = Color(0xFF9E2B39)
val secondaryColor = Color(0xFFE07A82)
val orange = Color(0xFF8F2433)
val connectedColorLight = Color(0xFF1B5E20)
val connectedColorDark = Color(0xFF81C784)

private val obsidianBackground = Color(0xFF14111F)
private val darkPrimary = Color(0xFFCC4250)

private val DarkColorPalette =
    darkColorScheme(
        primary = darkPrimary,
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

private val amoledOutline = Color(0xFF3D344A)

private val AmoledColorPalette =
    DarkColorPalette.copy(
        background = Color.Black,
        surface = Color.Black,
        surfaceVariant = Color.Black,
        surfaceTint = Color.Transparent,
        surfaceDim = Color.Black,
        surfaceBright = Color.Black,
        surfaceContainerLowest = Color.Black,
        surfaceContainerLow = Color.Black,
        surfaceContainer = Color.Black,
        surfaceContainerHigh = Color.Black,
        surfaceContainerHighest = Color.Black,
        outlineVariant = amoledOutline,
    )

private val LightColorPalette =
    lightColorScheme(
        primary = primaryColor,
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

private val LocalDarkTheme = staticCompositionLocalOf { false }
private val LocalAmoledTheme = staticCompositionLocalOf { false }

@Composable
@ReadOnlyComposable
fun isAmberDarkTheme(): Boolean = LocalDarkTheme.current

@Composable
@ReadOnlyComposable
fun amoledBorder(): BorderStroke? = if (LocalAmoledTheme.current) BorderStroke(1.dp, amoledOutline) else null

fun Modifier.outlineIfAny(border: BorderStroke?, shape: Shape): Modifier = if (border == null) this else this.border(border, shape)

@Composable
fun NostrSignerTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK, ThemeMode.AMOLED -> true
    }
    val amoled = themeMode == ThemeMode.AMOLED
    val colors = when {
        amoled -> AmoledColorPalette
        darkTheme -> DarkColorPalette
        else -> LightColorPalette
    }
    val typography = if (darkTheme) TypographyDark else Typography

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalAmoledTheme provides amoled,
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = typography,
            shapes = Shapes,
            content = content,
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val insetsController = WindowCompat.getInsetsController(window, view)
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.VANILLA_ICE_CREAM) {
                applyLegacySystemBarColors(window, colors, darkTheme)
            }
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }
}

@Suppress("DEPRECATION")
private fun applyLegacySystemBarColors(window: Window, colors: ColorScheme, darkTheme: Boolean) {
    window.statusBarColor = (if (darkTheme) colors.background else colors.surface).toArgb()
    window.navigationBarColor = colors.surface.toArgb()
}

fun Color.Companion.fromHex(colorString: String) = try {
    Color("#$colorString".toColorInt())
} catch (e: Exception) {
    AmberLog.e(Amber.TAG, "Failed to parse color: $colorString", e)
    Unspecified
}
