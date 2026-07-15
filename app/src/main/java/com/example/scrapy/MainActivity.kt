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
    val category: String,
    val title: String,
    val description: String,
    val date: String? = null,
    val createdAt: String
)

val mockArchiveItems = listOf(
    ArchiveItem(
        category = "schedule",
        title = "대학생 마케팅 아이디어 공모전",
        description = "대학생을 대상으로 한 마케팅 아이디어 공모전",
        date = "2026-07-31",
        createdAt = "2026-07-15"
    ),

    ArchiveItem(
        category = "schedule",
        title = "AI 해커톤 신청 마감",
        description = "팀 빌딩 전에 신청서 제출 필요",
        date = "2026-07-05",
        createdAt = "2026-07-14"
    ),

    ArchiveItem(
        category = "wishlist",
        title = "성수 팝업스토어",
        description = "나중에 가보고 싶은 공간",
        createdAt = "2026-07-13"
    ),
    ArchiveItem(
        category = "study",
        title = "Kotlin Compose 정리글",
        description = "안드로이드 UI 공부용",
        createdAt = "2026-07-12"
    ),
    ArchiveItem(
        category = "ideas",
        title = "인스타 카드 UI 레퍼런스",
        description = "프로젝트 디자인 참고",
        createdAt = "2026-07-11"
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
    modifier: Modifier = Modifier
) {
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
            text = "알림",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "마감 임박, 일정 알림을 확인하는 화면이에요.",
            fontSize = 16.sp
        )
    }
}

@Composable
fun MyPageScreen(
    modifier: Modifier = Modifier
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

        ScheduleNotificationSettingCard()

        Spacer(modifier = Modifier.height(12.dp))

        ArchiveNotificationSettingCard()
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
                    // 나중에 업로드 화면 이동 연결
                }
            )

            "archive" -> ArchiveScreen(
                modifier = Modifier.padding(innerPadding)
            )

            "calendar" -> CalendarScreen(
                modifier = Modifier.padding(innerPadding)
            )

            "notification" -> NotificationScreen(
                modifier = Modifier.padding(innerPadding)
            )

            "my" -> MyPageScreen(
                modifier = Modifier.padding(innerPadding)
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
                onDetailClick = {
                    // 나중에 보관함 화면으로 이동
                }
            )
        }
    }
}

@Composable
fun ScrapCard(scrap: ArchiveItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = scrap.category,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = scrap.title,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "AI 요약",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Spacer(modifier = Modifier.height(12.dp))

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    // 나중에 기능 추가
                }
            ) {
                Text("자세히 보기")
            }
        }
    }
}

@Composable
fun RecentArchiveBox(
    archiveItems: List<ArchiveItem>,
    onDetailClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "최근 스크랩",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            archiveItems.forEach { item ->
                ArchiveRow(item = item)

                Spacer(modifier = Modifier.height(10.dp))
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onDetailClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("스크랩북 전체 보기")
            }
        }
    }
}

@Composable
fun ArchiveRow(item: ArchiveItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = item.title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.description,
                fontSize = 13.sp
            )
        }

        Text(
            text = item.category,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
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
fun ScheduleNotificationSettingCard() {
    var isEnabled by remember { mutableStateOf(true) }
    var selectedMode by remember { mutableStateOf("AI") }
    var manualDaysBefore by remember { mutableStateOf("") }

    val isManualMode = selectedMode == "MANUAL"
    val contentColor = if (isEnabled) Color.Unspecified else Color.LightGray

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
                    text = "schedule ",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isEnabled) "ON" else "OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        isEnabled = !isEnabled
                    }
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    selectedMode = "AI" },
                enabled = isEnabled
            ) {
                Text(
                    text = if (selectedMode == "AI") "✓ AI 추천" else "AI 추천"
                )
            }
            Button(
                onClick = {
                    selectedMode = "MANUAL" },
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
                    color = if (isEnabled && isManualMode) Color.Unspecified else Color.LightGray
                )

                OutlinedTextField(
                    value = manualDaysBefore,
                    onValueChange = { value ->
                        manualDaysBefore = value.filter { char ->
                            char.isDigit()
                        }
                    },
                    enabled = isEnabled && isManualMode,
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )

            }
        }
    }
}
@Composable
fun ArchiveNotificationSettingCard() {
    var isEnabled by remember { mutableStateOf(true) }
    var daysAfterSaved by remember { mutableStateOf("") }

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
                        text = "wishlist / study / ideas ",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )

                Text(
                    text = if (isEnabled) "ON" else "OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        isEnabled = !isEnabled
                    }
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "저장일로부터 D+",
                    fontSize = 14.sp,
                    color = if (isEnabled) Color.Unspecified else Color.LightGray
                )

                OutlinedTextField(
                    value = daysAfterSaved,
                    onValueChange = { value ->
                        daysAfterSaved = value.filter { char ->
                            char.isDigit()
                        }
                    },
                    enabled = isEnabled,
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )
            }
        }
    }
}
