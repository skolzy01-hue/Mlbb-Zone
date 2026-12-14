package com.kuzey.mlbbzone.data

import android.content.Context

/**
 * Kullanıcının profil bilgileri. Cihazda saklanır ve arkadaşlık için Firestore'a da yazılır (FriendsRepository.syncProfile).
 * heroSlots: 3 ana karakter kutusu (boş olabilir).
 * avatarHero: profil fotoğrafı olarak seçilen karakter (yoksa baş harf gösterilir).
 * spotifyUrl: Spotify profil linki. spotifyPhoto: Spotify profil fotoğrafı bağlantısı.
 */
data class Profile(
    val nickname: String = "",
    val heroSlots: List<String?> = listOf(null, null, null),
    val avatarHero: String? = null,
    val spotifyUrl: String = "",
    val spotifyPhoto: String = "",
    val about: String = ""
)

object ProfileStore {
    private const val PREFS = "mlbb_profile"
    const val SLOT_COUNT = 3

    fun load(context: Context): Profile = try {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        // Eski sürümde tek ana karakter "mainHero" anahtarında tutuluyordu.
        val legacy = prefs.getString("mainHero", null)
        val slots = (0 until SLOT_COUNT).map { i ->
            prefs.getString("hero$i", null)?.takeIf { it.isNotBlank() } ?: if (i == 0) legacy else null
        }
        Profile(
            nickname = prefs.getString("nickname", "") ?: "",
            heroSlots = slots,
            avatarHero = prefs.getString("avatar", null)?.takeIf { it.isNotBlank() },
            spotifyUrl = prefs.getString("spotifyUrl", "") ?: "",
            spotifyPhoto = prefs.getString("spotifyPhoto", "") ?: "",
            about = prefs.getString("about", "") ?: ""
        )
    } catch (e: Exception) {
        Profile()
    }

    fun save(context: Context, profile: Profile) {
        try {
            val editor = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putString("nickname", profile.nickname)
                .putString("avatar", profile.avatarHero ?: "")
                .putString("spotifyUrl", profile.spotifyUrl)
                .putString("spotifyPhoto", profile.spotifyPhoto)
                .putString("about", profile.about)
            for (i in 0 until SLOT_COUNT) {
                editor.putString("hero$i", profile.heroSlots.getOrNull(i) ?: "")
            }
            editor.apply()
        } catch (_: Exception) {
            // Kayıt başarısız olursa uygulama yine çalışır.
        }
    }
}
