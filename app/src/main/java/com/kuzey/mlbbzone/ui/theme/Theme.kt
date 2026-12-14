package com.kuzey.mlbbzone.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.drawRect
import androidx.compose.ui.platform.LocalContentColor
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.kuzey.mlbbzone.data.HeroRole

val Gold = Color(0xFFF5B841)
val Violet = Color(0xFF8B6CFF)

/** Koyu mod arka plan paketi. */
data class ThemePreset(
    val id: String,
    val name: String,
    val background: Color,
    val surface: Color,
    val surfaceVariant: Color,
    val outline: Color
)

/** Vurgu rengi: butonlar, seçili çipler ve vurgular bu renkle görünür. */
data class AccentColor(val id: String, val name: String, val color: Color)

val THEME_PRESETS: List<ThemePreset> = listOf(
    ThemePreset("violet", "Gece moru", Color(0xFF0B0B12), Color(0xFF16161F), Color(0xFF22222E), Color(0xFF4A4D68)),
    ThemePreset("blue", "Gece mavisi", Color(0xFF0A0E17), Color(0xFF121A28), Color(0xFF1A2536), Color(0xFF3A4A66)),
    ThemePreset("black", "Siyah", Color(0xFF000000), Color(0xFF0C0C0C), Color(0xFF161616), Color(0xFF333333)),
    ThemePreset("graphite", "Grafit", Color(0xFF111214), Color(0xFF1B1D20), Color(0xFF26292D), Color(0xFF4A4E55)),
    ThemePreset("forest", "Orman", Color(0xFF0A110C), Color(0xFF13201A), Color(0xFF1B2B22), Color(0xFF37503F)),
    ThemePreset("maroon", "Bordo", Color(0xFF120A0C), Color(0xFF1F1214), Color(0xFF2A1A1E), Color(0xFF5A3A42))
)

val ACCENT_COLORS: List<AccentColor> = listOf(
    AccentColor("violet", "Mor", Color(0xFF8B6CFF)),
    AccentColor("blue", "Mavi", Color(0xFF4F8CFF)),
    AccentColor("teal", "Turkuaz", Color(0xFF3FBFB0)),
    AccentColor("green", "Yeşil", Color(0xFF4CAF6A)),
    AccentColor("orange", "Turuncu", Color(0xFFE8843A)),
    AccentColor("red", "Kırmızı", Color(0xFFE25563)),
    AccentColor("pink", "Pembe", Color(0xFFD35BAE))
)

fun presetById(id: String): ThemePreset = THEME_PRESETS.firstOrNull { it.id == id } ?: THEME_PRESETS.first()
fun accentById(id: String): AccentColor = ACCENT_COLORS.firstOrNull { it.id == id } ?: ACCENT_COLORS.first()

private fun darkScheme(preset: ThemePreset, accent: Color): ColorScheme = darkColorScheme(
    primary = accent,
    onPrimary = Color.White,
    primaryContainer = lerp(preset.surface, accent, 0.35f),
    onPrimaryContainer = Color.White,
    secondary = Gold,
    onSecondary = Color(0xFF2B1F00),
    secondaryContainer = Color(0xFF4A3A12),
    onSecondaryContainer = Color(0xFFFFE7A8),
    background = preset.background,
    onBackground = Color(0xFFF2F2F7),
    surface = preset.surface,
    onSurface = Color(0xFFF2F2F7),
    surfaceVariant = preset.surfaceVariant,
    onSurfaceVariant = Color(0xFFB7B9CC),
    outline = preset.outline,
    error = Color(0xFFFF6B6B)
)

private fun lightScheme(accent: Color): ColorScheme = lightColorScheme(
    primary = accent,
    onPrimary = Color.White,
    primaryContainer = lerp(Color.White, accent, 0.18f),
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
fun MlbbTheme(darkTheme: Boolean, preset: ThemePreset, accent: Color, content: @Composable () -> Unit) {
    val scheme = if (darkTheme) darkScheme(preset, accent) else lightScheme(accent)
    MaterialTheme(colorScheme = scheme) {
        // Arka plan: tema rengine yakın dumanlı bir ışıma. Yazı rengi de buradan verilir.
        val bg = MaterialTheme.colorScheme.background
        val glow = MaterialTheme.colorScheme.primary
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onBackground) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .drawBehind {
                        drawRect(bg)
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(glow.copy(alpha = 0.38f), Color.Transparent),
                                center = Offset(size.width * 0.85f, 0f),
                                radius = size.width * 1.1f
                            )
                        )
                        drawRect(
                            brush = Brush.radialGradient(
                                colors = listOf(glow.copy(alpha = 0.16f), Color.Transparent),
                                center = Offset(0f, size.height * 0.55f),
                                radius = size.width * 0.9f
                            )
                        )
                    }
            ) {
                content()
            }
        }
    }
}
