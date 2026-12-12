package com.kuzey.mlbbzone.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.kuzey.mlbbzone.data.GameData
import com.kuzey.mlbbzone.data.Hero
import com.kuzey.mlbbzone.data.HeroRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeroesScreen(modifier: Modifier = Modifier) {
    var selectedRole by remember { mutableStateOf<HeroRole?>(null) }
    var selectedLane by remember { mutableStateOf<String?>(null) }
    var openHero by remember { mutableStateOf<Hero?>(null) }

    val heroes = GameData.heroes.filter { hero ->
        (selectedRole == null || hero.role == selectedRole) &&
            (selectedLane == null || selectedLane in hero.lanes)
    }

    Column(modifier) {
        Text(
            "Karakterler",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, top = 16.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
        ) {
            items(HeroRole.entries) { role ->
                FilterChip(
                    selected = selectedRole == role,
                    onClick = { selectedRole = if (selectedRole == role) null else role },
                    label = { Text(role.label) }
                )
            }
        }

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
        ) {
            items(GameData.allLanes) { lane ->
                FilterChip(
                    selected = selectedLane == lane,
                    onClick = { selectedLane = if (selectedLane == lane) null else lane },
                    label = { Text(lane) }
                )
            }
        }

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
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
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeroImage(hero = hero, size = 72)
            Spacer(Modifier.width(14.dp))
            Column {
                Text(hero.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    hero.role.label,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    hero.lanes.joinToString(" / "),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun HeroDetail(hero: Hero) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            HeroImage(hero = hero, size = 88)
            Spacer(Modifier.width(14.dp))
            Column {
                Text(hero.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(hero.role.label, color = MaterialTheme.colorScheme.primary)
                Text(hero.lanes.joinToString(" / "), style = MaterialTheme.typography.bodySmall)
            }
        }
        HorizontalDivider()
        Text("Pasif Özellik", fontWeight = FontWeight.Bold)
        Text(hero.passive)
        Text("Yetenekler", fontWeight = FontWeight.Bold)
        Text(hero.skills)
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun HeroImage(hero: Hero, size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center
    ) {
        if (hero.imageUrl != null) {
            AsyncImage(
                model = hero.imageUrl,
                contentDescription = hero.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(size.dp)
            )
        } else {
            Text(
                hero.name.first().toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
