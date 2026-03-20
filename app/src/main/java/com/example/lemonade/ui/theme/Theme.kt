package com.example.lemonade.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta de colores personalizada
private val LemonadeColorScheme = lightColorScheme(
    primary = Color(0xFFFFEB3B),       // Amarillo para la barra superior
    onPrimary = Color.Black,           // Texto negro sobre amarillo
    secondary = Color(0xFF8BC34A),     // Verde limón opcional
    onSecondary = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black,
)

@Composable
fun LemonadeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LemonadeColorScheme,
        typography = Typography,
        content = content
    )
}
