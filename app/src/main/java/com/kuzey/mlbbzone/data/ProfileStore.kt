package com.kuzey.mlbbzone.data

import android.content.Context

/** Kullanıcının profil bilgileri. Şimdilik bu cihazda saklanır; sohbet sunucusu gelince hesaba taşınacak. */
data class Profile(
    val nickname: String = "",
    val mainHero: String? = null
)

object ProfileStore {
    private const val PREFS = "mlbb_profile"

    fun load(context: Context): Profile = try {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        Profile(
            nickname = prefs.getString("nickname", "") ?: "",
            mainHero = prefs.getString("mainHero", null)
        )
    } catch (e: Exception) {
        Profile()
    }

    fun save(context: Context, profile: Profile) {
        try {
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString("nickname", profile.nickname)
                .putString("mainHero", profile.mainHero)
                .apply()
        } catch (_: Exception) {
            // Kayıt başarısız olursa uygulama yine çalışır.
        }
    }
}
