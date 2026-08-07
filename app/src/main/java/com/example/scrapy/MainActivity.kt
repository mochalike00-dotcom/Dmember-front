package com.example.scrapy

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scrapy.components.BottomNavigationBar
import com.example.scrapy.components.DeleteArchiveItemDialog
import com.example.scrapy.components.EditArchiveItemDialog
import com.example.scrapy.data.mapper.toArchiveItem
import com.example.scrapy.data.mapper.toPersonalSchedule
import com.example.scrapy.data.remote.RetrofitClient
import com.example.scrapy.data.remote.dto.ApiResponseDto
import com.example.scrapy.data.remote.dto.ItemUpdateRequestDto
import com.example.scrapy.data.remote.dto.LinkStatusResponseDto
import com.example.scrapy.data.remote.dto.LoginRequestDto
import com.example.scrapy.data.remote.dto.ScheduleCreateRequestDto
import com.example.scrapy.data.remote.dto.SignupRequestDto
import com.example.scrapy.data.remote.local.TokenManager
import com.example.scrapy.data.repository.ItemRepository
import com.example.scrapy.data.repository.NotificationRepository
import com.example.scrapy.data.repository.ScheduleRepository
import com.example.scrapy.data.repository.UserRepository
import com.example.scrapy.model.AppPage
import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.NotificationSetting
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
import com.example.scrapy.ui.viewmodel.ItemViewModel
import com.example.scrapy.ui.viewmodel.ItemViewModelFactory
import com.example.scrapy.ui.viewmodel.NotificationViewModel
import com.example.scrapy.ui.viewmodel.NotificationViewModelFactory
import com.example.scrapy.ui.viewmodel.ScheduleViewModel
import com.example.scrapy.ui.viewmodel.ScheduleViewModelFactory
import com.example.scrapy.ui.viewmodel.UserViewModel
import com.example.scrapy.ui.viewmodel.UserViewModelFactory
import com.google.gson.Gson
import kotlinx.coroutines.launch
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessaging


