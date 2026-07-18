package com.example.scrapy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.ui.theme.ScrapyTheme
import java.time.LocalDate
import java.time.YearMonth
import java.time.temporal.ChronoUnit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ScrapyTheme {
                setContent {
                    ScrapyTheme {
                        MainScreen()
                    }
                }
            }
        }
    }
}

data class ConnectedAccount(
    val name: String,
    val isConnected: Boolean
)
data class ArchiveItem(
    val id: Int,
    val category: String,
    val title: String,
    val description: String,
    val date: String? = null,
    val createdAt: String,
    val tags: List<String>
)

data class NotificationSetting(
    val scheduleNotificationEnabled: Boolean,
    val scheduleMode: String, // "AI" or "MANUAL"
    val scheduleDaysBefore: Int,
    val archiveNotificationEnabled: Boolean,
    val archiveDaysAfter: Int
)

data class ReminderItem(
    val notificationId: Int, //알림마다 고유한 Id 지정
    val archiveItem: ArchiveItem,
    val notificationDate: String
)

val mockArchiveItems = listOf(
    ArchiveItem(
        id = 1,
        category = "schedule",
        title = "대학생 마케팅 아이디어 공모전",
        description = "대학생을 대상으로 한 마케팅 아이디어 공모전",
        date = "2026-07-31",
        createdAt = "2026-07-15",
        tags = listOf("대학생", "마케팅", "공모전")
    ),

    ArchiveItem(
        id = 2,
        category = "schedule",
        title = "AI 해커톤 신청 마감",
        description = "팀 빌딩 전에 신청서 제출 필요",
        date = "2026-07-05",
        createdAt = "2026-07-14",
        tags = listOf("해커톤", "AI", "마감")
    ),

    ArchiveItem(
        id = 3,
        category = "wishlist",
        title = "성수 팝업스토어",
        description = "나중에 가보고 싶은 공간",
        createdAt = "2026-07-13",
        tags = listOf("성수", "팝업")
    ),
    ArchiveItem(
        id = 4,
        category = "study",
        title = "Kotlin Compose 정리글",
        description = "안드로이드 UI 공부용",
        createdAt = "2026-07-12",
        tags = listOf("개발", "프론트", "UI")
    ),
    ArchiveItem(
        id = 5,
        category = "ideas",
        title = "인스타 카드 UI 레퍼런스",
        description = "프로젝트 디자인 참고",
        createdAt = "2026-07-11",
        tags = listOf("UI", "레퍼런스")
    )
)

val mockConnectedAccounts = listOf(
    ConnectedAccount(
        name = "User1",
        isConnected = true
    ),
    ConnectedAccount(
        name = "User2",
        isConnected = false
    )
)



