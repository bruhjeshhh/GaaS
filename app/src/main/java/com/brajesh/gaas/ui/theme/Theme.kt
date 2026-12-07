package com.brajesh.gaas.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.brajesh.gaas.data.ThemeMode

/**
 * Catppuccin palette tokens. All app colors are defined here (no hardcoded
 * colors in screens). Mocha is the dark theme, Latte is the light theme.
 * See https://catppuccin.com/palette
 */
private object CatppuccinMocha {
    val Base = Color(0xFF1E1E2E)
    val Mantle = Color(0xFF181825)
    val Crust = Color(0xFF11111B)
    val Surface0 = Color(0xFF313244)
    val Surface1 = Color(0xFF45475A)
    val Surface2 = Color(0xFF585B70)
    val Overlay0 = Color(0xFF6C7086)
    val Overlay1 = Color(0xFF7F849C)
    val Text = Color(0xFFCDD6F4)
    val Subtext0 = Color(0xFFA6ADC8)
    val Subtext1 = Color(0xFFBAC2DE)
    val Mauve = Color(0xFFCBA6F7)
    val Peach = Color(0xFFFAB387)
    val Red = Color(0xFFF38BA8)
    val Yellow = Color(0xFFF9E2AF)
    val Blue = Color(0xFF89B4FA)
    val Green = Color(0xFFA6E3A1)
    val Maroon = Color(0xFFEBA0AC)
}

private object CatppuccinLatte {
    val Base = Color(0xFFEFF1F5)
    val Mantle = Color(0xFFE6E9EF)
    val Crust = Color(0xFFDCE0E8)
    val Surface0 = Color(0xFFCCD0DA)
    val Surface1 = Color(0xFFBCC0CC)
    val Surface2 = Color(0xFFACB0BE)
    val Overlay0 = Color(0xFF9CA0B0)
    val Overlay1 = Color(0xFF8C8FA1)
    val Text = Color(0xFF4C4F69)
    val Subtext0 = Color(0xFF6C6F85)
    val Subtext1 = Color(0xFF5C5F77)
    val Mauve = Color(0xFF8839EF)
    val Peach = Color(0xFFFE640B)
    val Red = Color(0xFFD20F39)
    val Yellow = Color(0xFFDF8E1D)
    val Blue = Color(0xFF1E66F5)
    val Green = Color(0xFF40A02B)
    val Maroon = Color(0xFFE64553)
}

/** Semantic macro/status colors used by charts and progress UI. */
data class GaaSMacroColors(
    val calories: Color,
    val protein: Color,
    val carbs: Color,
    val fat: Color,
    val withinGoal: Color,
    val overGoal: Color
)

private val DarkMacroColors = GaaSMacroColors(
    calories = CatppuccinMocha.Peach,
    protein = CatppuccinMocha.Red,
    carbs = CatppuccinMocha.Yellow,
    fat = CatppuccinMocha.Blue,
    withinGoal = CatppuccinMocha.Green,
    overGoal = CatppuccinMocha.Maroon
)

private val LightMacroColors = GaaSMacroColors(
    calories = CatppuccinLatte.Peach,
    protein = CatppuccinLatte.Red,
    carbs = CatppuccinLatte.Yellow,
    fat = CatppuccinLatte.Blue,
    withinGoal = CatppuccinLatte.Green,
    overGoal = CatppuccinLatte.Maroon
)

val LocalGaaSMacroColors = staticCompositionLocalOf { DarkMacroColors }

/** Access semantic macro colors from the current theme. */
val MaterialTheme.macroColors: GaaSMacroColors
    @Composable get() = LocalGaaSMacroColors.current

private val LightColors = lightColorScheme(
    primary = CatppuccinLatte.Mauve,
    onPrimary = CatppuccinLatte.Base,
    primaryContainer = CatppuccinLatte.Surface1,
    onPrimaryContainer = CatppuccinLatte.Mauve,
    inversePrimary = CatppuccinMocha.Mauve,
    secondary = CatppuccinLatte.Blue,
    onSecondary = CatppuccinLatte.Base,
    secondaryContainer = CatppuccinLatte.Surface1,
    onSecondaryContainer = CatppuccinLatte.Blue,
    tertiary = CatppuccinLatte.Peach,
    onTertiary = CatppuccinLatte.Base,
    tertiaryContainer = CatppuccinLatte.Surface1,
    onTertiaryContainer = CatppuccinLatte.Peach,
    error = CatppuccinLatte.Maroon,
    onError = CatppuccinLatte.Base,
    errorContainer = Color(0xFFF2D5D9),
    onErrorContainer = CatppuccinLatte.Maroon,
    background = CatppuccinLatte.Base,
    onBackground = CatppuccinLatte.Text,
    surface = CatppuccinLatte.Surface0,
    onSurface = CatppuccinLatte.Text,
    surfaceVariant = CatppuccinLatte.Surface0,
    onSurfaceVariant = CatppuccinLatte.Subtext0,
    surfaceTint = CatppuccinLatte.Mauve,
    surfaceBright = CatppuccinLatte.Base,
    surfaceDim = CatppuccinLatte.Crust,
    surfaceContainerLowest = CatppuccinLatte.Base,
    surfaceContainerLow = CatppuccinLatte.Mantle,
    surfaceContainer = CatppuccinLatte.Surface0,
    surfaceContainerHigh = CatppuccinLatte.Surface1,
    surfaceContainerHighest = CatppuccinLatte.Surface2,
    inverseSurface = CatppuccinLatte.Text,
    inverseOnSurface = CatppuccinLatte.Base,
    outline = CatppuccinLatte.Overlay1,
    outlineVariant = CatppuccinLatte.Surface1,
    scrim = CatppuccinLatte.Crust
)

