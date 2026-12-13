package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.data.Profile
import com.kuzey.mlbbzone.data.ProfileStore
import com.kuzey.mlbbzone.ui.theme.Gold
import com.kuzey.mlbbzone.ui.theme.Violet
import com.kuzey.mlbbzone.ui.theme.roleColor

enum class ThemeMode(val label: String) {
    SYSTEM("Sistem"),
    LIGHT("Açık"),
    DARK("Koyu")
}

private const val MAX_NICKNAME = 16

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    themeMode: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit,
    heroes: List<Hero>
) {
    val context = LocalContext.current
    var profile by remember { mutableStateOf(ProfileStore.load(context)) }
    // Hangi seçici açık: bir ana karakter kutusu (indeks) ya da profil fotoğrafı.
    var pickingSlot by remember { mutableStateOf<Int?>(null) }
    var pickingAvatar by remember { mutableStateOf(false) }

    fun update(newProfile: Profile) {
        profile = newProfile
        ProfileStore.save(context, newProfile)
    }

    fun setSlot(slot: Int, name: String?) {
        val slots = profile.heroSlots.toMutableList()
        slots[slot] = name
        update(profile.copy(heroSlots = slots))
    }

    val slotHeroes: List<Hero?> = profile.heroSlots.map { name ->
        heroes.firstOrNull { it.name == name }
    }
    val avatarHero = heroes.firstOrNull { it.name == profile.avatarHero }

    Column(modifier.verticalScroll(rememberScrollState())) {
        ScreenHeader(title = "Profil")

        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Üst kart: profil fotoğrafı (dokununca değişir) ve takma ad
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
                    Box(modifier = Modifier.clickable { pickingAvatar = true }) {
                        if (avatarHero != null) {
                            RingAvatar(
                                imageUrl = avatarHero.imageUrl,
                                name = avatarHero.name,
                                tint = roleColor(avatarHero.role),
                                dimen = 72.dp
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(78.dp)
                                    .background(Brush.linearGradient(listOf(Violet, Gold)), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    profile.nickname.trim().firstOrNull()?.uppercase() ?: "?",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            profile.nickname.ifBlank { "Misafir Oyuncu" },
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "Profil fotoğrafını değiştirmek için dokun",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Takma ad
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = profile.nickname,
                        onValueChange = { if (it.length <= MAX_NICKNAME) update(profile.copy(nickname = it)) },
                        label = { Text("Takma ad") },
                        supportingText = { Text("En fazla $MAX_NICKNAME karakter") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            }

            // Ana karakterler: küçük, yan yana üç kutu
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(Modifier.padding(horizontal = 12.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Ana karakterler (en fazla 3)",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Row(modifier = Modifier.fillMaxWidth()) {
                        slotHeroes.forEachIndexed { i, hero ->
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { pickingSlot = i }
                                    .padding(vertical = 2.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                if (hero != null) {
                                    RingAvatar(
                                        imageUrl = hero.imageUrl,
                                        name = hero.name,
                                        tint = roleColor(hero.role),
                                        dimen = 44.dp
                                    )
                                } else {
                                    EmptySlot(size = 44.dp)
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    hero?.name ?: "Boş",
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }

            // Tema
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Tema", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        ThemeMode.entries.forEach { mode ->
                            PillChip(
                                label = mode.label,
                                selected = themeMode == mode,
                                onClick = { onThemeChange(mode) }
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(Modifier.padding(vertical = 8.dp)) {
                    ComingSoonRow("Spotify bağlantısı")
                    ComingSoonRow("MLBB'de durumum")
                    ComingSoonRow("Haftalık sıralama")
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }

    if (pickingSlot != null || pickingAvatar) {
        val slot = pickingSlot
        val isAvatar = pickingAvatar
        val close = {
            pickingSlot = null
            pickingAvatar = false
        }
        // Ana karakter seçerken aynı karakter iki kutuda olmasın diye diğer kutular hariç tutulur.
        val taken = if (isAvatar || slot == null) {
            emptyList()
        } else {
            profile.heroSlots.filterIndexed { i, _ -> i != slot }.filterNotNull()
        }
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var query by remember { mutableStateOf("") }
        val filtered = remember(query, heroes, taken) {
            heroes.filter { it.name !in taken && it.name.contains(query.trim(), ignoreCase = true) }
        }
        ModalBottomSheet(
            onDismissRequest = close,
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.75f)
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    if (isAvatar) "Profil fotoğrafı seç" else "${(slot ?: 0) + 1}. ana karakter",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                if (!isAvatar && slot != null && profile.heroSlots[slot] != null) {
                    TextButton(onClick = {
                        setSlot(slot, null)
                        close()
                    }) { Text("Bu kutuyu boşalt") }
                }
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Karakter ara") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(filtered, key = { it.name }) { hero ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (isAvatar) {
                                        update(profile.copy(avatarHero = hero.name))
                                    } else {
                                        slot?.let { setSlot(it, hero.name) }
                                    }
                                    close()
                                }
                                .padding(vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RingAvatar(
                                imageUrl = hero.imageUrl,
                                name = hero.name,
                                tint = roleColor(hero.role),
                                dimen = 40.dp
                            )
                            Spacer(Modifier.width(12.dp))
                            Text(hero.name, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                            Text(
                                hero.role.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = roleColor(hero.role)
                            )
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

/** Boş ana karakter kutusu. */
@Composable
private fun EmptySlot(size: Dp) {
    Box(
        modifier = Modifier
            .size(size + 6.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("+", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun ComingSoonRow(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Text(
            "Yakında",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.secondary
        )
    }
}
