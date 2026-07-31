package com.example.scrapy.data.mapper

import com.example.scrapy.data.remote.dto.ScheduleResponseDto
import com.example.scrapy.model.PersonalSchedule

fun ScheduleResponseDto.toPersonalSchedule(): PersonalSchedule {
    val daysBefore = if (remindAt != null) {
        val due = java.time.LocalDateTime.parse(dueDate)
        val remind = java.time.LocalDateTime.parse(remindAt)

        java.time.temporal.ChronoUnit.DAYS
            .between(
                remind.toLocalDate(),
                due.toLocalDate()
            )
            .toInt()
    } else {
        0
    }

    return PersonalSchedule(
        id = id,
        title = title,
        date = dueDate.substringBefore("T"),
        reminderDaysBefore = daysBefore
    )
}