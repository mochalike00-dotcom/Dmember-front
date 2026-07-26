package com.example.scrapy.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.scrapy.R
import com.example.scrapy.model.ConnectedAccount
import com.example.scrapy.model.NotificationSetting

@Composable
fun AccountLinkCodeDialog(
    linkCode: String,
    onDismiss: () -> Unit,
    onLinkComplete: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 27.dp)
                .border(
                    width = 0.4.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(10.dp)
                ),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 18.dp,
                        vertical = 22.dp
                    )
            ) {
                Text(
                    text = "연동 코드",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    linkCode.forEach { digit ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                                .border(
                                    width = 0.3.dp,
                                    color = Color.Black,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .background(
                                    color = Color.White,
                                    shape = RoundedCornerShape(8.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = digit.toString(),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                }

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "인스타그램 @Dmember 디엠으로 연동 코드를 전송해주세요",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    lineHeight = 19.sp,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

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
                        text = "확인",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier
                            .clickable {
                                onLinkComplete()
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
fun AccountLinkItem(
    account: ConnectedAccount,
    onStatusClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 14.dp,
                vertical = 13.dp
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "@${account.name.removePrefix("@")}",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        Text(
            text = if (account.isConnected) {
                "연동됨"
            } else {
                "연동 해제됨"
            },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = if (account.isConnected) {
                Color(0xFF3FAE5A)
            } else {
                Color.Black.copy(alpha = 0.35f)
            },
            modifier = Modifier
                .clickable {
                    onStatusClick()
                }
                .padding(
                    horizontal = 4.dp,
                    vertical = 2.dp
                )
        )
    }
}

@Composable
fun AccountConnectionDialog(
    account: ConnectedAccount,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 27.dp)
                .border(
                    width = 0.4.dp,
                    color = Color.Black,
                    shape = RoundedCornerShape(10.dp)
                ),
            shape = RoundedCornerShape(10.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (account.isConnected) {
                            "@${account.name.removePrefix("@")} 연동을 해제하시겠습니까?"
                        } else {
                            "@${account.name.removePrefix("@")} 계정을 연동하시겠습니까?"
                        },
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(
                            color = Color(0xFFE9E9E9)
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                onConfirm()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "예",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Black
                        )
                    }

                    VerticalDivider(
                        modifier = Modifier
                            .fillMaxHeight(),
                        thickness = 0.4.dp,
                        color = Color.Black
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clickable {
                                onDismiss()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "아니요",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = Color.Red
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScheduleNotificationSettingCard(
    notificationSetting: NotificationSetting,
    onNotificationSettingChange: (NotificationSetting) -> Unit
) {
    val isPushEnabled = notificationSetting.schedulePushEnabled
    val selectedMode = notificationSetting.scheduleMode
    val isManualMode = selectedMode == "MANUAL"

    val manualDaysBefore =
        notificationSetting.scheduleDaysBefore
            .takeIf { it > 0 }
            ?.toString()
            .orEmpty()

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // schedule + push 알림
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "schedule",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Row(
                modifier = Modifier.clickable {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            schedulePushEnabled = !isPushEnabled
                        )
                    )
                },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "push 알림",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isPushEnabled) {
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
                        if (isPushEnabled) {
                            R.drawable.on_icon
                        } else {
                            R.drawable.off_icon
                        }
                    ),
                    contentDescription = if (isPushEnabled) {
                        "push 알림 켜짐"
                    } else {
                        "push 알림 꺼짐"
                    },
                    tint = Color.Unspecified,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(
            modifier = Modifier.height(7.dp)
        )

        // AI 추천 / 직접 설정 박스
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFE9E9E9),
                    shape = RoundedCornerShape(10.dp)
                )
        ) {
            NotificationModeItem(
                text = "AI 추천",
                isSelected = selectedMode == "AI",
                onClick = {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            scheduleMode = "AI"
                        )
                    )
                }
            )

            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 14.dp),
                thickness = 0.4.dp,
                color = Color.Black.copy(alpha = 0.1f)
            )

            NotificationModeItem(
                text = "직접 설정",
                isSelected = selectedMode == "MANUAL",
                onClick = {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            scheduleMode = "MANUAL"
                        )
                    )
                }
            )
        }

        Spacer(
            modifier = Modifier.height(9.dp)
        )

        // 마감일 전 D-n일
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "마감일 전 D-",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = if (isManualMode) {
                    Color.Black
                } else {
                    Color.Black.copy(alpha = 0.3f)
                }
            )

            Spacer(
                modifier = Modifier.width(4.dp)
            )

            BasicTextField(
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
                enabled = isManualMode,
                singleLine = true,
                textStyle = TextStyle(
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isManualMode) {
                        Color.Black
                    } else {
                        Color.Black.copy(alpha = 0.3f)
                    },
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
                        if (manualDaysBefore.isEmpty()) {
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
    }
}

@Composable
private fun NotificationModeItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(
                horizontal = 14.dp,
                vertical = 13.dp
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black
        )

        if (isSelected) {
            Icon(
                painter = painterResource(R.drawable.check_icon),
                contentDescription = "선택됨",
                tint = Color.Unspecified,
                modifier = Modifier.size(18.dp)
            )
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
        notificationSetting.archiveDaysAfter
            .takeIf { it > 0 }
            ?.toString()
            .orEmpty()

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // 카테고리 제목 + push 알림
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "wishlist / study / ideas",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Row(
                modifier = Modifier.clickable {
                    onNotificationSettingChange(
                        notificationSetting.copy(
                            archivePushEnabled = !isPushEnabled
                        )
                    )
                },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "push 알림",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )

                Spacer(
                    modifier = Modifier.width(6.dp)
                )

                Icon(
                    painter = painterResource(
                        if (isPushEnabled) {
                            R.drawable.on_icon
                        } else {
                            R.drawable.off_icon
                        }
                    ),
                    contentDescription = if (isPushEnabled) {
                        "push 알림 켜짐"
                    } else {
                        "push 알림 꺼짐"
                    },
                    tint = Color.Unspecified,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        // 저장일로부터 D+n일 뒤
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "저장일로부터 D+",
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )

            Spacer(
                modifier = Modifier.width(4.dp)
            )

            BasicTextField(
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
                            )
                            .padding(
                                horizontal = 8.dp,
                                vertical = 4.dp
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        if (daysAfterSaved.isEmpty()) {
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
    }
}
