package com.example.scrapy.ui.mypage

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.AccountLinkCodeDialog
import com.example.scrapy.components.AccountLinkItem
import com.example.scrapy.components.AccountUnlinkDialog
import com.example.scrapy.components.ArchiveNotificationSettingCard
import com.example.scrapy.components.ScheduleNotificationSettingCard
import com.example.scrapy.data.remote.dto.LinkStatusResponseDto
import com.example.scrapy.model.NotificationSetting
import com.example.scrapy.R

@Composable
fun MyPageScreen(
    modifier: Modifier = Modifier,
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit,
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

    var showUnlinkDialog by remember {
        mutableStateOf(false)
    }

    var showLinkCodeDialog by remember {
        mutableStateOf(false)
    }

    var linkCode by remember {
        mutableStateOf("")
    }

    var linkErrorMessage by remember {
        mutableStateOf<String?>(null)
    }

    var isLinkLoading by remember {
        mutableStateOf(false)
    }

    val pushEnabled =
        notificationSetting.schedulePushEnabled &&
                notificationSetting.archivePushEnabled



    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(
            start = 24.dp,
            end = 24.dp,
            top = 24.dp,
            bottom = 24.dp
        ),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        item {
            Spacer(modifier = Modifier.height(36.dp))
        }

        item {
            Text(
                text = "My page",
                fontSize = 31.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        item {
            Spacer(modifier = Modifier.height(26.dp))
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "계정 연동",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )


                Spacer(modifier = Modifier.weight(1f))

                if (!isInstagramLinked) {
                    IconButton(
                        onClick = {
                            if (!isLinkLoading) {
                                isLinkLoading = true
                                linkErrorMessage = null

                                onIssueLinkCode(
                                    { code ->
                                        linkCode = code
                                        showLinkCodeDialog = true
                                        isLinkLoading = false
                                    },
                                    { message ->
                                        linkErrorMessage = message
                                        isLinkLoading = false
                                    }
                                )
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "계정 연동 추가",
                            tint = Color.Black,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(6.dp))
        }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFE9E9E9),
                        shape = RoundedCornerShape(10.dp)
                    )
            ) {

                if (isInstagramLinked) {
                    AccountLinkItem(
                        accountName = instagramUsername ?: "사용자명 확인 불가",
                        isConnected = true,
                        onStatusClick = {
                            showUnlinkDialog = true
                        }
                    )
                } else {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 14.dp,
                                vertical = 16.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "연동된 계정이 없습니다.",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black.copy(alpha = 0.45f)
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
        }

        item {
            val pushEnabled =
                notificationSetting.schedulePushEnabled &&
                        notificationSetting.archivePushEnabled

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "알림 설정",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Row(
                    modifier = Modifier.clickable {
                        val newEnabled = !pushEnabled

                        onNotificationSettingChange(
                            notificationSetting.copy(
                                schedulePushEnabled = newEnabled,
                                archivePushEnabled = newEnabled
                            )
                        )
                    },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "push 알림",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (pushEnabled) {
                            Color.Black
                        } else {
                            Color.Black.copy(alpha = 0.35f)
                        }
                    )

                    Spacer(
                        modifier = Modifier.width(6.dp)
                    )

                    Icon(
                        painter = painterResource(
                            if (pushEnabled) {
                                R.drawable.on_icon
                            } else {
                                R.drawable.off_icon
                            }
                        ),
                        contentDescription = if (pushEnabled) {
                            "push 알림 켜짐"
                        } else {
                            "push 알림 꺼짐"
                        },
                        tint = Color.Unspecified,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(4.dp))
        }


        item {
            ScheduleNotificationSettingCard(
                notificationSetting = notificationSetting,
                onNotificationSettingChange =
                    onNotificationSettingChange
            )
        }

        item {
            Spacer(modifier = Modifier.height(48.dp))
        }

        item {
            ArchiveNotificationSettingCard(
                notificationSetting = notificationSetting,
                onNotificationSettingChange =
                    onNotificationSettingChange
            )
        }

        item {
            Spacer(modifier = Modifier.height(120.dp))
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "로그아웃",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.error,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier
                        .clickable {
                            onLogout()
                        }
                        .padding(
                            horizontal = 8.dp,
                            vertical = 6.dp
                        )
                )
            }
        }
    }

    if (showUnlinkDialog && instagramUsername != null) {
        AccountUnlinkDialog(
            accountName = instagramUsername,
            onConfirm = {
                if (!isLinkLoading) {
                    isLinkLoading = true
                    linkErrorMessage = null

                    onUnlinkInstagram(
                        {
                            showUnlinkDialog = false
                            isLinkLoading = false
                        },
                        { message ->
                            linkErrorMessage = message
                            showUnlinkDialog = false
                            isLinkLoading = false
                        }
                    )
                }
            },
            onDismiss = {
                showUnlinkDialog = false
            }
        )
    }

    if (showLinkCodeDialog) {
        AccountLinkCodeDialog(
            linkCode = linkCode,
            errorMessage = linkErrorMessage,
            isLoading = isLinkLoading,
            onLinkComplete = {
                if (!isLinkLoading) {
                    isLinkLoading = true
                    linkErrorMessage = null

                    onCheckLinkStatus(
                        { status ->
                            isLinkLoading = false

                            if (status.linked) {
                                showLinkCodeDialog = false
                                linkErrorMessage = null
                            } else {
                                linkErrorMessage =
                                    "아직 연동이 확인되지 않았습니다. DM 전송 후 다시 확인해주세요."
                            }
                        },
                        { message ->
                            isLinkLoading = false
                            linkErrorMessage = message
                        }
                    )
                }
            },
            onDismiss = {
                if (!isLinkLoading) {
                    showLinkCodeDialog = false
                    linkErrorMessage = null
                }
            }
        )
    }
}