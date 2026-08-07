package com.example.scrapy.ui.archive

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.components.TagSearchSection
import com.example.scrapy.model.ArchiveItem
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.example.scrapy.R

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
                end = 24.dp
            ),
        contentPadding = PaddingValues(
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "Archive",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )
        }

        item {
            Spacer(
                modifier = Modifier.height(32.dp)
            )

            Icon(
                painter = painterResource(R.drawable.arrow_icon),
                contentDescription = "뒤로가기",
                tint = Color.Unspecified,
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        onBackClick()
                    }
            )
        }

        item {
            Text(
                text = category,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Spacer(
                modifier = Modifier.height(10.dp)
            )
        }


        item {
            TagSearchSection(
                items = filteredItems,
                onItemClick = onItemClick
            )
            Spacer(
                modifier = Modifier.height(16.dp)
            )
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    width = 0.4.dp,
                    color = Color.Black
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(19.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    filteredItems.forEach { item ->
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
        }
    }
}
