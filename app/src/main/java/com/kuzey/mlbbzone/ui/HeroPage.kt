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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.kuzey.mlbbzone.data.GameData
import com.kuzey.mlbbzone.data.HeroAbility
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.ui.theme.roleColor

private val BuildGold = Color(0xFFE0B040)

/** Kahraman sayfası: afiş, portre, pasif/yetenekler, önerilen build, amblem ve Savaş Büyüsü. */
@Composable
fun HeroPage(hero: Hero, modifier: Modifier = Modifier, onBack: () -> Unit) {
    BackHandler(onBack = onBack)
    val itemByName = remember { GameData.items.associateBy { it.name } }
    val slug = remember(hero.name) {
        hero.name.lowercase().replace(Regex("[^a-z0-9]+"), "_").trim('_')
    }
    val tint = roleColor(hero.role)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Afiş: asset yoksa gradyan arka plan görünür
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(Brush.verticalGradient(listOf(tint.copy(alpha = 0.55f), Color.Transparent)))
        ) {
            AsyncImage(
                model = "file:///android_asset/banners/$slug.png",
                contentDescription = "${hero.name} afişi",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .padding(start = 12.dp, top = 12.dp)
                    .size(42.dp)
                    .background(Color.Black.copy(alpha = 0.45f), CircleShape)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Geri", tint = Color.White)
            }
        }

        Column(
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RingAvatar(
                    imageUrl = hero.imageUrl,
                    name = hero.name,
                    tint = tint,
                    dimen = 96.dp
                )
                Spacer(Modifier.width(16.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        hero.name,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.ExtraBold
                    )
                    RolePill(hero.role)
                    Text(
                        hero.lanes.joinToString(" • "),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (hero.abilities.isNotEmpty()) {
                SectionTitle("Pasif ve Yetenekler")
                AbilityPicker(hero.abilities)
            } else {
                SectionCard(title = "Pasif Özellik", body = hero.passive)
                SectionCard(title = "Yetenekler", body = hero.skills)
            }

            hero.build?.let { build ->
                SectionTitle("Önerilen Build")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    build.items.forEachIndexed { index, name ->
                        BuildItemCell(
                            index = index + 1,
                            name = name,
                            imageUrl = itemByName[name]?.imageUrl,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                SectionTitle("Amblemler")
                SectionCard(title = "Amblem Seti", body = build.emblem)

                SectionTitle("Savaş Büyüsü")
                Row(verticalAlignment = Alignment.CenterVertically) {
                    SpellIcon(imageUrl = itemByName[build.battleSpell]?.imageUrl)
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            build.battleSpell,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Önerilen",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(LocalBottomBarInset.current))
    }
}

@Composable
private fun AbilityPicker(abilities: List<HeroAbility>) {
    var selected by remember(abilities) { mutableStateOf(0) }
    val current = abilities[selected.coerceIn(0, abilities.lastIndex)]

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        abilities.forEachIndexed { index, ability ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.clickable { selected = index }
            ) {
                AsyncImage(
                    model = ability.icon,
                    contentDescription = ability.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .border(
                            width = if (index == selected) 2.5.dp else 1.dp,
                            color = if (index == selected) BuildGold else Color.White.copy(alpha = 0.25f),
                            shape = CircleShape
                        )
                )
                Text(
                    ability.slot,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (index == selected) BuildGold else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    val header = buildString {
        append(current.name)
        if (current.cooldown != null) append("  ·  ").append(current.cooldown)
    }
    SectionCard(
        title = "${current.slot}: $header",
        body = "${current.tags}\n\n${current.description}"
    )
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text.uppercase(),
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.ExtraBold,
        modifier = Modifier.padding(top = 8.dp)
    )
}

@Composable
private fun BuildItemCell(index: Int, name: String, imageUrl: String?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(modifier = Modifier.size(56.dp)) {
            AsyncImage(
                model = imageUrl,
                contentDescription = name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .border(1.5.dp, BuildGold, CircleShape)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(BuildGold),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "$index",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }
        Text(
            name,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun SpellIcon(imageUrl: String?) {
    AsyncImage(
        model = imageUrl,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .size(52.dp)
            .clip(CircleShape)
            .border(1.5.dp, BuildGold, CircleShape)
    )
}
