package com.kuzey.mlbbzone.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import android.content.ClipData
import android.content.ClipboardManager
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import com.kuzey.mlbbzone.data.FriendsRepository
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.data.Profile
import com.kuzey.mlbbzone.data.ProfileStore
import com.kuzey.mlbbzone.ui.theme.ACCENT_COLORS
import com.kuzey.mlbbzone.ui.theme.AccentColor
import com.kuzey.mlbbzone.ui.theme.THEME_PRESETS
import com.kuzey.mlbbzone.ui.theme.ThemePreset
import com.kuzey.mlbbzone.ui.theme.accentById
import com.kuzey.mlbbzone.ui.theme.presetById
import com.kuzey.mlbbzone.ui.theme.roleColor

enum class ThemeMode(val label: String) {
    SYSTEM("Sistem"),
    LIGHT("Açık"),
    DARK("Koyu")
}

private const val MAX_NICKNAME = 16
private const val MAX_ABOUT = 150

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    themeMode: ThemeMode,
    presetId: String,
    accentId: String,
    onModeChange: (ThemeMode) -> Unit,
    onPresetChange: (String) -> Unit,
    onAccentChange: (String) -> Unit,
    heroes: List<Hero>,
    onSignOut: () -> Unit
) {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var profile by remember { mutableStateOf(ProfileStore.load(context)) }
    // Hangi seçici açık: bir ana karakter kutusu (indeks), profil fotoğrafı ya da tema paneli.
    var pickingSlot by remember { mutableStateOf<Int?>(null) }
    var pickingAvatar by remember { mutableStateOf(false) }
    var pickingTheme by remember { mutableStateOf(false) }
    var showTerms by remember { mutableStateOf(false) }
    var myCode by remember { mutableStateOf<String?>(null) }
    var editingNickname by remember { mutableStateOf(false) }
    var editingAbout by remember { mutableStateOf(false) }
    var showSpotify by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        FriendsRepository.ensureUser().onSuccess {
            myCode = it
            FriendsRepository.syncProfile(profile)
        }
    }

    fun update(newProfile: Profile) {
        profile = newProfile
        ProfileStore.save(context, newProfile)
        scope.launch { FriendsRepository.syncProfile(newProfile) }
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
    val preset = presetById(presetId)
    val accent = accentById(accentId)

    if (showTerms) {
        BackHandler { showTerms = false }
        TermsScreen(modifier = modifier, onBack = { showTerms = false })
        return
    }

    if (showSpotify) {
        BackHandler { showSpotify = false }
        SpotifyScreen(
            modifier = modifier,
            currentUrl = profile.spotifyUrl,
            onSave = { url ->
                update(profile.copy(spotifyUrl = url))
                showSpotify = false
            },
            onBack = { showSpotify = false }
        )
        return
    }

    if (editingNickname) {
        var draft by remember { mutableStateOf(profile.nickname) }
        AlertDialog(
            onDismissRequest = { editingNickname = false },
            title = { Text("Takma ad") },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { if (it.length <= MAX_NICKNAME) draft = it },
                    singleLine = true,
                    supportingText = { Text("En fazla $MAX_NICKNAME karakter") },
                    shape = RoundedCornerShape(14.dp)
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    update(profile.copy(nickname = draft.trim()))
                    editingNickname = false
                }) { Text("Kaydet") }
            },
            dismissButton = {
                TextButton(onClick = { editingNickname = false }) { Text("İptal") }
            }
        )
    }

    if (editingAbout) {
        var draft by remember { mutableStateOf(profile.about) }
        AlertDialog(
            onDismissRequest = { editingAbout = false },
            title = { Text("Hakkımda") },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { if (it.length <= MAX_ABOUT) draft = it },
                    minLines = 3,
                    maxLines = 5,
                    supportingText = { Text("En fazla $MAX_ABOUT karakter") },
                    shape = RoundedCornerShape(14.dp)
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    update(profile.copy(about = draft.trim()))
                    editingAbout = false
                }) { Text("Kaydet") }
            },
            dismissButton = {
                TextButton(onClick = { editingAbout = false }) { Text("İptal") }
            }
        )
    }

    Column(modifier.verticalScroll(rememberScrollState())) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.weight(1f)) { ScreenHeader(title = "Profil") }
            IconButton(onClick = { showTerms = true }) {
                Icon(
                    Icons.Outlined.HelpOutline,
                    contentDescription = "Oyun içi terimler",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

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
                                    .background(
                                        Brush.linearGradient(
                                            listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.secondary)
                                        ),
                                        CircleShape
                                    ),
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
                    Column(Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                profile.nickname.ifBlank { "Misafir Oyuncu" },
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.ExtraBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f, fill = false)
                            )
                            IconButton(onClick = { editingNickname = true }, modifier = Modifier.size(36.dp)) {
                                Icon(
                                    Icons.Filled.Edit,
                                    contentDescription = "Takma adı düzenle",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                "Arkadaş kodu: ${myCode ?: "..."}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            TextButton(
                                onClick = {
                                    val code = myCode ?: return@TextButton
                                    val cm = context.getSystemService(ClipboardManager::class.java)
                                    cm.setPrimaryClip(ClipData.newPlainText("Arkadaş kodu", code))
                                },
                                enabled = myCode != null
                            ) { Text("Kopyala", style = MaterialTheme.typography.labelMedium) }
                        }
                    }
                }
            }

            // Hakkımda: arkadaşların profil kartında görünür
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { editingAbout = true },
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 1.dp
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            "Hakkımda",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            Icons.Filled.Edit,
                            contentDescription = "Hakkımda düzenle",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        profile.about.ifBlank { "Kendini tanıt (dokun)" },
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (profile.about.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Çıkış: hesaptan çık, giriş ekranına dön
            OutlinedButton(
                onClick = onSignOut,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Çıkış yap", color = MaterialTheme.colorScheme.error) }

            // Arkadaşlık: arkadaş ekle, istekler, arkadaşlarım
            FriendsSection(heroes = heroes)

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

            // Tema: mod seçimi ve tema paneli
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
                                onClick = { onModeChange(mode) }
                            )
                        }
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .clickable { pickingTheme = true }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(preset.background, CircleShape)
                                .border(3.dp, accent.color, CircleShape)
                        )
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f)) {
                            Text("Tema ve renkler", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.SemiBold)
                            Text(
                                "${preset.name} · ${accent.name}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text("Değiştir", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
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
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showSpotify = true }
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Spotify bağlantısı", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
                        Text(
                            if (profile.spotifyUrl.isBlank()) "Ekle" else "Bağlı",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (profile.spotifyUrl.isNotBlank()) {
                        TextButton(
                            onClick = { uriHandler.openUri(profile.spotifyUrl) },
                            modifier = Modifier.padding(start = 8.dp)
                        ) { Text("Spotify profilimi aç") }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))
        }
        Spacer(Modifier.height(LocalBottomBarInset.current))
    }

    if (pickingTheme) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { pickingTheme = false },
            sheetState = sheetState
        ) {
            ThemePickerContent(
                presetId = presetId,
                accentId = accentId,
                onPresetChange = onPresetChange,
                onAccentChange = onAccentChange
            )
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

/** Tema paneli: hazır renk paketleri ve vurgu rengi. Seçince hemen uygulanır. */
@Composable
private fun ThemePickerContent(
    presetId: String,
    accentId: String,
    onPresetChange: (String) -> Unit,
    onAccentChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Tema ve renkler", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
        Text(
            "Hazır temalar koyu modda uygulanır.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            "HAZIR TEMALAR",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 8.dp)
        )
        THEME_PRESETS.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { p ->
                    ThemeCard(
                        preset = p,
                        accent = accentById(accentId).color,
                        selected = p.id == presetId,
                        modifier = Modifier.weight(1f),
                        onClick = { onPresetChange(p.id) }
                    )
                }
                repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }

        Text(
            "VURGU RENGİ",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            "Butonlar, sekmeler ve vurgular bu renkle görünür.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ACCENT_COLORS.chunked(4).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { a ->
                    AccentDot(
                        accent = a,
                        selected = a.id == accentId,
                        modifier = Modifier.weight(1f),
                        onClick = { onAccentChange(a.id) }
                    )
                }
                repeat(4 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }

    }
}

/** Bir hazır temanın küçük önizlemesi. */
@Composable
private fun ThemeCard(
    preset: ThemePreset,
    accent: Color,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(14.dp)
    Column(
        modifier = modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(104.dp)
                .clip(shape)
                .background(preset.background)
                .border(if (selected) 2.dp else 1.dp, if (selected) accent else preset.outline, shape)
                .padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(6.dp)
                    .background(Color(0x66FFFFFF), RoundedCornerShape(3.dp))
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(preset.surface, RoundedCornerShape(10.dp))
                    .padding(8.dp),
                contentAlignment = Alignment.BottomStart
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.55f)
                        .height(12.dp)
                        .background(accent, RoundedCornerShape(6.dp))
                )
            }
        }
        Text(
            preset.name,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

/** Vurgu rengi seçici: daire, seçiliyse işaretli. */
@Composable
private fun AccentDot(
    accent: AccentColor,
    selected: Boolean,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier.clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .background(accent.color, CircleShape)
                .border(
                    if (selected) 3.dp else 1.dp,
                    if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (selected) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White)
            }
        }
        Text(
            accent.name,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
        )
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
