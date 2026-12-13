package com.kuzey.mlbbzone.data

import android.content.Context

/** Seçilen tema: mod (SYSTEM/LIGHT/DARK), arka plan paketi ve vurgu rengi kimlikleri. */
data class ThemeChoice(
    val presetId: String = "violet",
    val accentId: String = "violet",
    val mode: String = "SYSTEM"
)

object ThemeStore {
    private const val PREFS = "mlbb_theme"

    fun load(context: Context): ThemeChoice = try {
        val p = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        ThemeChoice(
            presetId = p.getString("preset", null) ?: "violet",
            accentId = p.getString("accent", null) ?: "violet",
            mode = p.getString("mode", null) ?: "SYSTEM"
        )
    } catch (e: Exception) {
        ThemeChoice()
    }

    fun save(context: Context, choice: ThemeChoice) {
        try {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString("preset", choice.presetId)
                .putString("accent", choice.accentId)
                .putString("mode", choice.mode)
                .apply()
        } catch (_: Exception) {
            // Kayıt başarısız olursa varsayılan tema kullanılır.
        }
    }
}