private val DarkColors = darkColorScheme(
    primary = CatppuccinMocha.Mauve,
    onPrimary = CatppuccinMocha.Base,
    primaryContainer = CatppuccinMocha.Surface1,
    onPrimaryContainer = CatppuccinMocha.Mauve,
    inversePrimary = CatppuccinLatte.Mauve,
    secondary = CatppuccinMocha.Blue,
    onSecondary = CatppuccinMocha.Base,
    secondaryContainer = CatppuccinMocha.Surface1,
    onSecondaryContainer = CatppuccinMocha.Blue,
    tertiary = CatppuccinMocha.Peach,
    onTertiary = CatppuccinMocha.Base,
    tertiaryContainer = CatppuccinMocha.Surface1,
    onTertiaryContainer = CatppuccinMocha.Peach,
    error = CatppuccinMocha.Maroon,
    onError = CatppuccinMocha.Base,
    errorContainer = Color(0xFF4A2A33),
    onErrorContainer = CatppuccinMocha.Maroon,
    background = CatppuccinMocha.Base,
    onBackground = CatppuccinMocha.Text,
    surface = CatppuccinMocha.Surface0,
    onSurface = CatppuccinMocha.Text,
    surfaceVariant = CatppuccinMocha.Surface0,
    onSurfaceVariant = CatppuccinMocha.Subtext0,
    surfaceTint = CatppuccinMocha.Mauve,
    surfaceBright = CatppuccinMocha.Surface2,
    surfaceDim = CatppuccinMocha.Crust,
    surfaceContainerLowest = CatppuccinMocha.Crust,
    surfaceContainerLow = CatppuccinMocha.Mantle,
    surfaceContainer = CatppuccinMocha.Surface0,
    surfaceContainerHigh = CatppuccinMocha.Surface1,
    surfaceContainerHighest = CatppuccinMocha.Surface2,
    inverseSurface = CatppuccinMocha.Text,
    inverseOnSurface = CatppuccinMocha.Base,
    outline = CatppuccinMocha.Overlay0,
    outlineVariant = CatppuccinMocha.Surface1,
    scrim = CatppuccinMocha.Crust
)

private val DisplaySerif = FontFamily.Serif

val GaaSTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.5).sp
    ),
    displayMedium = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 44.sp,
        lineHeight = 52.sp,
        letterSpacing = (-0.5).sp
    ),
    displaySmall = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 36.sp,
        lineHeight = 44.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),
    headlineMedium = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 28.sp,
        lineHeight = 36.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),
    titleLarge = TextStyle(
        fontFamily = DisplaySerif,
        fontWeight = FontWeight.Medium,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 22.sp,
        letterSpacing = 0.1.sp
    ),
    titleSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),
    bodySmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelLarge = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    ),
    labelMedium = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.6.sp
    )
)

val GaaSShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(12.dp),
    extraLarge = RoundedCornerShape(16.dp)
)

/**
 * Resolves the user's [ThemeMode] against the current system setting. Split
 * out so the activity can decide the window's status-bar icon contrast using
 * the exact same rule the UI is painted with.
 */
@Composable
fun ThemeMode.isDark(): Boolean = when (this) {
    ThemeMode.SYSTEM -> isSystemInDarkTheme()
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
}

/**
 * Hosts the app's [ColorScheme] and keeps the system bar icon contrast in step
 * with it. `enableEdgeToEdge()` only follows the *OS* dark setting, which is
 * wrong the moment the user pins Light or Dark here. Bar backgrounds are no
 * longer ours to set: on API 35+ the setters are deprecated no-ops because the
 * bars are always transparent, and the app's own background draws behind them.
 *
 * Dynamic color (Material You) is intentionally not used so the Catppuccin
 * palette remains consistent across devices.
 */
@Composable
fun GaaSTheme(themeMode: ThemeMode, content: @Composable () -> Unit) {
    val darkTheme = themeMode.isDark()
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val macroColors = if (darkTheme) DarkMacroColors else LightMacroColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            view.context.findActivity()?.let { activity ->
                WindowCompat.getInsetsController(activity.window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    CompositionLocalProvider(LocalGaaSMacroColors provides macroColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = GaaSTypography,
            shapes = GaaSShapes,
            content = content
        )
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
