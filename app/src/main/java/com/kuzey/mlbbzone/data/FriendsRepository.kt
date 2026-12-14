package com.kuzey.mlbbzone.data

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await
import kotlin.random.Random

/** Kod ile bulunan oyuncu. */
data class FriendUser(val uid: String, val name: String, val code: String)

/** Bana gelen arkadaşlık isteği. id, Firestore belge kimliğidir (from_to). */
data class FriendRequest(val id: String, val fromUid: String, val fromName: String)

/** Arkadaşımın profili: ad, ana karakterler, profil fotoğrafı ve Spotify bağlantısı. */
data class FriendProfile(
    val uid: String,
    val name: String,
    val avatarHero: String?,
    val heroSlots: List<String>,
    val spotifyUrl: String,
    val spotifyPhoto: String,
    val about: String = "",
    val code: String = ""
)

/**
 * Arkadaşlık sistemi ve profil senkronu. Veriler Firestore'da:
 *  - users/{uid}: name, friendCode, nickname, avatarHero, heroSlots, spotifyUrl, spotifyPhoto
 *  - users/{uid}/friends/{friendUid}: name, since
 *  - friendCodes/{code}: uid (kod -> kullanıcı eşlemesi)
 *  - friendRequests/{from}_{to}: from, to, fromName, createdAt
 * Kuralların tamamı firestore.rules dosyasında.
 */
object FriendsRepository {
    private const val CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
    private const val CODE_LENGTH = 8

    private val db: FirebaseFirestore
        get() = FirebaseFirestore.getInstance()

    private fun uid(): String =
        FirebaseAuth.getInstance().currentUser?.uid ?: error("Giriş yapılmamış")

    private fun defaultName(): String =
        FirebaseAuth.getInstance().currentUser?.displayName?.takeIf { it.isNotBlank() } ?: "Oyuncu"

    private fun randomCode(): String =
        (1..CODE_LENGTH).map { CODE_CHARS[Random.nextInt(CODE_CHARS.length)] }.joinToString("")

    /** Kullanıcı belgesini hazırlar, arkadaş kodunu döndürür. Kod ilk seferde üretilir ve değişmez. */
    suspend fun ensureUser(): Result<String> = runCatching {
        val me = uid()
        val ref = db.collection("users").document(me)
        val existing = ref.get().await().getString("friendCode")
        if (existing != null) return@runCatching existing

        var code = ""
        while (true) {
            code = randomCode()
            val codeRef = db.collection("friendCodes").document(code)
            if (codeRef.get().await().exists()) continue
            try {
                codeRef.set(mapOf("uid" to me)).await()
                break
            } catch (_: Exception) {
                // Kod aynı anda alındıysa yeni bir kod dene.
            }
        }
        ref.set(mapOf("name" to defaultName(), "friendCode" to code), SetOptions.merge()).await()
        code
    }

    /** Profilimi arkadaşların görebilmesi için Firestore'a yazar. */
    suspend fun syncProfile(profile: Profile): Result<Unit> = runCatching {
        val me = uid()
        val displayName = profile.nickname.trim().ifBlank { defaultName() }
        db.collection("users").document(me).set(
            mapOf(
                "name" to displayName,
                "nickname" to profile.nickname.trim(),
                "avatarHero" to (profile.avatarHero ?: ""),
                "heroSlots" to profile.heroSlots.map { it ?: "" },
                "spotifyUrl" to profile.spotifyUrl,
                "spotifyPhoto" to profile.spotifyPhoto,
                "about" to profile.about
            ),
            SetOptions.merge()
        ).await()
        Unit
    }

    /** Arkadaş kodu ile oyuncu bulur. Kendi kodunu kabul etmez. */
    suspend fun findUser(input: String): Result<FriendUser> = runCatching {
        val code = input.trim().uppercase().replace(" ", "").replace("-", "")
        require(code.isNotEmpty()) { "Kod boş" }
        val foundUid = db.collection("friendCodes").document(code).get().await().getString("uid")
            ?: error("Bu koda ait bir oyuncu yok")
        require(foundUid != uid()) { "Bu sizin kodunuz" }
        val name = db.collection("users").document(foundUid).get().await().getString("name") ?: "Oyuncu"
        FriendUser(foundUid, name, code)
    }

