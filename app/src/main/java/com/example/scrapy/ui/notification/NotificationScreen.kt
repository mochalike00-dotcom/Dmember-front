package com.example.scrapy.ui.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.data.remote.dto.NotificationResponseDto
import com.example.scrapy.data.remote.dto.ReminderType
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting

@Composable
fun NotificationScreen(
    modifier: Modifier = Modifier,
    notifications: List<NotificationResponseDto>,
    archiveItems: List<ArchiveItem>,
    notificationSetting: NotificationSetting,
    isLoading: Boolean,
    onNotificationRead: (Long) -> Unit,
    onItemClick: (ArchiveItem) -> Unit
) {
    val scheduleSettingText =
        if (notificationSetting.scheduleMode == "MANUAL") {
            "D-${notificationSetting.scheduleDaysBefore}"
        } else {
            "AI 추천"
        }

    val archiveSettingText =
        "D+${notificationSetting.archiveDaysAfter}"

    val scheduleNotifications = notifications.filter { notification ->
        notification.type == ReminderType.DEADLINE
    }

    val archiveNotifications = notifications.filter { notification ->
        notification.type == ReminderType.REMIND
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentPadding = PaddingValues(
            start = 27.dp,
            end = 27.dp,
            top = 32.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Spacer(
                modifier = Modifier.height(34.dp)
            )

            Text(
                text = "Notifications",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black
            )
        }

        item {
            Spacer(
                modifier = Modifier.height(22.dp)
            )
        }

        if (isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 40.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        } else {
            item {
                NotificationSectionHeader(
                    title = "schedule",
                    settingText = scheduleSettingText
                )
            }

            item {
                NotificationListContainer {
                    scheduleNotifications.forEach { notification ->
                        val archiveItem = archiveItems.firstOrNull { item ->
                            item.id.toLong() == notification.itemId
                        }

                        if (archiveItem != null) {
                            ScrapListItem(
                                item = archiveItem,
                                showUnreadDot = !notification.isRead,
                                onClick = {
                                    if (!notification.isRead) {
                                        onNotificationRead(notification.id)
                                    }

                                    onItemClick(archiveItem)
                                }
                            )
                        }
                    }
                }
            }

            item {
                Spacer(
                    modifier = Modifier.height(12.dp)
                )
            }

            item {
                NotificationSectionHeader(
                    title = "remind(wishlist / study / ideas)",
                    settingText = archiveSettingText
                )
            }

            item {
                NotificationListContainer {
                    archiveNotifications.forEach { notification ->
                        val archiveItem = archiveItems.firstOrNull { item ->
                            item.id.toLong() == notification.itemId
                        }

                        if (archiveItem != null) {
                            ScrapListItem(
                                item = archiveItem,
                                showUnreadDot = !notification.isRead,
                                onClick = {
                                    if (!notification.isRead) {
                                        onNotificationRead(notification.id)
                                    }

                                    onItemClick(archiveItem)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NotificationListContainer(
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 0.4.dp,
                color = Color.Black,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(19.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        content = content
    )
}

@Composable
fun NotificationSectionHeader(
    title: String,
    settingText: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Text(
            text = settingText,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
    }
}