package com.example.scrapy.ui.archive

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.TagSearchSection
import com.example.scrapy.model.ArchiveItem

@Composable
fun ArchiveScreen(
    modifier: Modifier = Modifier,
    archiveItems: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit,
    onEditItem: (ArchiveItem) -> Unit,
    onDeleteItem: (ArchiveItem) -> Unit
) {
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    val scheduleCount = archiveItems.count { item ->
        item.category == "schedule"
    }

    val wishlistCount = archiveItems.count { item ->
        item.category == "wishlist"
    }

    val studyCount = archiveItems.count { item ->
        item.category == "study"
    }

    val ideasCount = archiveItems.count { item ->
        item.category == "ideas"
    }

    if (selectedCategory == null) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(
                    start = 24.dp,
                    end = 24.dp,
                    top = 60.dp,
                    bottom = 24.dp
                )
        ) {
            Text(
                text = "Archive",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            TagSearchSection(
                items = archiveItems,
                onItemClick = onItemClick
            )

            Spacer(modifier = Modifier.height(20.dp))

            ArchiveCategoryButton(
                text = "schedule",
                count = scheduleCount,
                onClick = {
                    selectedCategory = "schedule"
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            ArchiveCategoryButton(
                text = "wishlist",
                count = wishlistCount,
                onClick = {
                    selectedCategory = "wishlist"
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            ArchiveCategoryButton(
                text = "study",
                count = studyCount,
                onClick = {
                    selectedCategory = "study"
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            ArchiveCategoryButton(
                text = "ideas",
                count = ideasCount,
                onClick = {
                    selectedCategory = "ideas"
                }
            )
        }
    } else {
        ArchiveCategoryScreen(
            category = selectedCategory!!,
            archiveItems = archiveItems,
            onBackClick = {
                selectedCategory = null
            },
            onItemClick = onItemClick,
            onEditItem = onEditItem,
            onDeleteItem = onDeleteItem,
            modifier = modifier
        )
    }
}

@Composable
fun ArchiveCategoryButton(
    text: String,
    count: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "${count}개",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}