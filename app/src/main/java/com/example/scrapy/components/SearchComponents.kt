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
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { value ->
                searchQuery = value
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text("태그 검색")
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "태그 검색"
                )
            },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(
                        onClick = {
                            searchQuery = ""
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "검색어 지우기"
                        )
                    }
                }
            }
        )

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