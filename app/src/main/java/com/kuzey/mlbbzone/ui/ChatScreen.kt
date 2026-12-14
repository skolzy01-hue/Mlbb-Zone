package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero

/** Sohbet sekmesi: henüz açık değil, sadece "Yakında" yazar. */
@Composable
fun ChatScreen(modifier: Modifier = Modifier) {
    Column(modifier) {
        ScreenHeader(title = "Sohbet")
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Yakında",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** Mini oyunlar sekmesi: başlık ve karakter tahmin oyunu. */
@Composable
fun MiniGamesScreen(modifier: Modifier = Modifier, heroes: List<Hero>) {
    Column(modifier) {
        ScreenHeader(title = "Mini Oyunlar")
        MiniGameScreen(Modifier.weight(1f), heroes)
    }
}
