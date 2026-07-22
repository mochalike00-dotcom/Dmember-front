package com.example.scrapy.data

import com.example.scrapy.model.ArchiveItem
import com.example.scrapy.model.ConnectedAccount

val mockArchiveItems = listOf(
    ArchiveItem(
        id = 1,
        category = "schedule",
        title = "대학생 마케팅 아이디어 공모전",
        description = "대학생을 대상으로 한 마케팅 아이디어 공모전",
        date = "2026-07-24",
        createdAt = "2026-07-15",
        tags = listOf("대학생", "마케팅", "공모전"),
        url = "..."
    ),

    ArchiveItem(
        id = 2,
        category = "schedule",
        title = "AI 해커톤 신청 마감",
        description = "팀 빌딩 전에 신청서 제출 필요",
        date = "2026-08-05",
        createdAt = "2026-07-05",
        tags = listOf("해커톤", "AI", "마감"),
        url = "..."
    ),

    ArchiveItem(
        id = 3,
        category = "wishlist",
        title = "성수 팝업스토어",
        description = "나중에 가보고 싶은 공간",
        createdAt = "2026-07-13",
        tags = listOf("성수", "팝업"),
        url = "..."
    ),
    ArchiveItem(
        id = 4,
        category = "study",
        title = "Kotlin Compose 정리글",
        description = "안드로이드 UI 공부용",
        createdAt = "2026-07-12",
        tags = listOf("개발", "프론트", "UI"),
        url = "..."
    ),
    ArchiveItem(
        id = 5,
        category = "ideas",
        title = "인스타 카드 UI 레퍼런스",
        description = "프로젝트 디자인 참고",
        createdAt = "2026-07-11",
        tags = listOf("UI", "레퍼런스"),
        url = "..."
    ),

    ArchiveItem(
        id = 6,
        category = "schedule",
        title = "HICC프로젝트마감",
        description = "마감일 전 제출하기",
        date = "2026-08-11",
        createdAt = "2026-07-05",
        tags = listOf("Hicc", "마감"),
        url = "..."
    ),


    )


val mockConnectedAccounts = listOf(
    ConnectedAccount(
        id = 1,
        name = "user1",
        isConnected = true
    ),
    ConnectedAccount(
        id = 2,
        name = "user2",
        isConnected = false
    )
)
