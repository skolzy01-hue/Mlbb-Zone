package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.ui.theme.roleColor

/** Her tahmin hakkı için puan. 1. tahmin 10 puan, 7. tahmin 0 puan. */
private val POINTS = listOf(10, 8, 6, 4, 2, 1, 0)
private const val MAX_GUESSES = 7
private const val MAX_HINTS = 5

/** Karakter tahmin oyunu. İpuçları her yanlış tahminde bir tane açılır. */
@Composable
fun MiniGameScreen(modifier: Modifier = Modifier, heroes: List<Hero>) {
    var round by remember { mutableStateOf(1) }
    var score by remember { mutableStateOf(0) }
    var target by remember(heroes) { mutableStateOf(heroes.randomOrNull()) }

    val current = target
    if (current == null) {
        Text("Karakter listesi yüklenemedi.", modifier = modifier.padding(20.dp))
        return
    }

    // Tur değişince bu state'ler sıfırlanır.
    var wrong by remember(current) { mutableStateOf(listOf<String>()) }
    var solved by remember(current) { mutableStateOf(false) }
    var input by remember(current) { mutableStateOf("") }
    var message by remember(current) { mutableStateOf("") }

    val roundOver = solved || wrong.size >= MAX_GUESSES
    val hints = hintsFor(current)
    val shownHints = minOf(wrong.size, MAX_HINTS)
    val suggestions = remember(input, heroes) {
        val q = input.trim()
        if (q.isEmpty()) emptyList() else heroes.filter { it.name.startsWith(q, ignoreCase = true) }
    }

    fun submit(name: String) {
        if (roundOver) return
        val guess = name.trim()
        if (guess.isEmpty()) return
        input = ""
        if (guess.equals(current.name, ignoreCase = true)) {
            val pts = POINTS[wrong.size]
            solved = true
            score += pts
            message = "Doğru! +$pts puan"
        } else {
            wrong = wrong + guess
            message = if (wrong.size >= MAX_GUESSES) "Hakkın bitti. Cevap: ${current.name}" else "Yanlış tahmin"
        }
    }

    // Alt boşluk: "Sonraki tur" düğmesi sistem gezinme çubuğunun ve yüzen barın üstünde kalır.
    Column(
        modifier = modifier.padding(start = 20.dp, end = 20.dp, bottom = LocalBottomBarInset.current),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("Puan", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("$score", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Tur $round", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Tahmin ${wrong.size}/$MAX_GUESSES", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("İpuçları", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                if (shownHints == 0) {
                    Text("Yanlış tahminlerden sonra ipuçları açılacak.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                hints.take(shownHints).forEachIndexed { i, hint ->
                    Text("${i + 1}. $hint", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        if (wrong.isNotEmpty()) {
            Text(
                "Yanlışlar: " + wrong.joinToString(" · "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            enabled = !roundOver,
            label = { Text("Karakter adı yaz") },
            supportingText = { Text("Listeden seç ya da tam adı yazıp Enter'a bas") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { submit(input) })
        )

        if (!roundOver) {
            LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(suggestions) { hero ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { submit(hero.name) },
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(hero.name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                            Text(hero.role.label, style = MaterialTheme.typography.labelMedium, color = roleColor(hero.role))
                        }
                    }
                }
            }
        } else {
            Spacer(Modifier.weight(1f))
        }

        if (message.isNotEmpty()) {
            Text(message, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }

        if (roundOver) {
            Button(
                onClick = {
                    round += 1
                    input = ""
                    target = heroes.randomOrNull()
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Sonraki tur") }
        }

    }
}

private fun hintsFor(hero: Hero): List<String> = listOf(
    "İsim ${hero.name.length} karakter",
    "İlk harf: ${hero.name.first().uppercaseChar()}",
    "Son harf: ${hero.name.last().uppercaseChar()}",
    "Rol: ${hero.role.label}",
    // Tek koridorlu karakterde koridor ipucu verilmez (zaten belli olur); onun yerine kelime sayısı gelir.
    if (hero.lanes.size >= 2) "Koridorlar: ${hero.lanes.joinToString(", ")}"
    else "Kelime sayısı: ${hero.name.trim().split(" ").size}"
)
