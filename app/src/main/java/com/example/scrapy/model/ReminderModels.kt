package com.example.scrapy.model
data class PersonalSchedule(
    val id: Long,
    val title: String,
    val date: String,
    val reminderDaysBefore: Int
)

data class PersonalScheduleReminder(
    val notificationId: Int,
    val schedule: PersonalSchedule,
    val notificationDate: String
)

data class ReminderItem(
    val notificationId: Int, //알림마다 고유한 Id 지정
    val archiveItem: ArchiveItem,
    val notificationDate: String
)
