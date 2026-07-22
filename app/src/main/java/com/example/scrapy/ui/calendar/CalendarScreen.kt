package com.example.scrapy.ui.calendar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
    onAddPersonalSchedule: (PersonalSchedule) -> Unit,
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
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = 24.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Calendar",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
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

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedDate,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                IconButton(
                    onClick = {
                        showAddScheduleDialog = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "개인 일정 추가"
                    )
                }
            }
        }
        items(selectedScheduleItems) { item ->
            ScrapListItem(
                item = item,
                onClick = {
                    onItemClick(item)
                }
            )
        }

        items(
            items = selectedPersonalSchedules,
            key = { schedule -> schedule.id }
        ) { schedule ->
            PersonalScheduleListItem(
                schedule = schedule
            )
        }
    }
    if (showAddScheduleDialog) {
        AddPersonalScheduleDialog(
            selectedDate = selectedDate,
            onDismiss = {
                showAddScheduleDialog = false
            },
            onAdd = { title, reminderDaysBefore ->
                val newSchedule = PersonalSchedule(
                    id = System.currentTimeMillis().toInt(),
                    title = title,
                    date = selectedDate,
                    reminderDaysBefore = reminderDaysBefore
                )

                onAddPersonalSchedule(newSchedule)
                showAddScheduleDialog = false
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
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

    var selectedReminderDay by remember {
        mutableStateOf(1)
    }

    var reminderMenuExpanded by remember {
        mutableStateOf(false)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("개인 일정 추가")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = selectedDate,
                    fontWeight = FontWeight.SemiBold
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { value ->
                        title = value
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("일정 제목")
                    },
                    singleLine = true
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "알림",
                        modifier = Modifier.weight(1f)
                    )

                    ExposedDropdownMenuBox(
                        expanded = reminderMenuExpanded,
                        onExpandedChange = {
                            reminderMenuExpanded = !reminderMenuExpanded
                        }
                    ) {
                        OutlinedTextField(
                            value = "D-$selectedReminderDay",
                            onValueChange = {},
                            readOnly = true,
                            singleLine = true,
                            modifier = Modifier
                                .width(120.dp)
                                .menuAnchor(),
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(
                                    expanded = reminderMenuExpanded
                                )
                            }
                        )

                        ExposedDropdownMenu(
                            expanded = reminderMenuExpanded,
                            onDismissRequest = {
                                reminderMenuExpanded = false
                            }
                        ) {
                            (1..10).forEach { day ->
                                DropdownMenuItem(
                                    text = {
                                        Text("D-$day")
                                    },
                                    onClick = {
                                        selectedReminderDay = day
                                        reminderMenuExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onAdd(
                        title.trim(),
                        selectedReminderDay
                    )
                },
                enabled = title.isNotBlank()
            ) {
                Text("추가")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("취소")
            }
        }
    )
}

@Composable
fun PersonalScheduleListItem(
    schedule: PersonalSchedule
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = schedule.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "개인 일정 · D-${schedule.reminderDaysBefore} 알림",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
