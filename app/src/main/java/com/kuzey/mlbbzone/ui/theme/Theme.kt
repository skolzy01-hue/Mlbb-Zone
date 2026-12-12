package com.kuzey.mlbbzone.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.kuzey.mlbbzone.data.HeroRole

val Gold = Color(0xFFF5B841)
val Violet = Color(0xFF8B6CFF)

private val DarkColors = darkColorScheme(
    primary = Violet,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF2E2658),
    onPrimaryContainer = Color(0xFFE5DCFF),
    secondary = Gold,
    onSecondary = Color(0xFF2B1F00),
    secondaryContainer = Color(0xFF4A3A12),
    onSecondaryContainer = Color(0xFFFFE7A8),
    background = Color(0xFF0E0F1A),
    onBackground = Color(0xFFEDEDF5),
    surface = Color(0xFF1A1C2E),
    onSurface = Color(0xFFEDEDF5),
    surfaceVariant = Color(0xFF262940),
    onSurfaceVariant = Color(0xFFB7B9CC),
    outline = Color(0xFF4A4D68),
    error = Color(0xFFFF6B6B)
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF6A4BE0),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE7E0FF),
    onPrimaryContainer = Color(0xFF220F5C),
    secondary = Color(0xFFB7850F),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFEFC2),
    onSecondaryContainer = Color(0xFF3E2C00),
    background = Color(0xFFF6F5FB),
    onBackground = Color(0xFF191A2A),
    surface = Color.White,
    onSurface = Color(0xFF191A2A),
    surfaceVariant = Color(0xFFEDEBF5),
    onSurfaceVariant = Color(0xFF55576B),
    outline = Color(0xFFC9C7D8),
    error = Color(0xFFB3261E)
)

/** Her kahraman rolünün kendi rengi. */
fun roleColor(role: HeroRole): Color = when (role) {
    HeroRole.TANK -> Color(0xFF4FA3FF)
    HeroRole.FIGHTER -> Color(0xFFFF9A3D)
    HeroRole.ASSASSIN -> Color(0xFFFF5C7A)
    HeroRole.MAGE -> Color(0xFFB07CFF)
    HeroRole.MARKSMAN -> Color(0xFF45D190)
    HeroRole.SUPPORT -> Color(0xFF3FD0D0)
}

@Composable
fun MlbbTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors) {
        // Yazı rengini ve arka planı tüm ekrana tek yerden veriyoruz.
        Surface(
            color = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground
        ) {
            content()
        }
    }
}
