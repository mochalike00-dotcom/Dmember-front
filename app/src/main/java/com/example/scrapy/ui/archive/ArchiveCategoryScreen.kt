package com.example.scrapy.ui.archive

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.components.TagSearchSection
import com.example.scrapy.model.ArchiveItem

@Composable
fun ArchiveCategoryScreen(
    category: String,
    archiveItems: List<ArchiveItem>,
    onBackClick: () -> Unit,
    onItemClick: (ArchiveItem) -> Unit,
    onEditItem: (ArchiveItem) -> Unit,
    onDeleteItem: (ArchiveItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredItems = archiveItems
        .filter { item ->
            item.category == category
        }
        .let { items ->
            if (category == "schedule") {
                items.sortedBy { item ->
                    item.date
                }
            } else {
                items.sortedByDescending { item ->
                    item.createdAt
                }
            }
        }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 60.dp,
                bottom = 24.dp
            ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "< $category",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    onBackClick()
                }
            )
        }

        item {
            TagSearchSection(
                items = filteredItems,
                onItemClick = onItemClick
            )
        }

        items(
            items = filteredItems,
            key = { item -> item.id }
        ) { item ->
            ScrapListItem(
                item = item,
                showEditActions = true,
                onClick = {
                    onItemClick(item)
                },
                onEditClick = {
                    onEditItem(item)
                },
                onDeleteClick = {
                    onDeleteItem(item)
                }
            )
        }
    }
}
