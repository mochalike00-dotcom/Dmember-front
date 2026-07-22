package com.example.scrapy.components

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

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