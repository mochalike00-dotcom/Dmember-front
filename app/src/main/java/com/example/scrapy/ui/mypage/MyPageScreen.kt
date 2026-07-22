package com.example.scrapy.ui.mypage

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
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
        modifier = modifier
            .fillMaxSize(),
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
                text = "My page",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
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
                        contentDescription = "계정 연동 추가"
                    )
                }
            }
        }

        items(
            items = connectedAccounts,
            key = { account ->
                account.name
            }
        ) { account ->
            AccountLinkItem(
                account = account,
                onStatusClick = {
                    selectedAccount = account
                    showAccountDialog = true
                }
            )
        }

        item {
            Text(
                text = "알림 설정",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            ScheduleNotificationSettingCard(
                notificationSetting = notificationSetting,
                onNotificationSettingChange =
                    onNotificationSettingChange
            )
        }

        item {
            ArchiveNotificationSettingCard(
                notificationSetting = notificationSetting,
                onNotificationSettingChange =
                    onNotificationSettingChange
            )
        }

        item {
            OutlinedButton(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "로그아웃",
                    color = MaterialTheme.colorScheme.error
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