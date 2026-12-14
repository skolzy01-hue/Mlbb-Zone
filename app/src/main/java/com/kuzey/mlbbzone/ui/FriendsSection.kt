package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PersonRemove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.FriendProfile
import com.kuzey.mlbbzone.data.FriendRequest
import com.kuzey.mlbbzone.data.FriendUser
import com.kuzey.mlbbzone.data.FriendsRepository
import com.kuzey.mlbbzone.data.Hero
import kotlinx.coroutines.launch

/**
 * Profil ekranındaki arkadaşlık bölümü: kod ile ekleme, istekler (kutucukta, tik/çarpı), arkadaş listesi.
 * Her arkadaş kendi kutusunda: solda profil fotoğrafı, sağında adı. Dokununca profil kartı açılır.
 */
@Composable
fun FriendsSection(modifier: Modifier = Modifier, heroes: List<Hero>) {
    val scope = rememberCoroutineScope()

    var incoming by remember { mutableStateOf<List<FriendRequest>>(emptyList()) }
    var friends by remember { mutableStateOf<List<FriendProfile>>(emptyList()) }
    var query by remember { mutableStateOf("") }
    var found by remember { mutableStateOf<FriendUser?>(null) }
    var message by remember { mutableStateOf("") }
    var showRequests by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf<FriendProfile?>(null) }
    var confirmBlock by remember { mutableStateOf<FriendProfile?>(null) }

    fun reload() {
        scope.launch {
            FriendsRepository.incomingRequests().onSuccess { incoming = it }
            FriendsRepository.friends().onSuccess { friends = it }
        }
    }

    LaunchedEffect(Unit) { reload() }

    Column(modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        FriendCard {
            Text(
                "Arkadaş Ekle",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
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

        // İstekler: dokununca kutucukta açılır, tik ile kabul, çarpı ile reddedilir
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showRequests = true },
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "İstekler",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    if (incoming.isEmpty()) "Yok" else "${incoming.size} bekliyor",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Arkadaşlarım: dış kutu, her arkadaş için ayrı (farklı renkte) kutucuk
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
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { selected = friend },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RingAvatar(
                            imageUrl = friendImage(friend, heroes),
                            name = friend.name,
                            tint = MaterialTheme.colorScheme.primary,
                            dimen = 40.dp
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            friend.name,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.weight(1f)
                        )
                        TextButton(onClick = {
                            scope.launch {
                                FriendsRepository.remove(friend.uid).onFailure { message = it.message ?: "Çıkarılamadı" }
                                reload()
                            }
                        }) { Text("Çıkar") }
                    }
                }
            }
        }

        if (message.isNotEmpty()) {
            Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
        }
    }

    if (showRequests) {
        AlertDialog(
            onDismissRequest = { showRequests = false },
            title = { Text("İstekler") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (incoming.isEmpty()) {
                        Text("Bekleyen istek yok.", style = MaterialTheme.typography.bodyMedium)
                    }
                    incoming.forEach { request ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(request.fromName, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                            IconButton(onClick = {
                                scope.launch {
                                    FriendsRepository.decline(request).onFailure { message = it.message ?: "Reddedilemedi" }
                                    reload()
                                }
                            }) {
                                Icon(Icons.Filled.Close, contentDescription = "Reddet", tint = MaterialTheme.colorScheme.error)
                            }
                            IconButton(onClick = {
                                scope.launch {
                                    FriendsRepository.accept(request)
                                        .onSuccess { message = "${request.fromName} ile arkadaş oldunuz" }
                                        .onFailure { message = it.message ?: "Kabul edilemedi" }
                                    reload()
                                }
                            }) {
                                Icon(Icons.Filled.Check, contentDescription = "Kabul et", tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showRequests = false }) { Text("Kapat") }
            }
        )
    }

    selected?.let { friend ->
        FriendProfileDialog(
            friend = friend,
            heroes = heroes,
            onDismiss = { selected = null },
            onRemove = {
                selected = null
                scope.launch {
                    FriendsRepository.remove(friend.uid)
                        .onSuccess { message = "${friend.name} arkadaşlıktan çıkarıldı" }
                        .onFailure { message = it.message ?: "Çıkarılamadı" }
                    reload()
                }
            },
            onBlock = { confirmBlock = friend }
        )
    }

    confirmBlock?.let { friend ->
        AlertDialog(
            onDismissRequest = { confirmBlock = null },
            title = { Text("${friend.name} engellensin mi?") },
            text = { Text("Arkadaşlığınız silinir ve bu oyuncu size yeni istek gönderemez.") },
            confirmButton = {
                TextButton(onClick = {
                    confirmBlock = null
                    selected = null
                    scope.launch {
                        FriendsRepository.block(friend.uid)
                            .onSuccess { message = "${friend.name} engellendi" }
                            .onFailure { message = it.message ?: "Engellenemedi" }
                        reload()
                    }
                }) { Text("Engelle", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { confirmBlock = null }) { Text("İptal") }
            }
        )
    }
}

/** Arkadaşın profil kartı: üstte çıkar/engelle, solda profil, sağda ad ve kimlik, altta hakkımda, karakterler ve Spotify. */
@Composable
private fun FriendProfileDialog(
    friend: FriendProfile,
    heroes: List<Hero>,
    onDismiss: () -> Unit,
    onRemove: () -> Unit,
    onBlock: () -> Unit
) {
    val uriHandler = LocalUriHandler.current
    val slotHeroes = friend.heroSlots.mapNotNull { name -> heroes.firstOrNull { it.name == name } }
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 3.dp
        ) {
            Column(
                Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onRemove) {
                        Icon(
                            Icons.Filled.PersonRemove,
                            contentDescription = "Arkadaşlıktan çıkar",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(onClick = onBlock) {
                        Icon(
                            Icons.Filled.Block,
                            contentDescription = "Engelle",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    RingAvatar(
                        imageUrl = friendImage(friend, heroes),
                        name = friend.name,
                        tint = MaterialTheme.colorScheme.primary,
                        dimen = 72.dp
                    )
                    Spacer(Modifier.width(14.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            friend.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            "ID: ${friend.code.ifBlank { "-" }}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        "Hakkımda",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        friend.about.ifBlank { "Hakkımda bilgisi yok" },
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (friend.about.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.onSurface
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Ana karakterler",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        if (slotHeroes.isEmpty()) {
                            Text(
                                "Seçilmemiş",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        slotHeroes.forEach { hero ->
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                RingAvatar(
                                    imageUrl = hero.imageUrl,
                                    name = hero.name,
                                    tint = MaterialTheme.colorScheme.primary,
                                    dimen = 44.dp
                                )
                                Text(hero.name, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }

                if (friend.spotifyUrl.isNotBlank()) {
                    TextButton(onClick = { uriHandler.openUri(friend.spotifyUrl) }) {
                        Text("Spotify profilini aç")
                    }
                }
            }
        }
    }
}

/** Profil fotoğrafı: seçilen profil karakteri. */
private fun friendImage(friend: FriendProfile, heroes: List<Hero>): String? {
    return heroes.firstOrNull { it.name == friend.avatarHero }?.imageUrl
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
