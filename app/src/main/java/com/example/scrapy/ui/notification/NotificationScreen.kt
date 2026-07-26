package com.example.scrapy.ui.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting
import com.example.scrapy.model.PersonalSchedule
import com.example.scrapy.model.PersonalScheduleReminder
import com.example.scrapy.model.ReminderItem
import com.example.scrapy.util.calculateAiRecommendedDaysBefore
import com.example.scrapy.util.calculateArchiveNotificationDate
import com.example.scrapy.util.calculatePersonalScheduleNotificationDate
import com.example.scrapy.util.calculateScheduleNotificationDate
import com.example.scrapy.util.hasNotificationArrived


@Composable
fun NotificationScreen(
    modifier: Modifier = Modifier,
    archiveItems: List<ArchiveItem>,
    personalSchedules: List<PersonalSchedule>,
    notificationSetting: NotificationSetting,
    readNotificationIds: Set<Int>,
    onNotificationRead: (Int) -> Unit,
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

    val scheduleReminders = archiveItems
        .filter { item ->
            item.category == "schedule"
        }
        .map { item ->
            val daysBefore =
                if (notificationSetting.scheduleMode == "MANUAL") {
                    notificationSetting.scheduleDaysBefore
                } else {
                    calculateAiRecommendedDaysBefore(
                        createdAt = item.createdAt,
                        deadline = item.date
                    )
                }

            ReminderItem(
                notificationId = item.id * 10 + 1,
                archiveItem = item,
                notificationDate =
                    calculateScheduleNotificationDate(
                        deadline = item.date,
                        daysBefore = daysBefore
                    )
            )
        }

    val personalScheduleReminders = personalSchedules.map { schedule ->
        PersonalScheduleReminder(
            notificationId = schedule.id,
            schedule = schedule,
            notificationDate = calculatePersonalScheduleNotificationDate(
                scheduleDate = schedule.date,
                daysBefore = schedule.reminderDaysBefore
            )
        )
    }


    val archiveReminders = archiveItems
        .filter { item ->
            item.category == "wishlist" ||
                    item.category == "study" ||
                    item.category == "ideas"
        }
        .map { item ->
            ReminderItem(
                notificationId = item.id * 10 + 2,
                archiveItem = item,
                notificationDate = calculateArchiveNotificationDate(
                    createdAt = item.createdAt,
                    daysAfter = notificationSetting.archiveDaysAfter
                )
            )
        }

    val arrivedScheduleReminders = scheduleReminders
        .filter { reminder ->
            hasNotificationArrived(
                notificationDate = reminder.notificationDate
            )
        }

    val arrivedArchiveReminders = archiveReminders
        .filter { reminder ->
            hasNotificationArrived(
                notificationDate = reminder.notificationDate
            )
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
        // 상단 제목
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

        // schedule 섹션 헤더
        item {
            NotificationSectionHeader(
                title = "schedule",
                settingText = scheduleSettingText
            )
        }

        // schedule 알림 목록
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 0.4.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(19.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                arrivedScheduleReminders.forEach { reminder ->
                    ScrapListItem(
                        item = reminder.archiveItem,
                        showUnreadDot =
                            reminder.notificationId !in readNotificationIds,
                        onClick = {
                            onNotificationRead(reminder.notificationId)
                            onItemClick(reminder.archiveItem)
                        }
                    )
                }
                personalScheduleReminders.forEach { reminder ->
                    PersonalScheduleNotificationItem(
                        reminder = reminder,
                        showUnreadDot =
                            reminder.notificationId !in readNotificationIds,
                        onClick = {
                            onNotificationRead(reminder.notificationId)
                        }
                    )
                }
            }
        }
        item {
            Spacer(
                modifier = Modifier.height(12.dp)
            )
        }

        // wishlist / study / ideas 섹션 헤더
        item {
            NotificationSectionHeader(
                title = "remind(wishlist / study / ideas)",
                settingText = archiveSettingText
            )
        }

        // archive 알림 목록
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        width = 0.4.dp,
                        color = Color.Black,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(19.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                arrivedArchiveReminders.forEach { reminder ->
                    ScrapListItem(
                        item = reminder.archiveItem,
                        showUnreadDot =
                            reminder.notificationId !in readNotificationIds,
                        onClick = {
                            onNotificationRead(reminder.notificationId)
                            onItemClick(reminder.archiveItem)
                        }
                    )
                }
            }
        }
    }
}

@Composable //개인일정알림UI
fun PersonalScheduleNotificationItem(
    reminder: PersonalScheduleReminder,
    showUnreadDot: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 24.dp)
            ) {
                Text(
                    text = reminder.schedule.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "개인 일정 · ${reminder.schedule.date}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = "알림일 ${reminder.notificationDate} · D-${reminder.schedule.reminderDaysBefore}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (showUnreadDot) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(8.dp)
                        .background(
                            color = Color.Red,
                            shape = CircleShape
                        )
                )
            }
        }
    }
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