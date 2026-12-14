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

/** Arkadaş listesindeki bir kayıt. */
data class FriendItem(val uid: String, val name: String)

/**
 * Arkadaşlık sistemi. Veriler Firestore'da:
 *  - users/{uid}: name, friendCode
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

    /** Benim arkadaş listem. */
    suspend fun friends(): Result<List<FriendItem>> = runCatching {
        db.collection("users").document(uid()).collection("friends").get().await().documents.map { d ->
            FriendItem(d.id, d.getString("name") ?: "Oyuncu")
        }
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
