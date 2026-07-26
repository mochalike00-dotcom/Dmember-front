package com.example.scrapy.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.scrapy.R
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.draw.drawBehind
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding


@Composable
fun BottomNavigationBar(
    selectedTab: String,
    onTabSelected: (String) -> Unit
) {
    val navigationItems = listOf(
        Triple("archive", R.drawable.archive_icon, "보관함"),
        Triple("calendar", R.drawable.calendar_icon, "캘린더"),
        Triple("home", R.drawable.home_icon, "홈"),
        Triple(
            "notification",
            R.drawable.notification_icon,
            "알림"
        ),
        Triple("my", R.drawable.mypage_icon, "마이페이지")
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color.White),
        verticalAlignment = Alignment.CenterVertically
    ) {
        navigationItems.forEach { (tab, iconResource, description) ->
            val isSelected = selectedTab == tab

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .drawBehind {
                        if (isSelected) {
                            val lineWidth = size.width
                            val startX = (size.width - lineWidth) / 2f
                            val strokeWidth = 2.5.dp.toPx()

                            drawLine(
                                color = Color.Black,
                                start = Offset(
                                    x = startX,
                                    y = strokeWidth / 2f
                                ),
                                end = Offset(
                                    x = startX + lineWidth,
                                    y = strokeWidth / 2f
                                ),
                                strokeWidth = strokeWidth
                            )
                        }
                    }
                    .clickable {
                        onTabSelected(tab)
                    }
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(
                            top = 7.dp,
                            bottom = 7.dp
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(iconResource),
                        contentDescription = description,
                        tint = if (isSelected) {
                            Color.Black
                        } else {
                            Color.Unspecified
                        },
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}