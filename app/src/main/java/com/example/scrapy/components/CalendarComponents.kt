package com.example.scrapy.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.R
import com.example.scrapy.util.createCalendarDays

@Composable
fun CalendarBox(
    monthTitle: String,
    year: Int,
    month: Int,
    selectedDay: String,
    scheduleDays: List<String>,
    onPreviousMonthClick: () -> Unit,
    onNextMonthClick: () -> Unit,
    onDayClick: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF3F3F3)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(
                horizontal = 14.dp,
                vertical = 16.dp
            )
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.left),
                    contentDescription = "이전 달",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(22.dp)
                        .clickable {
                            onPreviousMonthClick()
                        }
                )

                Text(
                    text = monthTitle,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )

                Icon(
                    painter = painterResource(R.drawable.right),
                    contentDescription = "다음 달",
                    tint = Color.Unspecified,
                    modifier = Modifier
                        .size(22.dp)
                        .clickable {
                            onNextMonthClick()
                        }
                )
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            WeekHeader()

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            CalendarGrid(
                year = year,
                month = month,
                selectedDay = selectedDay,
                scheduleDays = scheduleDays,
                onDayClick = onDayClick
            )
        }
    }
}

@Composable
fun WeekHeader() {
    val days = listOf("일", "월", "화", "수", "목", "금", "토")

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEach { day ->
            Text(
                text = day,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun CalendarGrid(
    year: Int,
    month: Int,
    selectedDay: String,
    scheduleDays: List<String>,
    onDayClick: (String) -> Unit
) {
    val calendarDays = remember(year, month) {
        createCalendarDays(year, month)
    }

    Column {
        calendarDays.chunked(7).forEach { week ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                week.forEach { day ->
                    CalendarDay(
                        day = day,
                        selected = day == selectedDay,
                        hasSchedule = scheduleDays.contains(day),
                        onClick = {
                            if (day.isNotEmpty()) {
                                onDayClick(day)
                            }
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun CalendarDay(
    day: String,
    selected: Boolean,
    hasSchedule: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .size(width = 36.dp, height = 48.dp)
            .clickable {
                if (day.isNotEmpty()) {
                    onClick()
                }
            },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(
                    color = if (selected && day.isNotEmpty()) Color.LightGray else Color.Transparent,
                    shape = RoundedCornerShape(50)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = day,
                fontSize = 14.sp,
                fontWeight = if (selected || hasSchedule) FontWeight.Bold else FontWeight.Normal
            )
        }

        if (hasSchedule) {
            Text(
                text = "•",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        } else {
            Text(
                text = " ",
                fontSize = 16.sp
            )
        }
    }
}
