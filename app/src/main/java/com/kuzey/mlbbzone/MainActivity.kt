package com.kuzey.mlbbzone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.CompositionLocalProvider
import com.kuzey.mlbbzone.ui.BottomBarClearance
import com.kuzey.mlbbzone.ui.LocalBottomBarInset
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import kotlinx.coroutines.delay
import com.kuzey.mlbbzone.ui.SplashScreen
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.auth.FirebaseAuth
import com.kuzey.mlbbzone.data.DataRepository
import com.kuzey.mlbbzone.data.ThemeChoice
import com.kuzey.mlbbzone.data.ThemeStore
import com.kuzey.mlbbzone.ui.ChatScreen
import androidx.compose.ui.unit.sp
import com.kuzey.mlbbzone.ui.HeroesScreen
import com.kuzey.mlbbzone.ui.HomeScreen
import com.kuzey.mlbbzone.ui.ItemsScreen
import com.kuzey.mlbbzone.ui.LoginScreen
import com.kuzey.mlbbzone.ui.MiniGamesScreen
import com.kuzey.mlbbzone.ui.ProfileScreen
import com.kuzey.mlbbzone.ui.ThemeMode
import com.kuzey.mlbbzone.ui.theme.MlbbTheme
import com.kuzey.mlbbzone.ui.theme.accentById
import com.kuzey.mlbbzone.ui.theme.presetById

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

private enum class Tab(val title: String, val selected: ImageVector, val unselected: ImageVector) {
    HOME("Ana Ekran", Icons.Filled.Home, Icons.Outlined.Home),
    HEROES("Karakterler", Icons.Filled.Shield, Icons.Outlined.Shield),
    ITEMS("İtemler", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    CHAT("Sohbet", Icons.Filled.Forum, Icons.Outlined.Forum),
    GAMES("Oyunlar", Icons.Filled.SportsEsports, Icons.Outlined.SportsEsports),
    PROFILE("Profil", Icons.Filled.Person, Icons.Outlined.Person)
}

@Composable
private fun App() {
    val context = LocalContext.current
    val initial = remember { ThemeStore.load(context) }
    var mode by remember {
        mutableStateOf(ThemeMode.entries.firstOrNull { it.name == initial.mode } ?: ThemeMode.SYSTEM)
    }
    var presetId by remember { mutableStateOf(initial.presetId) }
    var accentId by remember { mutableStateOf(initial.accentId) }
    fun persist() = ThemeStore.save(context, ThemeChoice(presetId, accentId, mode.name))

    var tab by remember { mutableStateOf(Tab.HOME) }
    var signedIn by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser != null) }
    var splashDone by remember { mutableStateOf(false) }
    val content by produceState(DataRepository.fallback) { value = DataRepository.load() }

    val dark = when (mode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MlbbTheme(
        darkTheme = dark,
        preset = presetById(presetId),
        accent = accentById(accentId).color
    ) {
        LaunchedEffect(Unit) {
            delay(3000)
            splashDone = true
        }
        if (!splashDone) {
            SplashScreen()
            return@MlbbTheme
        }
        if (!signedIn) {
            LoginScreen(onSignedIn = { signedIn = true })
            return@MlbbTheme
        }
        // İçerik tam ekran; alttaki yarı saydam bar içeriğin üstünde yüzer.
        // Üstte durum çubuğu boşluğu: içerik saat ve pilin altından başlar. Arka plan yine tam ekran.
        Box(Modifier.fillMaxSize().windowInsetsPadding(WindowInsets.statusBars)) {
            CompositionLocalProvider(LocalBottomBarInset provides BottomBarClearance) {
                val modifier = Modifier.fillMaxSize()
                when (tab) {
                    Tab.HOME -> HomeScreen(modifier)
                    Tab.HEROES -> HeroesScreen(modifier, content.heroes, content.lanes)
                    Tab.ITEMS -> ItemsScreen(modifier, content.items)
                    Tab.CHAT -> ChatScreen(modifier)
                    Tab.GAMES -> MiniGamesScreen(modifier, content.heroes)
                    Tab.PROFILE -> ProfileScreen(
                        modifier = modifier,
                        themeMode = mode,
                        presetId = presetId,
                        accentId = accentId,
                        onModeChange = { mode = it; persist() },
                        onPresetChange = { presetId = it; persist() },
                        onAccentChange = { accentId = it; persist() },
                        heroes = content.heroes,
                        onSignOut = {
                            FirebaseAuth.getInstance().signOut()
                            signedIn = false
                        }
                    )
                }
            }
            FloatingTabBar(
                selected = tab,
                onSelect = { tab = it },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

@Composable
private fun FloatingTabBar(selected: Tab, onSelect: (Tab) -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
            .fillMaxWidth()
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp),
            shape = RoundedCornerShape(34.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.55f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
        ) {
            Row(
                Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Tab.entries.forEach { t ->
                    val isSelected = selected == t
                    val tint = if (isSelected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurfaceVariant
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null
                            ) { onSelect(t) },
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(48.dp)
                                .height(24.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(
                                    if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.22f)
                                    else Color.Transparent
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isSelected) t.selected else t.unselected,
                                contentDescription = t.title,
                                tint = tint,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Text(
                            t.title,
                            fontSize = 9.5.sp,
                            lineHeight = 10.sp,
                            maxLines = 1,
                            softWrap = false,
                            color = tint
                        )
                    }
                }
            }
        }
    }
}