@Composable
fun ArchiveScreen(
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf("schedule") }

    val filteredItems = mockArchiveItems.filter { item ->
        item.category == selectedCategory
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 60.dp,
                bottom = 24.dp
            )
    ) {
        Text(
            text = "보관함",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        CategoryTabs(
            selectedCategory = selectedCategory,
            onCategorySelected = { category ->
                selectedCategory = category
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        filteredItems.forEach { item ->
            ArchiveListItem(item = item)

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun CalendarScreen(
    modifier: Modifier = Modifier
) {
    var selectedDay by remember { mutableStateOf("31") }

    var currentYear by remember { mutableStateOf(2026) }
    var currentMonth by remember { mutableStateOf(7) }

    val currentMonthTitle = "${currentYear}년 ${currentMonth}월"

    val scheduleItems = mockArchiveItems.filter { item ->
        item.category == "schedule"
    }

    val formattedMonth = currentMonth.toString().padStart(2, '0')
    val currentMonthPrefix = "$currentYear-$formattedMonth-"

    val scheduleDays = scheduleItems
        .filter { item ->
            item.date?.startsWith(currentMonthPrefix) == true
        }
        .mapNotNull { item ->
            item.date?.substringAfterLast("-")?.removePrefix("0")
        }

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

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 60.dp,
                bottom = 24.dp
            )
    ) {
        Text(
            text = "캘린더",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "schedule로 분류된 스크랩의 일정을 모아 보여줘요.",
            fontSize = 15.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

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

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "선택한 날짜: $selectedDate",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (selectedScheduleItems.isEmpty()) {
            Text(
                text = "이 날짜에는 등록된 일정이 없어요.",
                fontSize = 14.sp
            )
        } else {
            selectedScheduleItems.forEach { item ->
                ScheduleListItem(item = item)

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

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
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onPreviousMonthClick
                ) {
                    Text("<")
                }

                Text(
                    text = monthTitle,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = onNextMonthClick
                ) {
                    Text(">")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            WeekHeader()

            Spacer(modifier = Modifier.height(12.dp))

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

@Composable
fun ScheduleListItem(item: ArchiveItem) {
    val dDayText = calculateDDay(item.date)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            if (dDayText.isNotEmpty()) {
                Text(
                    text = dDayText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))
            }

            Text(
                text = item.description,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.date ?: "날짜 없음",
                fontSize = 13.sp
            )
        }
    }
}

@Composable
fun NotificationScreen(
    modifier: Modifier = Modifier,
    archiveItems: List<ArchiveItem>,
    notificationSetting: NotificationSetting
) {
    var readNotificationIds by remember {
        mutableStateOf(setOf<Int>())
    }

    val scheduleSettingText = if (!notificationSetting.scheduleNotificationEnabled) {
        "OFF"
    } else if (notificationSetting.scheduleMode == "MANUAL") {
        "D-${notificationSetting.scheduleDaysBefore}"
    } else {
        "AI 추천"
    }

    val archiveSettingText = if (!notificationSetting.archiveNotificationEnabled) {
        "OFF"
    } else {
        "D+${notificationSetting.archiveDaysAfter}"
    }

    val scheduleReminders = if (notificationSetting.scheduleNotificationEnabled) {
        archiveItems
            .filter { item ->
                item.category == "schedule"
            }
            .map { item ->
                ReminderItem(
                    notificationId = item.id * 10 + 1,
                    archiveItem = item,
                    notificationDate = if (notificationSetting.scheduleMode == "MANUAL") {
                        calculateScheduleNotificationDate(
                            deadline = item.date,
                            daysBefore = notificationSetting.scheduleDaysBefore
                        )
                    } else {
                        "AI 추천 예정"
                    }
                )
            }
    } else {
        emptyList()
    }

    val archiveReminders = if (notificationSetting.archiveNotificationEnabled) {
        archiveItems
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
    } else {
        emptyList()
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = 60.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "알림",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }

        item {
            NotificationSectionHeader(
                title = "schedule 알림",
                settingText = scheduleSettingText
            )
        }

        items(scheduleReminders) { reminder ->
            ScrapListItem(
                item = reminder.archiveItem,
                showUnreadDot = reminder.notificationId !in readNotificationIds,
                onClick = {
                    readNotificationIds =
                        readNotificationIds + reminder.notificationId

                    // 나중에 상세보기 이동
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            NotificationSectionHeader(
                title = "wishlist / study / ideas 알림",
                settingText = archiveSettingText
            )
        }

        items(archiveReminders) { reminder ->
            ScrapListItem(
                item = reminder.archiveItem,
                showUnreadDot = reminder.notificationId !in readNotificationIds,
                onClick = {
                    readNotificationIds =
                        readNotificationIds + reminder.notificationId

                    // 나중에 상세보기 이동
                }
            )
        }
    }
}

@Composable
fun NotificationSectionHeader(
    title: String,
    settingText: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = settingText,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
@Composable
fun MyPageScreen(
    modifier: Modifier = Modifier,
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 24.dp,
                bottom = 24.dp
            )
    ) {
        Text(
            text = "My page",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "계정 연동",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))


        Spacer(modifier = Modifier.height(12.dp))

        var connectedAccounts by remember {
            mutableStateOf(
                listOf(
                    ConnectedAccount(
                        name = "User1",
                        isConnected = true
                    ),
                    ConnectedAccount(
                        name = "User2",
                        isConnected = false
                    )
                )
            )
        }
        var selectedAccount by remember {
            mutableStateOf<ConnectedAccount?>(null)
        }
        var showAccountDialog by remember {
            mutableStateOf(false)
        }
        connectedAccounts.forEach { account ->
            AccountLinkItem(
                account = account,
                onStatusClick = {
                    selectedAccount = account
                    showAccountDialog = true
                }
            )

            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "알림 설정",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        ScheduleNotificationSettingCard(
            notificationSetting = notificationSetting,
            onNotificationSettingChange = onNotificationSettingChange
        )

        Spacer(modifier = Modifier.height(12.dp))

        ArchiveNotificationSettingCard(
            notificationSetting = notificationSetting,
            onNotificationSettingChange = onNotificationSettingChange
        )

        if (showAccountDialog && selectedAccount != null) {
            AccountConnectionDialog(
                account = selectedAccount!!,
                onConfirm = {
                    val clickedAccount = selectedAccount!!

                    connectedAccounts = if (clickedAccount.isConnected) {
                        connectedAccounts.map { account ->
                            if (account.name == clickedAccount.name) {
                                account.copy(isConnected = false)
                            } else {
                                account
                            }
                        }
                    } else {
                        connectedAccounts.map { account ->
                            account.copy(
                                isConnected = account.name == clickedAccount.name
                            )
                        }
                    }

                    showAccountDialog = false
                    selectedAccount = null
                },
                onDismiss = {
                    showAccountDialog = false
                    selectedAccount = null
                }
            )
        }
    }
}

@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf("home") }

    var notificationSetting by remember {
        mutableStateOf(
            NotificationSetting(
                scheduleNotificationEnabled = true,
                scheduleMode = "MANUAL",
                scheduleDaysBefore = 3,
                archiveNotificationEnabled = true,
                archiveDaysAfter = 7
            )
        )
    }

    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                }
            )
        }
    ) { innerPadding ->
        when (selectedTab) {
            "home" -> HomeScreen(
                modifier = Modifier.padding(innerPadding),
                onUploadClick = {
                    // 나중에 업로드 화면 이동
                }
            )

            "archive" -> ArchiveScreen(
                modifier = Modifier.padding(innerPadding)
            )

            "calendar" -> CalendarScreen(
                modifier = Modifier.padding(innerPadding)
            )

            "notification" -> NotificationScreen(
                modifier = Modifier.padding(innerPadding),
                archiveItems = mockArchiveItems,
                notificationSetting = notificationSetting
            )

            "my" -> MyPageScreen(
                modifier = Modifier.padding(innerPadding),
                notificationSetting = notificationSetting,
                onNotificationSettingChange = { newSetting ->
                    notificationSetting = newSetting
                }
            )
        }
    }
}
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onUploadClick: () -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = 24.dp,
                end = 24.dp,
                top = 24.dp,
                bottom = 24.dp
            )
    ) {
        val scheduleItems = mockArchiveItems.filter { item ->
            item.category == "schedule"
        }

        items(scheduleItems) { item ->
            ScheduleListItem(item = item)
        }

        item {
            Spacer(modifier = Modifier.height(36.dp))

            RecentArchiveBox(
                archiveItems = mockArchiveItems,
                onItemClick = { selectedItem ->
                    // 나중에 selectedItem 상세 화면으로 이동
                }
            )
        }
    }
}
@Composable
fun RecentArchiveBox(
    archiveItems: List<ArchiveItem>,
    onItemClick: (ArchiveItem) -> Unit
) {
    val recentItems = archiveItems
        .sortedByDescending { item ->
            item.createdAt
        }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = "최근 스크랩",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        recentItems.forEach { item ->
            ScrapListItem(
                item = item,
                onClick = {
                    onItemClick(item)
                }
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
@Composable
fun BottomNavigationBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    NavigationBar {
        NavigationBarItem(
            selected = selectedTab == "home",
            onClick = {
                onTabSelected("home")
            },
            icon = {
                Text("홈")
            },
            label = {
                Text("홈")
            }
        )

        NavigationBarItem(
            selected = selectedTab == "archive",
            onClick = {
                onTabSelected("archive")
            },
            icon = {
                Text("북")
            },
            label = {
                Text("보관함")
            }
        )

        NavigationBarItem(
            selected = selectedTab == "calendar",
            onClick = {
                onTabSelected("calendar")
            },
            icon = {
                Text("캘")
            },
            label = {
                Text("캘린더")
            }
        )

        NavigationBarItem(
            selected = selectedTab == "notification",
            onClick = {
                onTabSelected("notification")
            },
            icon = {
                Text("알")
            },
            label = {
                Text("알림")
            }
        )

        NavigationBarItem(
            selected = selectedTab == "my",
            onClick = {
                onTabSelected("my")
            },
            icon = {
                Text("마")
            },
            label = {
                Text("마이")
            }
        )
    }
}

@Composable
fun CategoryTabs(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CategoryTabButton(
            text = "schedule",
            selected = selectedCategory == "schedule",
            onClick = {
                onCategorySelected("schedule")
            }
        )

        CategoryTabButton(
            text = "wishlist",
            selected = selectedCategory == "wishlist",
            onClick = {
                onCategorySelected("wishlist")
            }
        )

        CategoryTabButton(
            text = "study",
            selected = selectedCategory == "study",
            onClick = {
                onCategorySelected("study")
            }
        )

        CategoryTabButton(
            text = "ideas",
            selected = selectedCategory == "ideas",
            onClick = {
                onCategorySelected("ideas")
            }
        )
    }
}

@Composable
fun CategoryTabButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick
    ) {
        Text(
            text = if (selected) "✓ $text" else text
        )
    }
}

