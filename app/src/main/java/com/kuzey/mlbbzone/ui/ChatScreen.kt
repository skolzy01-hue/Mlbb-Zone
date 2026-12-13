package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero

private enum class ChatSection { CHAT, GAMES }

/** Sohbet ve mini oyunlar sekmesi. Sohbet sunucusu bağlanana kadar sohbet kısmı bekleme ekranıdır. */
@Composable
fun ChatAndGamesScreen(modifier: Modifier = Modifier, heroes: List<Hero>) {
    var section by remember { mutableStateOf(ChatSection.CHAT) }

    Column(modifier) {
        ScreenHeader(title = "Sohbet ve Oyunlar")

        Row(
            modifier = Modifier.padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            PillChip(
                label = "Sohbet",
                selected = section == ChatSection.CHAT,
                onClick = { section = ChatSection.CHAT }
            )
            PillChip(
                label = "Mini Oyunlar",
                selected = section == ChatSection.GAMES,
                onClick = { section = ChatSection.GAMES }
            )
        }
        Spacer(Modifier.height(8.dp))

        when (section) {
            ChatSection.CHAT -> ChatPlaceholder(Modifier.weight(1f))
            ChatSection.GAMES -> MiniGameScreen(Modifier.weight(1f), heroes)
        }
    }
}

@Composable
private fun ChatPlaceholder(modifier: Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Outlined.Forum,
                    contentDescription = null,
                    modifier = Modifier.size(56.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Text("Sohbet henüz açık değil", style = MaterialTheme.typography.titleMedium)
                Text(
                    "Genel ve özel sohbet, sunucu bağlantısı kurulunca burada çalışacak.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
        OutlinedTextField(
            value = "",
            onValueChange = {},
            enabled = false,
            placeholder = { Text("Mesaj yaz...") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )
        Spacer(Modifier.height(12.dp))
    }
}
