package com.example.scrapy.ui.archive

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.DetailImageSection
import com.example.scrapy.components.DetailTitleEditSection
import com.example.scrapy.components.DetailTitleSection
import com.example.scrapy.components.DetailTopBar
import com.example.scrapy.components.EditableDetailTags
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting
import com.example.scrapy.util.calculateAiRecommendedDaysBefore
import com.example.scrapy.util.calculateScheduleNotificationDate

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
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 24.dp,
                bottom = 24.dp
            ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            DetailTopBar(
                createdAt = item.createdAt,
                isEditing = isEditing,
                onBackClick = onBackClick,
                onEditClick = {
                    isEditing = true
                }
            )
        }

        item {
            if (isEditing) {
                DetailTitleEditSection(
                    title = editedTitle,
                    onTitleChange = { value ->
                        editedTitle = value
                    },
                    category = item.category,
                    date = editedDate,
                    onDateChange = { value ->
                        editedDate = value
                    }
                )
            } else {
                DetailTitleSection(
                    title = item.title,
                    category = item.category,
                    deadline = item.date,
                    notificationDate = notificationDate
                )
            }
        }

        item {
            Text(
                text = "Summary",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            if (isEditing) {
                OutlinedTextField(
                    value = editedDescription,
                    onValueChange = { value ->
                        editedDescription = value
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 120.dp),
                    label = {
                        Text("요약")
                    }
                )
            } else {
                Text(
                    text = item.description,
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )
            }
        }

        item {
            DetailImageSection(
                imageUrls = item.imageUrls
            )
        }

        item {
            Text(
                text = "Tags",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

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
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.tags.forEach { tag ->
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = tag,
                                fontSize = 13.sp,
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 6.dp
                                )
                            )
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "URL",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.url,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (isEditing) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = {
                            cancelEditing()
                        }
                    ) {
                        Text("취소")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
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
                        },
                        enabled =
                            editedTitle.isNotBlank() &&
                                    (
                                            item.category != "schedule" ||
                                                    editedDate.isNotBlank()
                                            )
                    ) {
                        Text("저장")
                    }
                }
            }
        }
    }
}