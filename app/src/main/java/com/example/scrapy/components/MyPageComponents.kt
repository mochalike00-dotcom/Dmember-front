package com.example.scrapy.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.example.scrapy.model.ConnectedAccount
import com.example.scrapy.model.NotificationSetting

@Composable
fun AccountLinkCodeDialog(
    linkCode: String,
    onDismiss: () -> Unit,
    onLinkComplete: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        ),
        modifier = Modifier
            .fillMaxWidth(0.97f),

        title = {
            Text(
                text = "연동 코드",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    linkCode.forEach { digit ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(65.dp)
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = digit.toString(),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "인스타그램 “@Dmember” 디엠으로 연동 코드를 전송해주세요",
                    fontSize = 13.sp
                )

            }
        },
        confirmButton = {
            TextButton(
                onClick = onLinkComplete
            ) {
                Text("확인")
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
    val isPushEnabled = notificationSetting.schedulePushEnabled
    val selectedMode = notificationSetting.scheduleMode
    val manualDaysBefore =
        notificationSetting.scheduleDaysBefore.toString()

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
                    text = if (isPushEnabled) "push알림 ON" else "push알림 OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onNotificationSettingChange(
                            notificationSetting.copy(
                                schedulePushEnabled = !isPushEnabled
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
                }
            ) {
                Text(
                    text = if (selectedMode == "AI") {
                        "✓ AI 추천"
                    } else {
                        "AI 추천"
                    }
                )
            }

            Button(
                onClick = {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            scheduleMode = "MANUAL"
                        )
                    )
                }
            ) {
                Text(
                    text = if (selectedMode == "MANUAL") {
                        "✓ 직접 설정"
                    } else {
                        "직접 설정"
                    }
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "마감일 전 D-",
                    fontSize = 14.sp,
                    color = if (isManualMode) {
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

                        val days =
                            numberText.toIntOrNull() ?: 0

                        onNotificationSettingChange(
                            notificationSetting.copy(
                                scheduleDaysBefore = days
                            )
                        )
                    },
                    enabled = isManualMode,
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )

                Text(
                    text = "일",
                    fontSize = 14.sp,
                    color = if (isManualMode) {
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
    val isPushEnabled = notificationSetting.archivePushEnabled
    val daysAfterSaved =
        notificationSetting.archiveDaysAfter.toString()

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
                    text = if (isPushEnabled) "push알림 ON" else "push알림 OFF",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable {
                        onNotificationSettingChange(
                            notificationSetting.copy(
                                archivePushEnabled = !isPushEnabled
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
                    fontSize = 14.sp
                )

                OutlinedTextField(
                    value = daysAfterSaved,
                    onValueChange = { value ->
                        val numberText = value.filter { char ->
                            char.isDigit()
                        }

                        val days =
                            numberText.toIntOrNull() ?: 0

                        onNotificationSettingChange(
                            notificationSetting.copy(
                                archiveDaysAfter = days
                            )
                        )
                    },
                    modifier = Modifier.width(80.dp),
                    singleLine = true,
                    placeholder = {
                        Text("n")
                    }
                )

                Text(
                    text = "일 뒤",
                    fontSize = 14.sp
                )
            }
        }
    }
}
