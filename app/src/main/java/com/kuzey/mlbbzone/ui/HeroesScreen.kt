package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.item
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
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
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.data.HeroRole
import com.kuzey.mlbbzone.ui.theme.roleColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroesScreen(modifier: Modifier = Modifier, allHeroes: List<Hero>, lanes: List<String>) {
    var selectedRole by remember { mutableStateOf<HeroRole?>(null) }
    var selectedLane by remember { mutableStateOf<String?>(null) }
    var openHero by remember { mutableStateOf<Hero?>(null) }

    val heroes = allHeroes.filter { hero ->
        (selectedRole == null || hero.role == selectedRole) &&
            (selectedLane == null || selectedLane in hero.lanes)
    }

    Column(modifier) {
        ScreenHeader(title = "Karakterler", subtitle = "${heroes.size} karakter")

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp)
        ) {
            items(HeroRole.entries) { role ->
                FilterChip(
                    selected = selectedRole == role,
                    onClick = { selectedRole = if (selectedRole == role) null else role },
                    label = { Text(role.label) },
                    colors = androidx.compose.material3.FilterChipDefaults.filterChipColors(
                        selectedContainerColor = roleColor(role).copy(alpha = 0.25f),
                        selectedLabelColor = roleColor(role)
                    )
                )
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp)
        ) {
            items(lanes) { lane ->
                FilterChip(
                    selected = selectedLane == lane,
                    onClick = { selectedLane = if (selectedLane == lane) null else lane },
                    label = { Text(lane) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (heroes.isEmpty()) {
                item {
                    Text(
                        "Bu filtrelere uygun karakter yok.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 32.dp)
                    )
                }
            }
            items(heroes, key = { it.name }) { hero ->
                HeroCard(hero = hero, onClick = { openHero = hero })
            }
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
private fun HeroCard(hero: Hero, onClick: () -> Unit) {
    val tint = roleColor(hero.role)
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Artwork(
                imageUrl = hero.imageUrl,
                name = hero.name,
                tint = tint,
                dimen = 68.dp,
                shape = RoundedCornerShape(14.dp)
            )
            Spacer(Modifier.width(14.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    hero.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                RolePill(hero.role)
                Text(
                    hero.lanes.joinToString(" • "),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Icon(
                imageVector = Icons.Filled.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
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
            Artwork(
                imageUrl = hero.imageUrl,
                name = hero.name,
                tint = roleColor(hero.role),
                dimen = 96.dp,
                shape = RoundedCornerShape(20.dp)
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
    }
}
