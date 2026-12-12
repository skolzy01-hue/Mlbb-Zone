package com.kuzey.mlbbzone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import com.kuzey.mlbbzone.data.DataRepository
import com.kuzey.mlbbzone.ui.HeroesScreen
import com.kuzey.mlbbzone.ui.ItemsScreen
import com.kuzey.mlbbzone.ui.LoginScreen
import com.kuzey.mlbbzone.ui.ProfileScreen
import com.kuzey.mlbbzone.ui.ThemeMode
import com.kuzey.mlbbzone.ui.theme.MlbbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { App() }
    }
}

private enum class Tab(val title: String, val selected: ImageVector, val unselected: ImageVector) {
    HEROES("Karakterler", Icons.Filled.Shield, Icons.Outlined.Shield),
    ITEMS("İtemler", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    SOCIAL("Sosyal", Icons.Filled.Groups, Icons.Outlined.Groups),
    PROFILE("Profil", Icons.Filled.Person, Icons.Outlined.Person)
}

@Composable
private fun App() {
    var themeMode by remember { mutableStateOf(ThemeMode.SYSTEM) }
    var tab by remember { mutableStateOf(Tab.HEROES) }
    var signedIn by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser != null) }
    val content by produceState(DataRepository.fallback) { value = DataRepository.load() }

    val dark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MlbbTheme(darkTheme = dark) {
        if (!signedIn) {
            LoginScreen(onSignedIn = { signedIn = true })
            return@MlbbTheme
        }
        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                    Tab.entries.forEach { t ->
                        val selected = tab == t
                        NavigationBarItem(
                            selected = selected,
                            onClick = { tab = t },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.22f),
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            ),
                            icon = {
                                Icon(
                                    imageVector = if (selected) t.selected else t.unselected,
                                    contentDescription = t.title
                                )
                            },
                            label = { Text(t.title) }
                        )
                    }
                }
            }
        ) { padding ->
            val modifier = Modifier.padding(padding).fillMaxSize()
            when (tab) {
                Tab.HEROES -> HeroesScreen(modifier, content.heroes, content.lanes)
                Tab.ITEMS -> ItemsScreen(modifier, content.items)
                Tab.SOCIAL -> Column(
                    modifier,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Groups,
                        contentDescription = null,
                        modifier = Modifier.size(56.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.height(16.dp))
                    Text("Sosyal bölüm yakında", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Haftalık 5v5 ve sıralama burada olacak.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                Tab.PROFILE -> ProfileScreen(
                    modifier = modifier,
                    themeMode = themeMode,
                    onThemeChange = { themeMode = it }
                )
            }
        }
    }
}
