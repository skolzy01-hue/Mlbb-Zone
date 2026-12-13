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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kuzey.mlbbzone.data.Item

/**
 * Başlık ve kategori çipleri grid'in içinde olduğu için kaydırınca onlarla birlikte orantılı şekilde yukarı kayar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsScreen(modifier: Modifier = Modifier, allItems: List<Item>) {
    var openItem by remember { mutableStateOf<Item?>(null) }
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val categories = remember(allItems) { allItems.map { it.category }.distinct() }
    val grouped = remember(allItems, selectedCategory) {
        categories
            .filter { selectedCategory == null || it == selectedCategory }
            .map { cat -> cat to allItems.filter { it.category == cat } }
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(4),
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            ScreenHeader(title = "İtemler", subtitle = "${allItems.size} item")
        }

        item(span = { GridItemSpan(maxLineSpan) }) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                contentPadding = PaddingValues(vertical = 2.dp)
            ) {
                item {
                    PillChip(
                        label = "Tümü",
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null }
                    )
                }
                items(categories) { cat ->
                    PillChip(
                        label = cat,
                        accent = categoryColor(cat),
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = if (selectedCategory == cat) null else cat }
                    )
                }
            }
        }

        grouped.forEach { (category, group) ->
            item(key = "header-$category", span = { GridItemSpan(maxLineSpan) }) {
                Text(
                    "$category (${group.size})",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = categoryColor(category),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            items(group, key = { it.name }) { item ->
                ItemTile(item = item, onClick = { openItem = item })
            }
        }
    }

    openItem?.let { item ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { openItem = null },
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 20.dp, end = 20.dp, bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RingAvatar(
                        imageUrl = item.imageUrl,
                        name = item.name,
                        tint = MaterialTheme.colorScheme.secondary,
                        dimen = 72.dp
                    )
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(
                            item.name,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            item.category,
                            style = MaterialTheme.typography.labelLarge,
                            color = categoryColor(item.category)
                        )
                    }
                }
                Spacer(Modifier.height(4.dp))
                SectionCard(title = "Aktif", body = item.activeDesc)
                SectionCard(title = "Pasif", body = item.passiveDesc)
            }
        }
    }
}

@Composable
private fun ItemTile(item: Item, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        RingAvatar(
            imageUrl = item.imageUrl,
            name = item.name,
            tint = MaterialTheme.colorScheme.secondary,
            dimen = 64.dp
        )
        Text(
            item.name,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

/** Her item kategorisinin kendine ait rengi (başlık ve çip). */
private fun categoryColor(category: String): Color = when (category) {
    "Saldırı" -> Color(0xFFFF6B5B)
    "Büyü" -> Color(0xFF4FC3F7)
    "Savunma" -> Color(0xFF66BB6A)
    "Hareket" -> Color(0xFFFFB74D)
    else -> Color(0xFFB0B0B0)
}
