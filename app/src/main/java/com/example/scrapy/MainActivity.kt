package com.example.scrapy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.scrapy.components.BottomNavigationBar
import com.example.scrapy.components.DeleteArchiveItemDialog
import com.example.scrapy.components.EditArchiveItemDialog
import com.example.scrapy.data.mockArchiveItems
import com.example.scrapy.model.AppPage
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting
import com.example.scrapy.model.PersonalSchedule
import com.example.scrapy.ui.archive.ArchiveDetailScreen
import com.example.scrapy.ui.archive.ArchiveScreen
import com.example.scrapy.ui.calendar.CalendarScreen
import com.example.scrapy.ui.home.HomeScreen
import com.example.scrapy.ui.login.InstagramLinkScreen
import com.example.scrapy.ui.login.LoginScreen
import com.example.scrapy.ui.login.SignUpScreen
import com.example.scrapy.ui.mypage.MyPageScreen
import com.example.scrapy.ui.notification.NotificationScreen
import com.example.scrapy.ui.theme.ScrapyTheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ScrapyTheme {
                var currentPage by remember {
                    mutableStateOf(AppPage.LOGIN)
                }

                when (currentPage) {
                    AppPage.LOGIN -> {
                        LoginScreen(
                            onLoginClick = {
                                currentPage = AppPage.INSTAGRAM_LINK
                            },
                            onSignUpClick = {
                                currentPage = AppPage.SIGN_UP
                            }
                        )
                    }

                    AppPage.SIGN_UP -> {
                        SignUpScreen(
                            onCompleteClick = {
                                currentPage = AppPage.LOGIN
                            },
                            onBackClick = {
                                currentPage = AppPage.LOGIN
                            }
                        )
                    }

                    AppPage.INSTAGRAM_LINK -> {
                        InstagramLinkScreen(
                            onCompleteClick = {
                                currentPage = AppPage.MAIN
                            }
                        )
                    }

                    AppPage.MAIN -> {
                        MainScreen(
                            onLogout = {
                                currentPage = AppPage.LOGIN
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    onLogout: () -> Unit
) {
    var selectedTab by remember {
        mutableStateOf("home")
    }

    var notificationSetting by remember {
        mutableStateOf(
            NotificationSetting(
                schedulePushEnabled = true,
                scheduleMode = "MANUAL",
                scheduleDaysBefore = 3,
                archivePushEnabled = true,
                archiveDaysAfter = 7
            )
        )
    }

    var readNotificationIds by remember {
        mutableStateOf(setOf<Int>())
    }

    // 기존 mockArchiveItems를 수정 가능한 상태로 관리
    var archiveItems by remember {
        mutableStateOf(mockArchiveItems)
    }

    var selectedDetailItem by remember {
        mutableStateOf<ArchiveItem?>(null)
    }

    // 수정할 게시물
    var editingItem by remember {
        mutableStateOf<ArchiveItem?>(null)
    }

    // 삭제할 게시물
    var deletingItem by remember {
        mutableStateOf<ArchiveItem?>(null)
    }

    var personalSchedules by remember {
        mutableStateOf(emptyList<PersonalSchedule>())
    }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                    selectedDetailItem = null
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (selectedDetailItem != null) {
                ArchiveDetailScreen(
                    item = selectedDetailItem!!,
                    notificationSetting = notificationSetting,
                    onBackClick = {
                        selectedDetailItem = null
                    },
                    onSave = { updatedItem ->
                        archiveItems = archiveItems.map { currentItem ->
                            if (currentItem.id == updatedItem.id) {
                                updatedItem
                            } else {
                                currentItem
                            }
                        }

                        selectedDetailItem = updatedItem
                    },
                    modifier = Modifier.padding(innerPadding)
                )
            } else {
                when (selectedTab) {
                    "home" -> {
                        HomeScreen(
                            modifier = Modifier.padding(innerPadding),
                            archiveItems = archiveItems,
                            onItemClick = { item ->
                                selectedDetailItem = item
                            },
                            onEditItem = { item ->
                                editingItem = item
                            },
                            onDeleteItem = { item ->
                                deletingItem = item
                            }
                        )
                    }

                    "archive" -> {
                        ArchiveScreen(
                            modifier = Modifier.padding(innerPadding),
                            archiveItems = archiveItems,
                            onItemClick = { item ->
                                selectedDetailItem = item
                            },
                            onEditItem = { item ->
                                editingItem = item
                            },
                            onDeleteItem = { item ->
                                deletingItem = item
                            }
                        )
                    }

                    "calendar" -> {
                        CalendarScreen(
                            modifier = Modifier.padding(innerPadding),
                            archiveItems = archiveItems,
                            personalSchedules = personalSchedules,
                            onAddPersonalSchedule = { newSchedule ->
                                personalSchedules = personalSchedules + newSchedule
                            },
                            onItemClick = { item ->
                                selectedDetailItem = item
                            }
                        )
                    }

                    "notification" -> {
                        NotificationScreen(
                            modifier = Modifier.padding(innerPadding),
                            archiveItems = archiveItems,
                            personalSchedules = personalSchedules,
                            notificationSetting = notificationSetting,
                            readNotificationIds = readNotificationIds,
                            onNotificationRead = { notificationId ->
                                readNotificationIds =
                                    readNotificationIds + notificationId
                            },
                            onItemClick = { item ->
                                selectedDetailItem = item
                            }
                        )
                    }

                    "my" -> {
                        MyPageScreen(
                            modifier = Modifier.padding(innerPadding),
                            notificationSetting = notificationSetting,
                            onNotificationSettingChange = { newSetting ->
                                notificationSetting = newSetting
                            },
                            onLogout = onLogout
                        )
                    }
                }
            }

            editingItem?.let { item ->
                EditArchiveItemDialog(
                    item = item,
                    onDismiss = {
                        editingItem = null
                    },
                    onSave = { updatedItem ->
                        archiveItems = archiveItems.map { currentItem ->
                            if (currentItem.id == updatedItem.id) {
                                updatedItem
                            } else {
                                currentItem
                            }
                        }

                        // 상세 화면에서 수정 중이었다면 상세 데이터도 갱신
                        if (selectedDetailItem?.id == updatedItem.id) {
                            selectedDetailItem = updatedItem
                        }

                        editingItem = null
                    }
                )
            }

            deletingItem?.let { item ->
                DeleteArchiveItemDialog(
                    item = item,
                    onDismiss = {
                        deletingItem = null
                    },
                    onDelete = {
                        archiveItems = archiveItems.filterNot { currentItem ->
                            currentItem.id == item.id
                        }

                        if (selectedDetailItem?.id == item.id) {
                            selectedDetailItem = null
                        }

                        deletingItem = null
                    }
                )
            }
        }
    }
}










