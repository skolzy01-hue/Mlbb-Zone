package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.data.HeroRole
import com.kuzey.mlbbzone.ui.theme.roleColor

/**
 * Başlık ve filtreler grid'in içinde olduğu için kaydırınca onlarla birlikte orantılı şekilde yukarı kayar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroesScreen(modifier: Modifier = Modifier, allHeroes: List<Hero>, lanes: List<String>) {
    var selectedRole by remember { mutableStateOf<HeroRole?>(null) }
    var selectedLane by remember { mutableStateOf<String?>(null) }
    var openHero by remember { mutableStateOf<Hero?>(null) }

    val heroes = remember(allHeroes, selectedRole, selectedLane) {
        allHeroes.filter { hero ->
            (selectedRole == null || hero.role == selectedRole) &&
                (selectedLane == null || selectedLane in hero.lanes)
        }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            ScreenHeader(title = "Karakterler", subtitle = "${heroes.size} karakter")
        }

        // Rol ve koridor çipleri tek öğede: aralarındaki boşluk burada sıkı tutuluyor.
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(vertical = 0.dp)
                ) {
                    item {
                        PillChip(
                            label = "Tümü",
                            selected = selectedRole == null,
                            onClick = { selectedRole = null }
                        )
                    }
                    items(HeroRole.entries) { role ->
                        PillChip(
                            label = role.label,
                            selected = selectedRole == role,
                            onClick = { selectedRole = if (selectedRole == role) null else role }
                        )
                    }
                }
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    contentPadding = PaddingValues(vertical = 0.dp)
                ) {
                    items(lanes) { lane ->
                        PillChip(
                            label = lane,
                            selected = selectedLane == lane,
                            onClick = { selectedLane = if (selectedLane == lane) null else lane }
                        )
                    }
                }
            }
        }

        if (heroes.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    "Bu filtrelere uygun karakter yok.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 32.dp)
                )
            }
        }

        items(heroes, key = { it.name }) { hero ->
            HeroTile(hero = hero, onClick = { openHero = hero })
        }
    }

    openHero?.let { hero ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { openHero = null },
            sheetState = sheetState
        ) {
            HeroDetail(hero)
        }
    }
}

@Composable
private fun HeroTile(hero: Hero, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        RingAvatar(
            imageUrl = hero.imageUrl,
            name = hero.name,
            tint = roleColor(hero.role),
            dimen = 64.dp
        )
        Text(
            hero.name,
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun HeroDetail(hero: Hero) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RingAvatar(
                imageUrl = hero.imageUrl,
                name = hero.name,
                tint = roleColor(hero.role),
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
        Spacer(Modifier.height(4.dp))
        SectionCard(title = "Pasif Özellik", body = hero.passive)
        SectionCard(title = "Yetenekler", body = hero.skills)
        hero.build?.let { build ->
            SectionCard(
                title = "Önerilen Dizilim",
                body = build.items.joinToString("\n") { "· $it" }
            )
            SectionCard(title = "Önerilen Amblem", body = build.emblem)
            SectionCard(title = "Önerilen Savaş Büyüsü", body = build.battleSpell)
        }
    }
}
