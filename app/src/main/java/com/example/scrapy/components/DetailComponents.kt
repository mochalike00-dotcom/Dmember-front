package com.example.scrapy.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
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
        modifier = Modifier.fillMaxWidth()
    ) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            tags.forEach { tag ->
                Row(
                    modifier = Modifier
                        .background(
                            color = Color(0xFFE9E9E9),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(
                            start = 10.dp,
                            end = 7.dp,
                            top = 4.dp,
                            bottom = 4.dp
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = tag,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.width(5.dp)
                    )

                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "태그 삭제",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(16.dp)
                            .clickable {
                                onDeleteTag(tag)
                            }
                    )
                }
            }

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "태그 추가",
                tint = Color.Black,
                modifier = Modifier
                    .size(27.dp)
                    .clickable {
                        onAddButtonClick()
                    }
                    .padding(2.dp)
            )
        }

        if (isAddingTag) {
            Spacer(
                modifier = Modifier.height(8.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = newTag,
                    onValueChange = onNewTagChange,
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            if (newTag.isNotBlank()) {
                                onAddTag()
                            }
                        }
                    ),
                    textStyle = TextStyle(
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    ),
                    modifier = Modifier
                        .widthIn(min = 100.dp, max = 180.dp)
                        .height(34.dp),
                    decorationBox = { innerTextField ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    color = Color(0xFFE9E9E9),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(horizontal = 10.dp),
                            contentAlignment = Alignment.CenterStart
                        ) {
                            if (newTag.isBlank()) {
                                Text(
                                    text = "새 태그",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Black.copy(alpha = 0.3f)
                                )
                            }

                            innerTextField()
                        }
                    }
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    text = "추가",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (newTag.isNotBlank()) {
                        Color.Black
                    } else {
                        Color.Black.copy(alpha = 0.3f)
                    },
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .clickable(
                            enabled = newTag.isNotBlank()
                        ) {
                            onAddTag()
                        }
                        .padding(
                            horizontal = 4.dp,
                            vertical = 5.dp
                        )
                )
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
@Composable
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

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 26.dp),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 18.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 제목
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .background(
                            color = Color(0xFFE9E9E9),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )
                    Text(
                        text = "제목",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    BasicTextField(
                        value = editedTitle,
                        onValueChange = { value ->
                            editedTitle = value
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                // 태그 목록
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(7.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    editedTags.forEach { tag ->
                        Row(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFE9E9E9),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(
                                    start = 10.dp,
                                    end = 7.dp,
                                    top = 5.dp,
                                    bottom = 5.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = tag,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            )

                            Spacer(
                                modifier = Modifier.width(5.dp)
                            )

                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "태그 삭제",
                                tint = Color.Black,
                                modifier = Modifier
                                    .size(15.dp)
                                    .clickable {
                                        editedTags = editedTags.filterNot {
                                            it == tag
                                        }
                                    }
                            )
                        }
                    }

                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "태그 추가",
                        tint = Color.Black,
                        modifier = Modifier
                            .size(26.dp)
                            .clickable {
                                isAddingTag = true
                            }
                            .padding(2.dp)
                    )
                }

                // 새 태그 입력
                if (isAddingTag) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        BasicTextField(
                            value = newTag,
                            onValueChange = { value ->
                                newTag = value
                            },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(
                                imeAction = ImeAction.Done
                            ),
                            keyboardActions = KeyboardActions(
                                onDone = {
                                    addNewTag()
                                }
                            ),
                            textStyle = TextStyle(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(38.dp),
                            decorationBox = { innerTextField ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            color = Color(0xFFE9E9E9),
                                            shape = RoundedCornerShape(6.dp)
                                        )
                                        .padding(horizontal = 10.dp),
                                    contentAlignment = Alignment.CenterStart
                                ) {
                                    if (newTag.text.isBlank()) {
                                        Text(
                                            text = "새 태그",
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.Black.copy(alpha = 0.3f)
                                        )
                                    }

                                    innerTextField()
                                }
                            }
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        Text(
                            text = "추가",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (newTag.text.isNotBlank()) {
                                Color.Black
                            } else {
                                Color.Black.copy(alpha = 0.3f)
                            },
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier
                                .clickable(
                                    enabled = newTag.text.isNotBlank()
                                ) {
                                    addNewTag()
                                }
                                .padding(5.dp)
                        )
                    }
                }

                // 카테고리 + 날짜
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ExposedDropdownMenuBox(
                        expanded = categoryMenuExpanded,
                        onExpandedChange = {
                            categoryMenuExpanded = !categoryMenuExpanded
                        }
                    ) {
                        Row(
                            modifier = Modifier
                                .menuAnchor()
                                .background(
                                    color = Color(0xFFE9E9E9),
                                    shape = RoundedCornerShape(10.dp)
                                )
                                .clickable {
                                    categoryMenuExpanded = true
                                }
                                .padding(
                                    horizontal = 12.dp,
                                    vertical = 7.dp
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = editedCategory,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            )

                            Spacer(
                                modifier = Modifier.width(5.dp)
                            )

                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = categoryMenuExpanded
                            )
                        }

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
                                            text = category,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Medium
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
                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        BasicTextField(
                            value = editedDate,
                            onValueChange = { value ->
                                editedDate = value
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black,
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier
                                .width(126.dp)
                                .height(36.dp),
                            decorationBox = { innerTextField ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            color = Color(0xFFE9E9E9),
                                            shape = RoundedCornerShape(10.dp)
                                        )
                                        .padding(horizontal = 9.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (editedDate.isBlank()) {
                                        Text(
                                            text = "YYYY-MM-DD",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Medium,
                                            color = Color.Black.copy(alpha = 0.3f)
                                        )
                                    }

                                    innerTextField()
                                }
                            }
                        )
                    }
                }

                // 취소 / 저장
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "취소",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable {
                                onDismiss()
                            }
                            .padding(6.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Text(
                        text = "저장",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (canSave) {
                            Color.Black
                        } else {
                            Color.Black.copy(alpha = 0.3f)
                        },
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable(enabled = canSave) {
                                onSave(
                                    item.copy(
                                        title = editedTitle.trim(),
                                        tags = editedTags,
                                        category = editedCategory,
                                        date = if (
                                            editedCategory == "schedule"
                                        ) {
                                            editedDate
                                                .trim()
                                                .ifBlank { null }
                                        } else {
                                            null
                                        }
                                    )
                                )
                            }
                            .padding(6.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DeleteArchiveItemDialog(
    item: ArchiveItem,
    onDismiss: () -> Unit,
    onDelete: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 27.dp)
                .border(
                    width = 0.4.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(10.dp)
                ),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "게시물을 삭제하시겠습니까?",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 20.dp,
                            vertical = 64.dp
                        )
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(
                            color = Color(0xFFE9E9E9)
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                onDelete()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "예",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    }

                    VerticalDivider(
                        modifier = Modifier
                            .fillMaxHeight(),
                        thickness = 0.4.dp,
                        color = Color.Black
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                onDismiss()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "아니요",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Red
                        )
                    }
                }
            }
        }
    }
}
