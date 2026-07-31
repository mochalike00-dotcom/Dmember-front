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


