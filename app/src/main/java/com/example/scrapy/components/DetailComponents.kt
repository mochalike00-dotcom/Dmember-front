package com.example.scrapy.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.scrapy.model.ArchiveItem

@Composable
fun DetailTopBar(
    createdAt: String,
    isEditing: Boolean,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(
            onClick = onBackClick,
            contentPadding = PaddingValues(0.dp)
        ) {
            Text("< Back")
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = createdAt,
            fontSize = 12.sp,
            color = Color.Gray.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.width(4.dp))

        if (!isEditing) {
            IconButton(
                onClick = onEditClick
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "상세 내용 수정",
                    tint = Color.Gray
                )
            }
        }
    }
}

@Composable
fun DetailTitleSection(
    title: String,
    category: String,
    deadline: String?,
    notificationDate: String?
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = title,
            modifier = Modifier.weight(1f),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        if (category == "schedule") {
            Spacer(modifier = Modifier.width(12.dp))

            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "마감일 ${deadline ?: "-"}",
                    fontSize = 12.sp,
                    color = Color.Gray.copy(alpha = 0.75f)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "알림 ${notificationDate ?: "OFF"}",
                    fontSize = 12.sp,
                    color = Color.Gray.copy(alpha = 0.65f)
                )
            }
        }
    }
}

@Composable
fun DetailTitleEditSection(
    title: String,
    onTitleChange: (String) -> Unit,
    category: String,
    date: String,
    onDateChange: (String) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = title,
            onValueChange = onTitleChange,
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text("제목")
            },
            singleLine = true
        )

        if (category == "schedule") {
            OutlinedTextField(
                value = date,
                onValueChange = onDateChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("마감일")
                },
                placeholder = {
                    Text("YYYY-MM-DD")
                },
                singleLine = true
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EditableDetailTags(
    tags: List<String>,
    isAddingTag: Boolean,
    newTag: String,
    onDeleteTag: (String) -> Unit,
    onAddButtonClick: () -> Unit,
    onNewTagChange: (String) -> Unit,
    onAddTag: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            tags.forEach { tag ->
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Row(
                        modifier = Modifier.padding(
                            start = 12.dp,
                            end = 4.dp,
                            top = 4.dp,
                            bottom = 4.dp
                        ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = tag,
                            fontSize = 13.sp
                        )

                        IconButton(
                            onClick = {
                                onDeleteTag(tag)
                            },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "태그 삭제",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            IconButton(
                onClick = onAddButtonClick
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "태그 추가"
                )
            }
        }

        if (isAddingTag) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = newTag,
                    onValueChange = onNewTagChange,
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text("새 태그")
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            onAddTag()
                        }
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                TextButton(
                    onClick = onAddTag,
                    enabled = newTag.isNotBlank()
                ) {
                    Text("추가")
                }
            }
        }
    }
}

