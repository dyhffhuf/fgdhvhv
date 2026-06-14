package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    secondary = CyberGreen,
    tertiary = PurpleNeon,
    background = DarkBg,
    surface = CardBg,
    onPrimary = Color(0xFF020617),
    onSecondary = Color(0xFF020617),
    onTertiary = Color.White,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
    error = RedAlert,
    outline = BorderColor,
    surfaceVariant = Color(0xFF1E293B)
)

// Force the dark tech aesthetic since it's a hacker-themed educational app
private val LightColorScheme = DarkColorScheme

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true, // Force tech dark theme
    dynamicColor: Boolean = false, // Disable dynamic colors to preserve neon theme
    content: @Composable () -> Unit
) {
    // We always use the DarkColorScheme for that immersive tech-neon developer workspace look
    val colorScheme = DarkColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
