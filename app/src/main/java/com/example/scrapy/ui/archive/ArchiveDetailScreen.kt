package com.example.scrapy.ui.archive

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.scrapy.components.EditableDetailTags
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting
import com.example.scrapy.util.calculateAiRecommendedDaysBefore
import com.example.scrapy.util.calculateScheduleNotificationDate
import com.example.scrapy.R


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArchiveDetailScreen(
    item: ArchiveItem,
    notificationSetting: NotificationSetting,
    onBackClick: () -> Unit,
    onSave: (ArchiveItem) -> Unit,
    modifier: Modifier = Modifier
) {
    var isEditing by remember(item.id) {
        mutableStateOf(false)
    }

    var editedTitle by remember(item.id) {
        mutableStateOf(item.title)
    }

    var editedDescription by remember(item.id) {
        mutableStateOf(item.description)
    }

    var editedDate by remember(item.id) {
        mutableStateOf(item.date ?: "")
    }

    var editedTags by remember(item.id) {
        mutableStateOf(item.tags)
    }

    var isAddingTag by remember {
        mutableStateOf(false)
    }

    var newTag by remember {
        mutableStateOf("")
    }

    val notificationDate =
        if (
            item.category == "schedule" &&
            item.date != null
        ) {
            val daysBefore =
                if (notificationSetting.scheduleMode == "MANUAL") {
                    notificationSetting.scheduleDaysBefore
                } else {
                    calculateAiRecommendedDaysBefore(
                        createdAt = item.createdAt,
                        deadline = item.date
                    )
                }

            calculateScheduleNotificationDate(
                deadline = item.date,
                daysBefore = daysBefore
            )
        } else {
            null
        }

    fun cancelEditing() {
        editedTitle = item.title
        editedDescription = item.description
        editedDate = item.date ?: ""
        editedTags = item.tags
        newTag = ""
        isAddingTag = false
        isEditing = false
    }

    fun addNewTag() {
        val trimmedTag = newTag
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

        newTag = ""
        isAddingTag = false
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(
                start = 27.dp,
                end = 27.dp,
                top = 32.dp,
                bottom = 24.dp
            ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Spacer(
                modifier = Modifier.height(34.dp)
            )

            Text(
                text = "Archive",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )
        }

        // 제목 영역
        item {
            Spacer(
                modifier = Modifier.height(32.dp)
            )
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // 왼쪽: 뒤로가기 + 카테고리
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.arrow_icon),
                            contentDescription = "뒤로가기",
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(22.dp)
                                .clickable {
                                    onBackClick()
                                }
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                        Text(
                            text = item.category,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                    }

                    Spacer(
                        modifier = Modifier.weight(1f)
                    )

                    // 오른쪽만 제목 바에 더 가깝게 내림
                    Row(
                        modifier = Modifier.offset(y = 20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "저장일: ${item.createdAt.replace("-", ".")}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Icon(
                            painter = painterResource(R.drawable.edit_icon),
                            contentDescription = "수정",
                            tint = Color.Black,
                            modifier = Modifier
                                .size(20.dp)
                                .clickable {
                                    isEditing = true
                                }
                        )
                    }
                }

// 왼쪽 영역과 제목 바 사이의 기존 여백 유지
                Spacer(
                    modifier = Modifier.height(6.dp)
                )


                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                // 제목 회색 바
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .background(
                            color = Color(0xFFE9E9E9),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "제목",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.width(18.dp)
                    )

                    if (isEditing) {
                        BasicTextField(
                            value = editedTitle,
                            onValueChange = { value ->
                                editedTitle = value
                            },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Text(
                            text = item.title,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                if (isEditing && item.category == "schedule") {
                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp)
                            .background(
                                color = Color(0xFFE9E9E9),
                                shape = RoundedCornerShape(10.dp)
                            )
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "마감일",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )

                        Spacer(
                            modifier = Modifier.width(16.dp)
                        )

                        BasicTextField(
                            value = editedDate,
                            onValueChange = { value ->
                                editedDate = value
                            },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            ),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // 요약 + 이미지 통합 박스
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFE9E9E9),
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(14.dp)
            ) {
                if (isEditing) {
                    BasicTextField(
                        value = editedDescription,
                        onValueChange = { value ->
                            editedDescription = value
                        },
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black,
                            lineHeight = 21.sp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 100.dp),
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (editedDescription.isBlank()) {
                                    Text(
                                        text = "게시물 내용을 입력하세요",
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color.Black.copy(alpha = 0.3f),
                                        lineHeight = 21.sp
                                    )
                                }

                                innerTextField()
                            }
                        }
                    )
                } else {
                    Text(
                        text = item.description,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        lineHeight = 21.sp
                    )
                }

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                if (item.imageUrls.isNotEmpty()) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(
                            items = item.imageUrls
                        ) { imageUrl ->
                            AsyncImage(
                                model = imageUrl,
                                contentDescription = "게시물 이미지",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .width(250.dp)
                                    .height(180.dp)
                                    .clip(
                                        RoundedCornerShape(6.dp)
                                    )
                            )
                        }
                    }
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .background(
                                color = Color(0xFFD9D9D9),
                                shape = RoundedCornerShape(0.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "이미지 없음",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Gray
                        )
                    }
                }
            }
        }

        // 태그
        item {
            if (isEditing) {
                EditableDetailTags(
                    tags = editedTags,
                    isAddingTag = isAddingTag,
                    newTag = newTag,
                    onDeleteTag = { tag ->
                        editedTags = editedTags - tag
                    },
                    onAddButtonClick = {
                        isAddingTag = true
                    },
                    onNewTagChange = { value ->
                        newTag = value
                    },
                    onAddTag = {
                        addNewTag()
                    }
                )
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    item.tags.forEach { tag ->
                        Box(
                            modifier = Modifier
                                .background(
                                    color = Color(0xFFE9E9E9),
                                    shape = RoundedCornerShape(20.dp)
                                )
                                .padding(
                                    horizontal = 10.dp,
                                    vertical = 4.dp
                                )
                        ) {
                            Text(
                                text = tag,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }

        // URL 회색 바
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp)
                    .background(
                        color = Color(0xFFE9E9E9),
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "(URL)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )

                Spacer(
                    modifier = Modifier.width(18.dp)
                )

                Text(
                    text = item.url,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        if (isEditing) {
            item {
                val canSave =
                    editedTitle.isNotBlank() &&
                            (
                                    item.category != "schedule" ||
                                            editedDate.isNotBlank()
                                    )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "취소",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Red,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable {
                                cancelEditing()
                            }
                            .padding(6.dp)
                    )

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    Text(
                        text = "저장",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (canSave) {
                            Color.Black
                        } else {
                            Color.Gray
                        },
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable(enabled = canSave) {
                                val updatedItem = item.copy(
                                    title = editedTitle.trim(),
                                    description = editedDescription.trim(),
                                    tags = editedTags,
                                    date = if (item.category == "schedule") {
                                        editedDate.trim().ifBlank { null }
                                    } else {
                                        item.date
                                    }
                                )

                                onSave(updatedItem)
                                isEditing = false
                            }
                            .padding(6.dp)
                    )
                }
            }
        }
    }
}

