package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = WarmAmber,
    secondary = Goldenrod,
    tertiary = Ivory,
    background = DeepNavy,
    surface = NavyBlue,
    onPrimary = DeepNavy,
    onSecondary = DeepNavy,
    onTertiary = DeepNavy,
    onBackground = ParchmentWhite,
    onSurface = ParchmentWhite,
)

private val LightColorScheme = lightColorScheme(
    primary = DeepNavy,
    secondary = NavyBlue,
    tertiary = Goldenrod,
    background = ParchmentWhite,
    surface = Ivory,
    onPrimary = ParchmentWhite,
    onSecondary = ParchmentWhite,
    onTertiary = DeepNavy,
    onBackground = DeepNavy,
    onSurface = DeepNavy,
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // Defaulting to light for "parchment" feel, or dark for "noir"
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
