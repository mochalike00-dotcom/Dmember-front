package com.example.scrapy.ui.archive

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.graphics.Color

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
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(
                    horizontal = 27.dp,
                    vertical = 32.dp
                )
        ) {
            Spacer(
                modifier = Modifier.height(34.dp)
            )

            Text(
                text = "Archive",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )

            Spacer(
                modifier = Modifier.height(39.dp)
            )

            TagSearchSection(
                items = archiveItems,
                onItemClick = onItemClick
            )

            Spacer(
                modifier = Modifier.height(31.dp)
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(26.dp)
            ) {
                ArchiveCategoryButton(
                    text = "schedule",
                    count = scheduleCount,
                    onClick = {
                        selectedCategory = "schedule"
                    }
                )

                ArchiveCategoryButton(
                    text = "wishlist",
                    count = wishlistCount,
                    onClick = {
                        selectedCategory = "wishlist"
                    }
                )

                ArchiveCategoryButton(
                    text = "study",
                    count = studyCount,
                    onClick = {
                        selectedCategory = "study"
                    }
                )

                ArchiveCategoryButton(
                    text = "ideas",
                    count = ideasCount,
                    onClick = {
                        selectedCategory = "ideas"
                    }
                )
            }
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
            .height(74.dp)
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF3F3F3)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 16.dp,
                    end = 16.dp
                ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Spacer(
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "${count}개",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }
    }
}