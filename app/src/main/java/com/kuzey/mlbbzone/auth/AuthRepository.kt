package com.kuzey.mlbbzone.auth

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.OAuthProvider
import com.kuzey.mlbbzone.R
import kotlinx.coroutines.tasks.await

object AuthRepository {

    /** Google hesabı seçtirir ve Firebase'e giriş yapar. */
    suspend fun signInWithGoogle(context: Context): Result<Unit> = runCatching {
        val webClientId = context.getString(R.string.default_web_client_id)

        // GetSignInWithGoogleOption: cihazda hesap yoksa "Google hesabı ekle" akışını açar.
        // GetGoogleIdOption cihazda hesap yokken "No credentials available" hatası verir.
        val googleOption = GetSignInWithGoogleOption.Builder(webClientId)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleOption)
            .build()

        val response = CredentialManager.create(context).getCredential(context, request)
        val googleCredential = GoogleIdTokenCredential.createFrom(response.credential.data)
        val firebaseCredential = GoogleAuthProvider.getCredential(googleCredential.idToken, null)

        FirebaseAuth.getInstance().signInWithCredential(firebaseCredential).await()
        Unit
    }

    /**
     * Google Play Hizmetleri'ne ihtiyaç duymadan, tarayıcı (Custom Tab) üzerinden Google girişi.
     * Credential Manager'ın çalışmadığı telefonlarda yedek yol olarak kullanılır.
     */
    suspend fun signInWithBrowser(activity: Activity): Result<Unit> = runCatching {
        val provider = OAuthProvider.newBuilder("google.com")
            .addCustomParameter("prompt", "select_account")
            .build()
        FirebaseAuth.getInstance().startActivityForSignInWithProvider(activity, provider).await()
        Unit
    }
}

/** Compose'un context'inden Activity'yi bulur. */
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
