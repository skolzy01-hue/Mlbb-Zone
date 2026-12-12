package com.kuzey.mlbbzone.data

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class GameContent(
    val heroes: List<Hero>,
    val items: List<Item>,
    val lanes: List<String>
)

/**
 * Kahraman ve item verisini herkese açık bir JSON dosyasından çeker.
 * İnternet yoksa ya da dosya okunamazsa uygulamanın içindeki [GameData] kullanılır.
 *
 * Yeni yama geldiğinde sadece JSON dosyası güncellenir, uygulama yeniden yayınlanmaz.
 */
object DataRepository {

    // Herkese açık veri deposundaki heroes.json adresi. Depo oluşturulunca bu adresi güncelle.
    const val REMOTE_URL = "https://raw.githubusercontent.com/skolzy01-hue/mlbb-zone-data/main/heroes.json"

    val fallback: GameContent
        get() = GameContent(GameData.heroes, GameData.items, GameData.allLanes)

    suspend fun load(): GameContent = withContext(Dispatchers.IO) {
        runCatching { parse(fetch(REMOTE_URL)) }.getOrNull() ?: fallback
    }

    private fun fetch(url: String): String {
        val connection = URL(url).openConnection() as HttpURLConnection
        connection.connectTimeout = 5000
        connection.readTimeout = 5000
        return try {
            connection.inputStream.bufferedReader().use { it.readText() }
        } finally {
            connection.disconnect()
        }
    }

    private fun parse(text: String): GameContent {
        val root = JSONObject(text)

        val heroes = root.getJSONArray("heroes").map { obj ->
            Hero(
                name = obj.getString("name"),
                role = HeroRole.valueOf(obj.getString("role")),
                lanes = obj.optJSONArray("lanes").toStringList(),
                imageUrl = obj.optString("imageUrl").ifBlank { null },
                passive = obj.optString("passive", "Açıklama eklenecek"),
                skills = obj.optString("skills", "Açıklama eklenecek")
            )
        }

        val items = root.getJSONArray("items").map { obj ->
            Item(
                name = obj.getString("name"),
                category = obj.optString("category"),
                imageUrl = obj.optString("imageUrl").ifBlank { null },
                activeDesc = obj.optString("activeDesc", "Açıklama eklenecek"),
                passiveDesc = obj.optString("passiveDesc", "Açıklama eklenecek")
            )
        }

        val lanes = root.optJSONArray("lanes").toStringList().ifEmpty { GameData.allLanes }

        return GameContent(heroes, items, lanes)
    }

    private fun JSONArray?.toStringList(): List<String> {
        if (this == null) return emptyList()
        return List(length()) { getString(it) }
    }

    private fun <T> JSONArray.map(transform: (JSONObject) -> T): List<T> =
        List(length()) { transform(getJSONObject(it)) }
}
