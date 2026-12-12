package com.kuzey.mlbbzone.auth

import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.kuzey.mlbbzone.R
import kotlinx.coroutines.tasks.await

object AuthRepository {

    /** Google hesabı seçtirir ve Firebase'e giriş yapar. */
    suspend fun signInWithGoogle(context: Context): Result<Unit> = runCatching {
        val webClientId = context.getString(R.string.default_web_client_id)

        val googleOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(webClientId)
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
}