class MainActivity : ComponentActivity() {

    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) {
                Log.d("FCM_PERMISSION", "알림 권한 허용됨")
            } else {
                Log.d("FCM_PERMISSION", "알림 권한 거부됨")
            }
        }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ScrapyTheme {
                var currentPage by remember {
                    mutableStateOf(AppPage.LOGIN)
                }
                var loginErrorMessage by remember {
                    mutableStateOf<String?>(null)
                }

                var signupErrorMessage by remember {
                    mutableStateOf<String?>(null)
                }

                var issuedLinkCode by remember {
                    mutableStateOf<String?>(null)
                }

                var linkErrorMessage by remember {
                    mutableStateOf<String?>(null)
                }

                var isLinkLoading by remember {
                    mutableStateOf(false)
                }

                var isInstagramLinked by remember {
                    mutableStateOf(false)
                }

                var instagramUsername by remember {
                    mutableStateOf<String?>(null)
                }

                when (currentPage) {
                    AppPage.LOGIN -> {
                        LoginScreen(
                            errorMessage = loginErrorMessage,
                            onLoginClick = { loginId, password ->
                                loginErrorMessage = null

                                login(
                                    loginId = loginId,
                                    password = password,
                                    onSuccess = {
                                        loginErrorMessage = null

                                        checkLinkStatus(
                                            onSuccess = { status ->
                                                isInstagramLinked = status.linked
                                                instagramUsername = status.instagramUsername

                                                currentPage = if (status.linked) {
                                                    AppPage.MAIN
                                                } else {
                                                    AppPage.INSTAGRAM_LINK
                                                }
                                            },
                                            onFailure = { message ->
                                                loginErrorMessage = message
                                            }
                                        )
                                    },
                                    onFailure = { message ->
                                        loginErrorMessage = message
                                    }
                                )
                            },
                            onSignUpClick = {
                                loginErrorMessage = null
                                currentPage = AppPage.SIGN_UP
                            }
                        )
                    }

                    AppPage.SIGN_UP -> {
                        SignUpScreen(
                            errorMessage = signupErrorMessage,
                            onCompleteClick = { loginId, password, nickname ->
                                signupErrorMessage = null

                                signup(
                                    loginId = loginId,
                                    password = password,
                                    nickname = nickname,
                                    onSuccess = {
                                        signupErrorMessage = null
                                        currentPage = AppPage.LOGIN
                                    },
                                    onFailure = { message ->
                                        signupErrorMessage = message
                                    }
                                )
                            },
                            onBackClick = {
                                signupErrorMessage = null
                                currentPage = AppPage.LOGIN
                            }
                        )
                    }

                    AppPage.INSTAGRAM_LINK -> {
                        InstagramLinkScreen(
                            issuedCode = issuedLinkCode,
                            isLoading = isLinkLoading,
                            errorMessage = linkErrorMessage,
                            onIssueCodeClick = {
                                isLinkLoading = true
                                linkErrorMessage = null

                                issueLinkCode(
                                    onSuccess = { code, _ ->
                                        issuedLinkCode = code
                                        linkErrorMessage = null
                                        isLinkLoading = false
                                    },
                                    onFailure = { message ->
                                        linkErrorMessage = message
                                        isLinkLoading = false
                                    }
                                )
                            },
                            onCompleteClick = {
                                isLinkLoading = true
                                linkErrorMessage = null

                                checkLinkStatus(
                                    onSuccess = { status ->
                                        isLinkLoading = false
                                        isInstagramLinked = status.linked
                                        instagramUsername = status.instagramUsername

                                        if (status.linked) {
                                            issuedLinkCode = null
                                            linkErrorMessage = null
                                            currentPage = AppPage.MAIN
                                        } else {
                                            linkErrorMessage =
                                                "아직 연동이 확인되지 않았습니다. DM 전송 후 다시 확인해주세요."
                                        }
                                    },
                                    onFailure = { message ->
                                        linkErrorMessage = message
                                        isLinkLoading = false
                                    }
                                )
                            }
                        )
                    }

                    AppPage.MAIN -> {
                        MainScreen(
                            isInstagramLinked = isInstagramLinked,
                            instagramUsername = instagramUsername,

                            onIssueLinkCode = { onSuccess, onFailure ->
                                issueLinkCode(
                                    onSuccess = { code, _ ->
                                        onSuccess(code)
                                    },
                                    onFailure = onFailure
                                )
                            },

                            onCheckLinkStatus = { onSuccess, onFailure ->
                                checkLinkStatus(
                                    onSuccess = { status ->
                                        isInstagramLinked = status.linked
                                        instagramUsername = status.instagramUsername
                                        onSuccess(status)
                                    },
                                    onFailure = onFailure
                                )
                            },

                            onUnlinkInstagram = { onSuccess, onFailure ->
                                unlinkInstagram(
                                    onSuccess = {
                                        isInstagramLinked = false
                                        instagramUsername = null
                                        onSuccess()
                                    },
                                    onFailure = onFailure
                                )
                            },

                            onLogout = {
                                TokenManager.token = null

                                isInstagramLinked = false
                                instagramUsername = null
                                issuedLinkCode = null
                                linkErrorMessage = null

                                currentPage = AppPage.LOGIN
                            }
                        )
                    }
                }
            }
        }
    }
    private fun registerFcmToken() {
        FirebaseMessaging.getInstance().token
            .addOnSuccessListener { fcmToken ->

                Log.d("FCM_TOKEN", "토큰 발급 성공: $fcmToken")

                lifecycleScope.launch {
                    try {
                        val response =
                            UserRepository().registerDeviceToken(fcmToken)

                        if (response.isSuccessful) {
                            Log.d(
                                "FCM_TOKEN",
                                "FCM 토큰 서버 등록 성공"
                            )
                        } else {
                            Log.e(
                                "FCM_TOKEN",
                                "FCM 토큰 서버 등록 실패: ${response.code()}"
                            )
                        }

                    } catch (e: Exception) {
                        Log.e(
                            "FCM_TOKEN",
                            "FCM 토큰 등록 중 오류",
                            e
                        )
                    }
                }
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "FCM_TOKEN",
                    "FCM 토큰 발급 실패",
                    exception
                )
            }
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val permissionGranted =
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED

            if (!permissionGranted) {
                notificationPermissionLauncher.launch(
                    Manifest.permission.POST_NOTIFICATIONS
                )
            }
        }
    }
    private fun login(
        loginId: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.authApi.login(
                    LoginRequestDto(
                        loginId = loginId,
                        password = password
                    )
                )

                if (!response.isSuccessful) {
                    val message = parseErrorMessage(
                        response.errorBody()?.string()
                    )

                    onFailure(message)
                    return@launch
                }

                val body = response.body()
                val loginData = body?.data

                if (body == null || !body.success || loginData == null) {
                    onFailure(
                        body?.message ?: "로그인에 실패했습니다."
                    )
                    return@launch
                }

                TokenManager.token = loginData.token

                requestNotificationPermission()

                registerFcmToken()

                onSuccess()

            } catch (e: Exception) {
                Log.e("LOGIN_API", "로그인 오류", e)

                onFailure(
                    "서버에 연결할 수 없습니다."
                )
            }
        }
    }
    private fun signup(
        loginId: String,
        password: String,
        nickname: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.authApi.signup(
                    SignupRequestDto(
                        loginId = loginId,
                        password = password,
                        nickname = nickname
                    )
                )

                if (!response.isSuccessful) {
                    val message = parseErrorMessage(
                        response.errorBody()?.string()
                    )

                    onFailure(message)
                    return@launch
                }

                val body = response.body()

                if (body == null || !body.success) {
                    onFailure(
                        body?.message ?: "회원가입에 실패했습니다."
                    )
                    return@launch
                }

                onSuccess()

            } catch (e: Exception) {
                Log.e("SIGNUP_API", "회원가입 오류", e)

                onFailure(
                    "서버에 연결할 수 없습니다."
                )
            }
        }
    }
    private fun parseErrorMessage(
        errorBody: String?
    ): String {
        if (errorBody.isNullOrBlank()) {
            return "요청 처리 중 오류가 발생했습니다."
        }

        return try {
            val errorResponse = Gson().fromJson(
                errorBody,
                ApiResponseDto::class.java
            )

            errorResponse.message
                ?.takeIf { it.isNotBlank() }
                ?: "요청 처리 중 오류가 발생했습니다."

        } catch (e: Exception) {
            "요청 처리 중 오류가 발생했습니다."
        }
    }
    private fun checkLinkStatus(
        onSuccess: (LinkStatusResponseDto) -> Unit,
        onFailure: (String) -> Unit
    ) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.linkApi.getStatus()

                if (response.isSuccessful) {
                    val linkStatus = response.body()?.data

                    if (linkStatus != null) {
                        onSuccess(linkStatus)
                    } else {
                        onFailure("연동 상태를 확인하지 못했습니다.")
                    }
                } else {
                    onFailure("연동 상태 조회에 실패했습니다.")
                }
            } catch (e: Exception) {
                onFailure(
                    e.message ?: "서버와 통신하는 중 오류가 발생했습니다."
                )
            }
        }
    }
    private fun issueLinkCode(
        onSuccess: (String, Long) -> Unit,
        onFailure: (String) -> Unit
    ) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.linkApi.issueCode()

                if (response.isSuccessful) {
                    val responseBody = response.body()
                    val linkCodeData = responseBody?.data

                    if (linkCodeData != null) {
                        onSuccess(
                            linkCodeData.linkCode,
                            linkCodeData.expiresIn
                        )
                    } else {
                        onFailure("연동 코드를 발급하지 못했습니다.")
                    }
                } else {
                    onFailure(
                        when (response.code()) {
                            409 -> "이미 인스타 계정이 연동되어 있습니다."
                            429 -> "잠시 후 다시 시도해주세요."
                            else -> "연동 코드 발급에 실패했습니다."
                        }
                    )
                }
            } catch (e: Exception) {
                onFailure(
                    e.message ?: "서버와 통신하는 중 오류가 발생했습니다."
                )
            }
        }
    }
    private fun unlinkInstagram(
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.linkApi.unlink()

                if (response.isSuccessful) {
                    onSuccess()
                } else {
                    onFailure(
                        when (response.code()) {
                            400 -> "연동된 인스타 계정이 없습니다."
                            else -> "인스타 계정 연동 해제에 실패했습니다."
                        }
                    )
                }
            } catch (e: Exception) {
                onFailure(
                    e.message ?: "서버와 통신하는 중 오류가 발생했습니다."
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    isInstagramLinked: Boolean,
    instagramUsername: String?,
    onIssueLinkCode: (
        onSuccess: (String) -> Unit,
        onFailure: (String) -> Unit
    ) -> Unit,
    onCheckLinkStatus: (
        onSuccess: (LinkStatusResponseDto) -> Unit,
        onFailure: (String) -> Unit
    ) -> Unit,
    onUnlinkInstagram: (
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) -> Unit,
    onLogout: () -> Unit
) {
    val itemRepository = remember {
        ItemRepository(RetrofitClient.itemApi)
    }

    val itemViewModel: ItemViewModel = viewModel(
        factory = ItemViewModelFactory(itemRepository)
    )

    val itemUiState by itemViewModel.uiState.collectAsStateWithLifecycle()

    var archiveItems by remember {
        mutableStateOf<List<ArchiveItem>>(emptyList())
    }

    LaunchedEffect(TokenManager.token) {
        if (!TokenManager.token.isNullOrBlank()) {
            itemViewModel.loadItems()
        }
    }

    LaunchedEffect(itemUiState.items) {
        archiveItems = itemUiState.items.map {
            it.toArchiveItem()
        }
    }


    var selectedTab by remember {
        mutableStateOf("home")
    }

    var notificationSetting by remember {
        mutableStateOf(
            NotificationSetting(
                schedulePushEnabled = true,
                scheduleMode = "MANUAL",
                scheduleDaysBefore = 7,
                archivePushEnabled = true,
                archiveDaysAfter = 7
            )
        )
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

    val scheduleRepository = remember {
        ScheduleRepository(RetrofitClient.scheduleApi)
    }

    val scheduleViewModel: ScheduleViewModel = viewModel(
        factory = ScheduleViewModelFactory(scheduleRepository)
    )

    val scheduleUiState by
    scheduleViewModel.uiState.collectAsStateWithLifecycle()

    val personalSchedules = scheduleUiState.schedules.map { schedule ->
        schedule.toPersonalSchedule()
    }

    val notificationRepository = remember {
        NotificationRepository(RetrofitClient.notificationApi)
    }

    val notificationViewModel: NotificationViewModel = viewModel(
        factory = NotificationViewModelFactory(notificationRepository)
    )

    val notificationUiState by
    notificationViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(
        selectedTab,
        TokenManager.token
    ) {
        if (
            selectedTab == "notification" &&
            !TokenManager.token.isNullOrBlank()
        ) {
            notificationViewModel
                .loadNotifications()
        }
    }

    val userViewModel: UserViewModel = viewModel(
        factory = UserViewModelFactory(
            UserRepository()
        )
    )

    val userUiState by userViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        userViewModel.loadUserSetting()
    }

    LaunchedEffect(userUiState.remindDaysBefore) {
        if (userUiState.remindDaysBefore > 0) {
            notificationSetting = notificationSetting.copy(
                scheduleDaysBefore = userUiState.remindDaysBefore
            )
        }
    }

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            BottomNavigationBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                    selectedDetailItem = null

                    if (tab == "home" || tab == "archive") {
                        itemViewModel.loadItems()
                    }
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
                    onBackClick = {
                        selectedDetailItem = null
                    },
                    onSave = { updatedItem ->
                        val request = ItemUpdateRequestDto(
                            category = updatedItem.category.uppercase(),
                            title = updatedItem.title,
                            content = updatedItem.description,
                            dueDate = if (updatedItem.category == "schedule") {
                                updatedItem.date?.let { "${it}T00:00:00" }
                            } else {
                                null
                            },
                            isDone = null
                        )

                        itemViewModel.updateItem(
                            itemId = updatedItem.id.toLong(),
                            request = request,
                            onSuccess = { responseDto ->
                                selectedDetailItem = responseDto.toArchiveItem()
                            },
                            onFailure = { message ->
                                // 오류 처리
                            }
                        )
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
                            onAddPersonalSchedule = {
                                    title,
                                    date,
                                    reminderDaysBefore ->

                                val request = ScheduleCreateRequestDto(
                                    title = title,
                                    dueDate = "${date}T00:00:00",
                                    memo = null,
                                    alarmEnabled = true,
                                    alarmDaysBefore = reminderDaysBefore
                                )

                                scheduleViewModel.createSchedule(
                                    request = request,
                                    onSuccess = {
                                        // 등록 성공
                                    },
                                    onFailure = { message ->
                                        // 오류 처리
                                    }
                                )
                            },
                            onItemClick = { item ->
                                selectedDetailItem = item
                            }
                        )
                    }

                    "notification" -> {
                        NotificationScreen(
                            modifier = Modifier.padding(innerPadding),
                            notifications = notificationUiState.notifications,
                            archiveItems = archiveItems,
                            notificationSetting = notificationSetting,
                            isLoading = notificationUiState.isLoading,
                            onNotificationRead = { notificationId ->
                                notificationViewModel.markAsRead(notificationId)
                            },
                            onItemClick = { item ->
                                selectedDetailItem = item
                            }
                        )
                    }

                    "my" -> {
                        val latestNotificationSetting by rememberUpdatedState(notificationSetting)

                        DisposableEffect(Unit) {
                            onDispose {
                                val setting = latestNotificationSetting

                                if (
                                    setting.scheduleMode == "MANUAL" &&
                                    setting.scheduleDaysBefore > 0
                                ) {
                                    userViewModel.updateReminderSetting(
                                        setting.scheduleDaysBefore
                                    )
                                }
                            }
                        }

                        MyPageScreen(
                            modifier = Modifier.padding(innerPadding),
                            notificationSetting = notificationSetting,
                            onNotificationSettingChange = { newSetting ->
                                notificationSetting = newSetting
                            },
                            isInstagramLinked = isInstagramLinked,
                            instagramUsername = instagramUsername,
                            onIssueLinkCode = onIssueLinkCode,
                            onCheckLinkStatus = onCheckLinkStatus,
                            onUnlinkInstagram = onUnlinkInstagram,
                            onLogout = {
                                itemViewModel.clearItems()
                                archiveItems = emptyList()
                                onLogout()
                            }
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
                        val request = ItemUpdateRequestDto(
                            category = updatedItem.category.uppercase(),
                            title = updatedItem.title,
                            content = updatedItem.description,
                            dueDate = if (updatedItem.category == "schedule") {
                                updatedItem.date?.let { date ->
                                    "${date}T00:00:00"
                                }
                            } else {
                                null
                            },
                            isDone = null
                        )

                        itemViewModel.updateItem(
                            itemId = updatedItem.id.toLong(),
                            request = request,
                            onSuccess = { responseDto ->
                                val savedItem = responseDto.toArchiveItem()

                                if (selectedDetailItem?.id == savedItem.id) {
                                    selectedDetailItem = savedItem
                                }

                                editingItem = null
                            },
                            onFailure = { message ->
                                // Snackbar나 Toast 연결 가능
                            }
                        )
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
                        itemViewModel.deleteItem(
                            itemId = item.id.toLong(),
                            onSuccess = {
                                if (selectedDetailItem?.id == item.id) {
                                    selectedDetailItem = null
                                }

                                deletingItem = null
                            },
                            onFailure = { message ->
                                // Snackbar나 Toast 연결 가능
                            }
                        )
                    }
                )
            }
        }
    }
}










