package com.example.scrapy.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.model.ArchiveItem
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight


//태그검색시단어중일부만입력해도검색가능하게하는함수
fun filterItemsByTag(
    items: List<ArchiveItem>,
    query: String
): List<ArchiveItem> {
    val normalizedQuery = query
        .trim()
        .removePrefix("#")

    if (normalizedQuery.isBlank()) {
        return emptyList()
    }

    return items.filter { item ->
        item.tags.any { tag ->
            tag
                .removePrefix("#")
                .contains(
                    normalizedQuery,
                    ignoreCase = true
                )
        }
    }
}

@Composable
fun TagSearchSection(
    items: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }

    val searchResults = remember(
        items,
        searchQuery
    ) {
        filterItemsByTag(
            items = items,
            query = searchQuery
        )
    }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BasicTextField(
                value = searchQuery,
                onValueChange = { value ->
                    searchQuery = value
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 15.sp,
                    color = Color.Black
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .background(
                        color = Color(0xFFE9E9E9),
                        shape = RoundedCornerShape(7.dp)
                    ),
                decorationBox = { innerTextField ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (searchQuery.isEmpty()) {
                                Text(
                                    text = "검색할 태그를 입력하세요",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Gray
                                )
                            }

                            innerTextField()
                        }

                        if (searchQuery.isNotBlank()) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "검색어 지우기",
                                tint = Color.Black,
                                modifier = Modifier
                                    .size(18.dp)
                                    .clickable {
                                        searchQuery = ""
                                    }
                            )
                        }
                    }
                }
            )

            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "태그 검색",
                tint = Color.Black,
                modifier = Modifier
                    .size(40.dp)
                    .clickable {
                        // 검색 버튼을 눌렀을 때 실행할 코드
                    }
            )
        }


        if (searchQuery.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))

            if (searchResults.isEmpty()) {
                Text(
                    text = "일치하는 태그의 게시물이 없습니다.",
                    modifier = Modifier.padding(vertical = 12.dp),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                searchResults.forEach { item ->
                    ScrapListItem(
                        item = item,
                        onClick = {
                            onItemClick(item)
                        }
                    )

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}