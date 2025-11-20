package com.example.birdwatching.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = MutedTeal,
    onPrimary = LightText,
    primaryContainer = MutedTealDark,
    onPrimaryContainer = LightText,

    secondary = LavenderGrey,
    onSecondary = LightText,
    secondaryContainer = LavenderGreyDark,
    onSecondaryContainer = LightText,

    tertiary = WisteriaBlue,
    onTertiary = DarkText,
    tertiaryContainer = WisteriaBlueDark,
    onTertiaryContainer = LightText,

    background = LimeCream,
    onBackground = DarkText,

    surface = FrostedMint,
    onSurface = DarkText,
    surfaceVariant = FrostedMint,
    onSurfaceVariant = DarkText,

    error = Color(0xFFB00020),
    onError = LightText,

    outline = MutedTeal,
    outlineVariant = WisteriaBlue
)

private val DarkColorScheme = darkColorScheme(
    primary = MutedTeal,
    onPrimary = DarkText,
    primaryContainer = MutedTealDark,
    onPrimaryContainer = LightText,

    secondary = LavenderGrey,
    onSecondary = DarkText,

    tertiary = WisteriaBlue,
    onTertiary = DarkText,

    background = DarkText,
    onBackground = FrostedMint,
    surface = MutedTealDark,
    onSurface = FrostedMint
)

@Composable
fun BirdWatchingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}