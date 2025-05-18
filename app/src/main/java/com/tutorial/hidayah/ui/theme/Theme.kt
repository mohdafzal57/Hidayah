package com.tutorial.hidayah.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = PrimaryDarkColor,
    onPrimaryContainer = Color.White,
    secondary = AccentColor,
    onSecondary = Color.Black,
    background = NightBackgroundColor,
    onBackground = NightTextColor,
    surface = NightCardColor,
    onSurface = NightTextColor,
    error = WarningColor,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = Color.White,
    primaryContainer = PrimaryDarkColor,
    onPrimaryContainer = Color.White,
    secondary = AccentColor,
    onSecondary = Color.Black,
    background = BackgroundColor,
    onBackground = TextPrimaryColor,
    surface = CardBackgroundColor,
    onSurface = TextPrimaryColor,
    error = WarningColor,
    onError = Color.White
)

// Theme function to apply color schemes
@Composable
fun HidayahTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
/*
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
*/