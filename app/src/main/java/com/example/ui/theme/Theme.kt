package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class KirithvikExtendedColors(
    val heroStart: Color,
    val heroEnd: Color,
    val heroOnSurface: Color,
    val heroMuted: Color,
    val signalPass: Color,
    val signalPassContainer: Color,
    val signalWarn: Color,
    val signalWarnContainer: Color,
    val signalRisk: Color,
    val signalRiskContainer: Color,
    val cardBorder: Color
)

val LocalKirithvikColors = staticCompositionLocalOf {
    KirithvikExtendedColors(
        heroStart = Slate900,
        heroEnd = Cobalt900,
        heroOnSurface = Color.White,
        heroMuted = Slate300,
        signalPass = Emerald600,
        signalPassContainer = Emerald100,
        signalWarn = Amber600,
        signalWarnContainer = Amber100,
        signalRisk = Rose600,
        signalRiskContainer = Rose100,
        cardBorder = Slate200
    )
}

private val LightColorScheme = lightColorScheme(
    primary = Cobalt700,
    onPrimary = Color.White,
    primaryContainer = Cobalt100,
    onPrimaryContainer = Slate900,
    secondary = Emerald600,
    onSecondary = Color.White,
    secondaryContainer = Emerald100,
    onSecondaryContainer = Emerald950,
    tertiary = Amber600,
    onTertiary = Color.White,
    tertiaryContainer = Amber100,
    onTertiaryContainer = Amber900,
    error = Rose600,
    onError = Color.White,
    errorContainer = Rose100,
    onErrorContainer = Rose900,
    background = Slate50,
    onBackground = Slate900,
    surface = Color.White,
    onSurface = Slate900,
    surfaceVariant = Slate100,
    onSurfaceVariant = Slate600,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Slate50,
    surfaceContainer = Slate100,
    surfaceContainerHigh = Slate200,
    outline = Slate300,
    outlineVariant = Slate200
)

private val DarkColorScheme = darkColorScheme(
    primary = Cobalt400,
    onPrimary = Slate900,
    primaryContainer = Cobalt900,
    onPrimaryContainer = Cobalt100,
    secondary = Emerald400,
    onSecondary = Emerald950,
    secondaryContainer = Emerald800,
    onSecondaryContainer = Emerald100,
    tertiary = Amber400,
    onTertiary = Amber900,
    tertiaryContainer = Amber900,
    onTertiaryContainer = Amber100,
    error = Rose400,
    onError = Rose900,
    errorContainer = Rose900,
    onErrorContainer = Rose100,
    background = Slate950,
    onBackground = Slate50,
    surface = Slate900,
    onSurface = Slate50,
    surfaceVariant = Slate800,
    onSurfaceVariant = Slate400,
    surfaceContainerLowest = Slate950,
    surfaceContainerLow = Color(0xFF131C31),
    surfaceContainer = Slate900,
    surfaceContainerHigh = Slate800,
    outline = Slate700,
    outlineVariant = Slate800
)

private val KirithvikShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KirithvikTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        KirithvikExtendedColors(
            heroStart = Slate950,
            heroEnd = Cobalt900,
            heroOnSurface = Color.White,
            heroMuted = Slate300,
            signalPass = Emerald400,
            signalPassContainer = Emerald800,
            signalWarn = Amber400,
            signalWarnContainer = Amber900,
            signalRisk = Rose400,
            signalRiskContainer = Rose900,
            cardBorder = Slate700
        )
    } else {
        KirithvikExtendedColors(
            heroStart = Slate900,
            heroEnd = Cobalt900,
            heroOnSurface = Color.White,
            heroMuted = Slate300,
            signalPass = Emerald600,
            signalPassContainer = Emerald100,
            signalWarn = Amber600,
            signalWarnContainer = Amber100,
            signalRisk = Rose600,
            signalRiskContainer = Rose100,
            cardBorder = Slate200
        )
    }

    CompositionLocalProvider(LocalKirithvikColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = KirithvikTypography,
            shapes = KirithvikShapes,
            content = content
        )
    }
}
