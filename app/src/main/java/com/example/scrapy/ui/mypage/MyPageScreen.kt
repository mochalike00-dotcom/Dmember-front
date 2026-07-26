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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scrapy.components.AccountConnectionDialog
import com.example.scrapy.components.AccountLinkCodeDialog
import com.example.scrapy.components.AccountLinkItem
import com.example.scrapy.components.ArchiveNotificationSettingCard
import com.example.scrapy.components.ScheduleNotificationSettingCard
import com.example.scrapy.data.mockConnectedAccounts
import com.example.scrapy.model.ConnectedAccount
import com.example.scrapy.model.NotificationSetting

@Composable
fun MyPageScreen(
    modifier: Modifier = Modifier,
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit,
    onLogout: () -> Unit
) {
    var connectedAccounts by remember {
        mutableStateOf(mockConnectedAccounts)
    }

    var selectedAccount by remember {
        mutableStateOf<ConnectedAccount?>(null)
    }

    var showAccountDialog by remember {
        mutableStateOf(false)
    }

    var showLinkCodeDialog by remember {
        mutableStateOf(false)
    }

    var linkCode by remember {
        mutableStateOf("")
    }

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

                IconButton(
                    onClick = {
                        linkCode = (100000..999999)
                            .random()
                            .toString()

                        showLinkCodeDialog = true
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

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFE9E9E9),
                        shape = RoundedCornerShape(10.dp)
                    )
            ) {
                connectedAccounts.forEachIndexed { index, account ->
                    AccountLinkItem(
                        account = account,
                        onStatusClick = {
                            selectedAccount = account
                            showAccountDialog = true
                        }
                    )

                    if (index != connectedAccounts.lastIndex) {
                        HorizontalDivider(
                            modifier = Modifier.padding(horizontal = 14.dp),
                            thickness = 0.4.dp,
                            color = Color.Black.copy(alpha = 0.1f)
                        )
                    }
                }
            }
        }
        item {
            Spacer(modifier = Modifier.height(48.dp))
        }

        item {
            Text(
                text = "알림 설정",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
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

    if (showAccountDialog && selectedAccount != null) {
        AccountConnectionDialog(
            account = selectedAccount!!,
            onConfirm = {
                val clickedAccount = selectedAccount!!

                connectedAccounts =
                    if (clickedAccount.isConnected) {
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
                                isConnected =
                                    account.name == clickedAccount.name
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

    if (showLinkCodeDialog) {
        AccountLinkCodeDialog(
            linkCode = linkCode,
            onDismiss = {
                showLinkCodeDialog = false
            },
            onLinkComplete = {
                showLinkCodeDialog = false
            }
        )
    }
}