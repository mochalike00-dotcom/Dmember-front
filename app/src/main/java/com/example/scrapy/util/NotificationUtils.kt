package com.example.scrapy.util

import java.time.LocalDate
import java.time.temporal.ChronoUnit

//개인일정의실제알림날짜계산함수
fun calculatePersonalScheduleNotificationDate(
    scheduleDate: String,
    daysBefore: Int
): String {
    return try {
        LocalDate
            .parse(scheduleDate)
            .minusDays(daysBefore.toLong())
            .toString()
    } catch (e: Exception) {
        "날짜 오류"
    }
}

//creatAt D-n 계산 함수
fun calculateScheduleNotificationDate(
    deadline: String?,
    daysBefore: Int
): String {
    if (deadline == null) {
        return ""
    }

    val targetDate = LocalDate.parse(deadline)
    val notificationDate = targetDate.minusDays(daysBefore.toLong())

    return notificationDate.toString()
}
//createdAt D+n계산함수
fun calculateArchiveNotificationDate(
    createdAt: String,
    daysAfter: Int
): String {
    val savedDate = LocalDate.parse(createdAt)
    val notificationDate = savedDate.plusDays(daysAfter.toLong())

    return notificationDate.toString()
}

fun calculateAiRecommendedDaysBefore(
    createdAt: String,
    deadline: String?
): Int {
    if (deadline.isNullOrBlank()) {
        return 0
    }

    return try {
        val createdDate = LocalDate.parse(createdAt)
        val deadlineDate = LocalDate.parse(deadline)

        val totalDays = ChronoUnit.DAYS.between(
            createdDate,
            deadlineDate
        )

        when {
            totalDays >= 30 -> 7
            totalDays >= 14 -> 5
            totalDays >= 7 -> 3
            totalDays >= 3 -> 1
            else -> 0
        }
    } catch (e: Exception) {
        0
    }
}

fun hasNotificationArrived(
    notificationDate: String,
    today: LocalDate = LocalDate.now()
): Boolean {
    return try {
        val date = LocalDate.parse(notificationDate)

        date.isBefore(today) || date.isEqual(today)
    } catch (e: Exception) {
        false
    }
}
