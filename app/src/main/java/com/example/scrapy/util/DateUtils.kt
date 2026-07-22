package com.example.scrapy.util

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit

fun formatScheduleDate(dateText: String?): String {
    if (dateText == null) return ""

    val date = LocalDate.parse(dateText)

    val dayOfWeekText = when (date.dayOfWeek) {
        DayOfWeek.MONDAY -> "월"
        DayOfWeek.TUESDAY -> "화"
        DayOfWeek.WEDNESDAY -> "수"
        DayOfWeek.THURSDAY -> "목"
        DayOfWeek.FRIDAY -> "금"
        DayOfWeek.SATURDAY -> "토"
        DayOfWeek.SUNDAY -> "일"
    }

    return "${date.year}.${date.monthValue.toString().padStart(2, '0')}.${date.dayOfMonth.toString().padStart(2, '0')}.($dayOfWeekText)"
}

fun calculateDDay(dateText: String?): String {
    if (dateText == null) {
        return ""
    }

    val targetDate = LocalDate.parse(dateText)
    val today = LocalDate.now()

    val diff = ChronoUnit.DAYS.between(today, targetDate)

    return when {
        diff > 0 -> "D-$diff"
        diff == 0L -> "D-Day"
        else -> "마감 지남"
    }
}

fun createCalendarDays(
    year: Int,
    month: Int
): List<String> {
    val yearMonth = YearMonth.of(year, month)

    val firstDayOfMonth = LocalDate.of(year, month, 1)
    val lastDay = yearMonth.lengthOfMonth()

    val firstDayOfWeek = firstDayOfMonth.dayOfWeek.value % 7

    val emptyDays = List(firstDayOfWeek) { "" }

    val days = (1..lastDay).map { day ->
        day.toString()
    }

    val totalDays = emptyDays + days

    val remainingEmptyDays = (7 - totalDays.size % 7) % 7

    return totalDays + List(remainingEmptyDays) { "" }
}

