package com.example.uispotifyconcompose.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Paleta de colores estilo Spotify
private val SpotifyDarkColorScheme = darkColorScheme(
    primary = Color(0xFF1DB954),   // Verde Spotify
    secondary = Color(0xFF1DB954),
    background = Color(0xFF121212), // Fondo oscuro
    surface = Color(0xFF121212),    // Superficie oscura
    onPrimary = Color.Black,        // Texto sobre botones verdes
    onSecondary = Color.Black,
    onBackground = Color.White,     // Texto sobre fondo oscuro
    onSurface = Color.White
)

@Composable
fun UISpotifyConComposeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = SpotifyDarkColorScheme,
        typography = Typography,
        content = content
    )
}
