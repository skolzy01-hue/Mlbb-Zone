package com.kuzey.mlbbzone.ui

import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.FriendItem
import com.kuzey.mlbbzone.data.FriendRequest
import com.kuzey.mlbbzone.data.FriendUser
import com.kuzey.mlbbzone.data.FriendsRepository
import kotlinx.coroutines.launch

/** Profil ekranındaki arkadaşlık bölümü: kod, kod ile ekleme, istekler, arkadaş listesi. */
@Composable
fun FriendsSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var myCode by remember { mutableStateOf<String?>(null) }
    var incoming by remember { mutableStateOf<List<FriendRequest>>(emptyList()) }
    var friends by remember { mutableStateOf<List<FriendItem>>(emptyList()) }
    var query by remember { mutableStateOf("") }
    var found by remember { mutableStateOf<FriendUser?>(null) }
    var message by remember { mutableStateOf("") }

    fun reload() {
        scope.launch {
            FriendsRepository.incomingRequests().onSuccess { incoming = it }
            FriendsRepository.friends().onSuccess { friends = it }
        }
    }

    LaunchedEffect(Unit) {
        FriendsRepository.ensureUser()
            .onSuccess { myCode = it }
            .onFailure { message = "Arkadaş kodu alınamadı: ${it.message}" }
        reload()
    }

    Column(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FriendCard {
            Text("Arkadaş Kodun", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    myCode ?: "Yükleniyor...",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )
                OutlinedButton(
                    onClick = {
                        val code = myCode ?: return@OutlinedButton
                        val cm = context.getSystemService(ClipboardManager::class.java)
                        cm.setPrimaryClip(ClipData.newPlainText("Arkadaş kodu", code))
                        message = "Kod kopyalandı"
                    },
                    enabled = myCode != null
                ) { Text("Kopyala") }
            }
            Text(
                "Arkadaşların bu kodla seni ekleyebilir.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        FriendCard {
            Text("Arkadaş Ekle", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = query,
                    onValueChange = {
                        query = it
                        found = null
                    },
                    label = { Text("Arkadaş kodu") },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f)
                )
                Button(
                    onClick = {
                        scope.launch {
                            FriendsRepository.findUser(query)
                                .onSuccess {
                                    found = it
                                    message = ""
                                }
                                .onFailure {
                                    found = null
                                    message = it.message ?: "Oyuncu bulunamadı"
                                }
                        }
                    },
                    enabled = query.isNotBlank()
                ) { Text("Ara") }
            }
            found?.let { user ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(user.name, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "Kod: ${user.code}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Button(
                        onClick = {
                            scope.launch {
                                FriendsRepository.sendRequest(user)
                                    .onSuccess {
                                        message = "İstek gönderildi"
                                        found = null
                                        query = ""
                                    }
                                    .onFailure { message = it.message ?: "İstek gönderilemedi" }
                            }
                        }
                    ) { Text("İstek gönder") }
                }
            }
        }

        FriendCard {
            Text(
                "İstekler (${incoming.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            if (incoming.isEmpty()) {
                Text("Bekleyen istek yok.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            incoming.forEach { request ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(request.fromName, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    TextButton(onClick = {
                        scope.launch {
                            FriendsRepository.decline(request).onFailure { message = it.message ?: "Reddedilemedi" }
                            reload()
                        }
                    }) { Text("Reddet") }
                    Button(onClick = {
                        scope.launch {
                            FriendsRepository.accept(request)
                                .onSuccess { message = "${request.fromName} ile arkadaş oldunuz" }
                                .onFailure { message = it.message ?: "Kabul edilemedi" }
                            reload()
                        }
                    }) { Text("Kabul") }
                }
            }
        }

        FriendCard {
            Text(
                "Arkadaşlarım (${friends.size})",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            if (friends.isEmpty()) {
                Text("Henüz arkadaşın yok.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            friends.forEach { friend ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(friend.name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                    TextButton(onClick = {
                        scope.launch {
                            FriendsRepository.remove(friend.uid).onFailure { message = it.message ?: "Çıkarılamadı" }
                            reload()
                        }
                    }) { Text("Çıkar") }
                }
            }
        }

        if (message.isNotEmpty()) {
            Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun FriendCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            content = content
        )
    }
}