@Composable
fun ArchiveListItem(item: ArchiveItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = item.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.description,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = item.category,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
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

@Composable
fun AccountLinkItem(
    account: ConnectedAccount,
    onStatusClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = account.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = if (account.isConnected) "연동됨" else "연동 해제됨",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    onStatusClick()
                }
            )
        }
    }
}

@Composable
fun AccountConnectionDialog(
    account: ConnectedAccount,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "계정 연동"
            )
        },
        text = {
            Text(
                text = if (account.isConnected) {
                    "${account.name} 연동을 해제하시겠습니까?"
                } else {
                    "${account.name} 계정을 연동하시겠습니까?"
                }
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm
            ) {
                Text("예")
            }
        },
        dismissButton = {
            Button(
                onClick = onDismiss
            ) {
                Text("아니요")
            }
        }
    )
}

@Composable
fun ScheduleNotificationSettingCard(
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit
) {
    val isEnabled = notificationSetting.scheduleNotificationEnabled
    val selectedMode = notificationSetting.scheduleMode
    val manualDaysBefore = notificationSetting.scheduleDaysBefore.toString()

    val isManualMode = selectedMode == "MANUAL"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "schedule",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isEnabled) "ON" else "OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onNotificationSettingChange(
                            notificationSetting.copy(
                                scheduleNotificationEnabled = !isEnabled
                            )
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            scheduleMode = "AI"
                        )
                    )
                },
                enabled = isEnabled
            ) {
                Text(
                    text = if (selectedMode == "AI") "✓ AI 추천" else "AI 추천"
                )
            }

            Button(
                onClick = {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            scheduleMode = "MANUAL"
                        )
                    )
                },
                enabled = isEnabled
            ) {
                Text(
                    text = if (selectedMode == "MANUAL") "✓ 직접 설정" else "직접 설정"
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "마감일 전 D-",
                    fontSize = 14.sp,
                    color = if (isEnabled && isManualMode) {
                        Color.Unspecified
                    } else {
                        Color.LightGray
                    }
                )

                OutlinedTextField(
                    value = manualDaysBefore,
                    onValueChange = { value ->
                        val numberText = value.filter { char ->
                            char.isDigit()
                        }

                        val days = numberText.toIntOrNull() ?: 0

                        onNotificationSettingChange(
                            notificationSetting.copy(
                                scheduleDaysBefore = days
                            )
                        )
                    },
                    enabled = isEnabled && isManualMode,
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )

                Text(
                    text = "일",
                    fontSize = 14.sp,
                    color = if (isEnabled && isManualMode) {
                        Color.Unspecified
                    } else {
                        Color.LightGray
                    }
                )
            }
        }
    }
}
@Composable
fun ArchiveNotificationSettingCard(
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit
) {
    val isEnabled = notificationSetting.archiveNotificationEnabled
    val daysAfterSaved = notificationSetting.archiveDaysAfter.toString()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "wishlist / study / ideas",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = if (isEnabled) "ON" else "OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onNotificationSettingChange(
                            notificationSetting.copy(
                                archiveNotificationEnabled = !isEnabled
                            )
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "저장일로부터 D+",
                    fontSize = 14.sp,
                    color = if (isEnabled) {
                        Color.Unspecified
                    } else {
                        Color.LightGray
                    }
                )

                OutlinedTextField(
                    value = daysAfterSaved,
                    onValueChange = { value ->
                        val numberText = value.filter { char ->
                            char.isDigit()
                        }

                        val days = numberText.toIntOrNull() ?: 0

                        onNotificationSettingChange(
                            notificationSetting.copy(
                                archiveDaysAfter = days
                            )
                        )
                    },
                    enabled = isEnabled,
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )

                Text(
                    text = "일 뒤",
                    fontSize = 14.sp,
                    color = if (isEnabled) {
                        Color.Unspecified
                    } else {
                        Color.LightGray
                    }
                )
            }
        }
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

@Composable
fun ScrapListItem(
    item: ArchiveItem,
    showUnreadDot: Boolean = false,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item.tags.forEach { tag ->
                        Text(
                            text = "#$tag",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            if (showUnreadDot) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .background(
                            color = Color.Red,
                            shape = CircleShape
                        )
                        .align(Alignment.TopEnd)
                )
            }
        }
    }
}