@Composable
fun DetailImageSection(
    imageUrls: List<String>
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "Image",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (imageUrls.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "이미지 없음",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(imageUrls) { imageUrl ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "게시물 이미지",
                        modifier = Modifier
                            .width(280.dp)
                            .height(220.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
fun EditableTagChip(
    tag: String,
    onDeleteClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant
    ) {
        Row(
            modifier = Modifier.padding(
                start = 10.dp,
                end = 4.dp,
                top = 4.dp,
                bottom = 4.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "#$tag",
                fontSize = 13.sp
            )

            IconButton(
                onClick = onDeleteClick,
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "$tag 태그 삭제",
                    modifier = Modifier.size(14.dp)
                )
            }
        }
    }
}

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalLayoutApi::class
)
@Composable //리스트에서수정
fun EditArchiveItemDialog(
    item: ArchiveItem,
    onDismiss: () -> Unit,
    onSave: (ArchiveItem) -> Unit
) {
    var editedTitle by remember(item.id) {
        mutableStateOf(item.title)
    }

    var editedTags by remember(item.id) {
        mutableStateOf(item.tags)
    }

    var editedCategory by remember(item.id) {
        mutableStateOf(item.category)
    }

    var editedDate by remember(item.id) {
        mutableStateOf(item.date ?: "")
    }

    var categoryMenuExpanded by remember {
        mutableStateOf(false)
    }

    var isAddingTag by remember {
        mutableStateOf(false)
    }

    var newTag by remember {
        mutableStateOf(TextFieldValue(""))
    }

    val categories = listOf(
        "schedule",
        "wishlist",
        "study",
        "ideas"
    )

    val canSave =
        editedTitle.isNotBlank() &&
                (
                        editedCategory != "schedule" ||
                                editedDate.isNotBlank()
                        )

    fun addNewTag() {
        val trimmedTag = newTag.text
            .trim()
            .removePrefix("#")

        val isDuplicate = editedTags.any { existingTag ->
            existingTag.equals(
                trimmedTag,
                ignoreCase = true
            )
        }

        if (trimmedTag.isNotBlank() && !isDuplicate) {
            editedTags = editedTags + trimmedTag
        }

        newTag = TextFieldValue("")
        isAddingTag = false
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "게시물 수정",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = editedTitle,
                    onValueChange = { newTitle ->
                        editedTitle = newTitle
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("제목")
                    },
                    singleLine = true
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "태그",
                        fontWeight = FontWeight.SemiBold
                    )

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        editedTags.forEach { tag ->
                            EditableTagChip(
                                tag = tag,
                                onDeleteClick = {
                                    editedTags = editedTags.filterNot {
                                        it == tag
                                    }
                                }
                            )
                        }

                        Surface(
                            modifier = Modifier
                                .size(34.dp)
                                .clickable {
                                    isAddingTag = true
                                },
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Box(
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "태그 추가",
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }

                    if (isAddingTag) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = newTag,
                                onValueChange = { value ->
                                    newTag = value
                                },
                                modifier = Modifier.weight(1f),
                                placeholder = {
                                    Text("새 태그")
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        addNewTag()
                                    }
                                )
                            )

                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )

                            TextButton(
                                onClick = {
                                    addNewTag()
                                },
                                enabled = newTag.text.isNotBlank()
                            ) {
                                Text("추가")
                            }
                        }
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = categoryMenuExpanded,
                    onExpandedChange = {
                        categoryMenuExpanded = !categoryMenuExpanded
                    }
                ) {
                    OutlinedTextField(
                        value = editedCategory,
                        onValueChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        label = {
                            Text("카테고리")
                        },
                        readOnly = true,
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = categoryMenuExpanded
                            )
                        }
                    )

                    ExposedDropdownMenu(
                        expanded = categoryMenuExpanded,
                        onDismissRequest = {
                            categoryMenuExpanded = false
                        }
                    ) {
                        categories.forEach { category ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = category
                                    )
                                },
                                onClick = {
                                    editedCategory = category
                                    categoryMenuExpanded = false
                                }
                            )
                        }
                    }
                }
                if (editedCategory == "schedule") {
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = editedDate,
                        onValueChange = { value ->
                            editedDate = value
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("날짜")
                        },
                        placeholder = {
                            Text("YYYY-MM-DD")
                        },
                        singleLine = true
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSave(
                        item.copy(
                            title = editedTitle.trim(),
                            tags = editedTags,
                            category = editedCategory,
                            date = if (editedCategory == "schedule") {
                                editedDate.trim().ifBlank { null }
                            } else {
                                null
                            }
                        )
                    )
                },
                enabled = canSave
            ) {
                Text("저장")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("취소")
            }
        }
    )
}

@Composable
fun DeleteArchiveItemDialog(
    item: ArchiveItem,
    onDismiss: () -> Unit,
    onDelete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("게시물 삭제")
        },
        text = {
            Text(
                text = "\"${item.title}\" 게시물을 삭제하시겠습니까?"
            )
        },
        confirmButton = {
            TextButton(
                onClick = onDelete
            ) {
                Text(
                    text = "삭제",
                    color = MaterialTheme.colorScheme.error
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("취소")
            }
        }
    )
}
