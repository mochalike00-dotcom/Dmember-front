package com.example.scrapy.ui.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.scrapy.components.CalendarBox
import com.example.scrapy.components.ScrapListItem
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.PersonalSchedule
import java.time.LocalDate

@Composable
fun CalendarScreen(
    modifier: Modifier = Modifier,
    archiveItems: List<ArchiveItem>,
    personalSchedules: List<PersonalSchedule>,
    onAddPersonalSchedule: (
        title: String,
        date: String,
        reminderDaysBefore: Int
    ) -> Unit,
    onItemClick: (ArchiveItem) -> Unit
)  {
    val today = LocalDate.now()

    var selectedDay by remember {mutableStateOf(today.dayOfMonth.toString())}
    var currentYear by remember {mutableStateOf(today.year)}
    var currentMonth by remember {mutableStateOf(today.monthValue)}

    var showAddScheduleDialog by remember { //팝업여는상태추가
        mutableStateOf(false)
    }

    val currentMonthTitle = "${currentYear}년 ${currentMonth}월"

    val scheduleItems = archiveItems.filter { item ->
        item.category == "schedule" && item.date != null
    }
    val formattedMonth = currentMonth.toString().padStart(2, '0')
    val currentMonthPrefix = "$currentYear-$formattedMonth-"

    val archiveScheduleDays = scheduleItems
        .filter { item ->
            item.date?.startsWith(currentMonthPrefix) == true
        }
        .mapNotNull { item ->
            item.date
                ?.substringAfterLast("-")
                ?.removePrefix("0")
        }

    val personalScheduleDays = personalSchedules
        .filter { schedule ->
            schedule.date.startsWith(currentMonthPrefix)
        }
        .map { schedule ->
            schedule.date
                .substringAfterLast("-")
                .removePrefix("0")
        }

    val scheduleDays =
        (archiveScheduleDays + personalScheduleDays).distinct()

    val formattedDay = selectedDay.padStart(2, '0')

    fun moveToPreviousMonth() {
        if (currentMonth == 1) {
            currentYear -= 1
            currentMonth = 12
        } else {
            currentMonth -= 1
        }

        selectedDay = "1"
    }

    fun moveToNextMonth() {
        if (currentMonth == 12) {
            currentYear += 1
            currentMonth = 1
        } else {
            currentMonth += 1
        }

        selectedDay = "1"
    }

    val selectedDate = "$currentYear-$formattedMonth-$formattedDay"

    val selectedScheduleItems = scheduleItems.filter { item ->
        item.date == selectedDate
    }

    val selectedPersonalSchedules = personalSchedules.filter { schedule ->
        schedule.date == selectedDate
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
                text = "Calendar",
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

        // 달력
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 0.dp
                )
            ) {
                CalendarBox(
                    monthTitle = currentMonthTitle,
                    year = currentYear,
                    month = currentMonth,
                    selectedDay = selectedDay,
                    scheduleDays = scheduleDays,
                    onPreviousMonthClick = {
                        moveToPreviousMonth()
                    },
                    onNextMonthClick = {
                        moveToNextMonth()
                    },
                    onDayClick = { day ->
                        selectedDay = day
                    }
                )
            }
        }

        item {
            Spacer(
                modifier = Modifier.height(4.dp)
            )
        }

        // 선택 날짜 + 일정 추가
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedDate,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )

                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "개인 일정 추가",
                    tint = Color.Black,
                    modifier = Modifier
                        .size(22.dp)
                        .clickable {
                            showAddScheduleDialog = true
                        }
                )
            }
        }

        // 스크랩 일정과 개인 일정 전체를 하나의 테두리로 감싸기
        if (
            selectedScheduleItems.isNotEmpty() ||
            selectedPersonalSchedules.isNotEmpty()
        ) {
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
                    selectedScheduleItems.forEach { scheduleItem ->
                        ScrapListItem(
                            item = scheduleItem,
                            onClick = {
                                onItemClick(scheduleItem)
                            }
                        )
                    }

                    selectedPersonalSchedules.forEach { schedule ->
                        PersonalScheduleListItem(
                            schedule = schedule
                        )
                    }
                }
            }
        }
    }
    if (showAddScheduleDialog) {
        AddPersonalScheduleDialog(
            selectedDate = selectedDate,
            onDismiss = {
                showAddScheduleDialog = false
            },
            onAdd = { title, reminderDaysBefore ->
                onAddPersonalSchedule(
                    title,
                    selectedDate,
                    reminderDaysBefore
                )

                showAddScheduleDialog = false
            }
        )
    }
}

@Composable
fun AddPersonalScheduleDialog(
    selectedDate: String,
    onDismiss: () -> Unit,
    onAdd: (
        title: String,
        reminderDaysBefore: Int
    ) -> Unit
) {
    var title by remember {
        mutableStateOf("")
    }

    var reminderDaysBefore by remember {
        mutableStateOf("1")
    }

    val canAdd =
        title.isNotBlank() &&
                reminderDaysBefore.toIntOrNull() != null

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 27.dp),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 18.dp
                    ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // 일정 제목 회색 바
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(42.dp)
                        .background(
                            color = Color(0xFFE9E9E9),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "일정 제목",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black.copy(alpha = 0.4f)
                    )

                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )

                    BasicTextField(
                        value = title,
                        onValueChange = { value ->
                            title = value
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        ),
                        modifier = Modifier.weight(1f)
                    )
                }

                // 알림 + D-n
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "알림",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Text(
                        text = "D-",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )

                    Spacer(
                        modifier = Modifier.width(3.dp)
                    )

                    BasicTextField(
                        value = reminderDaysBefore,
                        onValueChange = { value ->
                            reminderDaysBefore =
                                value.filter { char ->
                                    char.isDigit()
                                }
                        },
                        singleLine = true,
                        textStyle = TextStyle(
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black,
                            textAlign = TextAlign.Center
                        ),
                        modifier = Modifier
                            .width(48.dp)
                            .height(28.dp),
                        decorationBox = { innerTextField ->
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        color = Color(0xFFE9E9E9),
                                        shape = RoundedCornerShape(20.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (reminderDaysBefore.isEmpty()) {
                                    Text(
                                        text = "n",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color.Black.copy(alpha = 0.3f)
                                    )
                                }

                                innerTextField()
                            }
                        }
                    )
                }

                // 취소 / 추가
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "취소",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable {
                                onDismiss()
                            }
                            .padding(
                                horizontal = 8.dp,
                                vertical = 6.dp
                            )
                    )

                    Spacer(
                        modifier = Modifier.width(10.dp)
                    )

                    Text(
                        text = "추가",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (canAdd) {
                            Color.Black
                        } else {
                            Color.Black.copy(alpha = 0.3f)
                        },
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable(enabled = canAdd) {
                                onAdd(
                                    title.trim(),
                                    reminderDaysBefore.toInt()
                                )
                            }
                            .padding(
                                horizontal = 8.dp,
                                vertical = 6.dp
                            )
                    )
                }
            }
        }
    }
}

@Composable
fun PersonalScheduleListItem(
    schedule: PersonalSchedule
) {
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF3F3F3)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 0.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = schedule.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF3F3F3),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = Color(0xFFBDBDBD),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "개인 일정",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }

                Box(
                    modifier = Modifier
                        .background(
                            color = Color(0xFFF3F3F3),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .border(
                            width = 1.dp,
                            color = Color(0xFFBDBDBD),
                            shape = RoundedCornerShape(20.dp)
                        )
                        .padding(
                            horizontal = 10.dp,
                            vertical = 5.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "D-${schedule.reminderDaysBefore} 알림",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }
            }
        }
    }
}