    /** Arkadaşlık isteği gönderir. Zaten arkadaşsa hata verir. */
    suspend fun sendRequest(target: FriendUser): Result<Unit> = runCatching {
        val me = uid()
        require(target.uid != me) { "Kendinize istek gönderemezsiniz" }
        val alreadyFriends = db.collection("users").document(me)
            .collection("friends").document(target.uid).get().await().exists()
        require(!alreadyFriends) { "Zaten arkadaşsınız" }
        val myName = db.collection("users").document(me).get().await().getString("name") ?: defaultName()
        db.collection("friendRequests").document("${me}_${target.uid}").set(
            mapOf(
                "from" to me,
                "to" to target.uid,
                "fromName" to myName,
                "createdAt" to FieldValue.serverTimestamp()
            )
        ).await()
        Unit
    }

    /** Bana gelen bekleyen istekler. */
    suspend fun incomingRequests(): Result<List<FriendRequest>> = runCatching {
        db.collection("friendRequests").whereEqualTo("to", uid()).get().await().documents.map { d ->
            FriendRequest(d.id, d.getString("from") ?: "", d.getString("fromName") ?: "Oyuncu")
        }
    }

    /** İsteği kabul eder: iki tarafa da arkadaş kaydı yazılır, istek silinir. */
    suspend fun accept(request: FriendRequest): Result<Unit> = runCatching {
        val me = uid()
        val myName = db.collection("users").document(me).get().await().getString("name") ?: defaultName()
        val batch = db.batch()
        batch.set(
            db.collection("users").document(me).collection("friends").document(request.fromUid),
            mapOf("name" to request.fromName, "since" to FieldValue.serverTimestamp())
        )
        batch.set(
            db.collection("users").document(request.fromUid).collection("friends").document(me),
            mapOf("name" to myName, "since" to FieldValue.serverTimestamp())
        )
        batch.delete(db.collection("friendRequests").document(request.id))
        batch.commit().await()
        Unit
    }

    /** İsteği reddeder (siler). */
    suspend fun decline(request: FriendRequest): Result<Unit> = runCatching {
        db.collection("friendRequests").document(request.id).delete().await()
        Unit
    }

    /** Benim arkadaş listem. Her arkadaşın güncel profili users belgesinden okunur. */
    suspend fun friends(): Result<List<FriendProfile>> = runCatching {
        val links = db.collection("users").document(uid()).collection("friends").get().await().documents
        links.map { link ->
            val doc = db.collection("users").document(link.id).get().await()
            val slots = (doc.get("heroSlots") as? List<*>)?.map { it?.toString() ?: "" } ?: emptyList()
            FriendProfile(
                uid = link.id,
                name = doc.getString("name") ?: link.getString("name") ?: "Oyuncu",
                avatarHero = doc.getString("avatarHero")?.takeIf { it.isNotBlank() },
                heroSlots = slots,
                spotifyUrl = doc.getString("spotifyUrl") ?: "",
                spotifyPhoto = doc.getString("spotifyPhoto") ?: "",
                about = doc.getString("about") ?: "",
                code = doc.getString("friendCode") ?: ""
            )
        }
    }

    /** Arkadaşı engeller: arkadaşlığı iki taraftan siler ve engel listeme ekler. Engellenen kişi bana istek atamaz. */
    suspend fun block(friendUid: String): Result<Unit> = runCatching {
        val me = uid()
        val batch = db.batch()
        batch.delete(db.collection("users").document(me).collection("friends").document(friendUid))
        batch.delete(db.collection("users").document(friendUid).collection("friends").document(me))
        batch.set(
            db.collection("users").document(me).collection("blocked").document(friendUid),
            mapOf("since" to FieldValue.serverTimestamp())
        )
        batch.commit().await()
        Unit
    }

    /** Arkadaşlığı iki taraftan da siler. */
    suspend fun remove(friendUid: String): Result<Unit> = runCatching {
        val me = uid()
        val batch = db.batch()
        batch.delete(db.collection("users").document(me).collection("friends").document(friendUid))
        batch.delete(db.collection("users").document(friendUid).collection("friends").document(me))
        batch.commit().await()
        Unit
    }
}
