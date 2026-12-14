# Dmember - Frontend

> 인스타그램 DM으로 저장한 정보를 AI가 자동으로 분류하고 관리해 주는 서비스

## 1. 프로젝트 소개

**Dmember**는 인스타그램 DM으로 서비스 계정에 공유한 게시물과 텍스트를 AI가 분석하여 자동으로 분류하고, 사용자가 앱에서 편리하게 확인하고 관리할 수 있도록 돕는 서비스입니다.

프론트엔드는 Android 앱으로 구현했으며, 사용자가 저장한 정보를 확인하고 일정 및 알림을 관리할 수 있는 기능을 제공합니다.

  <p align="center">
  <img src="./images/ArchiveScreen.png" width="18%" />
  <img src="./images/CalendarScreen.png" width="18%" />
  <img src="./images/HomeScreen.png" width="18%" />
  <img src="./images/NotificationScreen.png" width="18%" />
  <img src="./images/MypagesScreen.png" width="18%" />
</p>

## 2. 주요 기능

| 기능 | 설명 |
|---|---|
| 홈 화면 | 태그 검색, 긴급 일정 및 최근 저장 항목 확인 |
| 아카이브 | AI가 분류한 저장 항목 조회 및 상세 내용 확인 |
| 일정 관리 | AI가 추출한 일정 확인 및 개인 일정 추가 |
| 캘린더 | 날짜별 일정 확인 |
| 알림 | 일정 관련 알림 목록 확인 및 읽음 처리 |
| 마이페이지 | 인스타그램 계정 연동 및 해제, 알림 설정, 로그아웃 |

## 3. 기술 스택

| 분류 | 기술 |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose |
| Design | Material 3 |
| Architecture | MVVM |
| Network | Retrofit2, OkHttp |
| Push Notification | Firebase Cloud Messaging |
| Local Storage | SharedPreferences |

## 4. 아키텍처

MVVM 구조를 중심으로 UI와 데이터 처리 로직을 분리하여 구현했습니다.

```text
MainActivity
    |
    v
Jetpack Compose UI
    |
    v
ViewModel
    |
    v
Retrofit API
    |
    v
Spring Boot Backend
```

- **View**: Jetpack Compose를 활용한 화면 구성
- **ViewModel**: 화면에 필요한 데이터 및 UI 상태 관리
- **Data Layer**: Retrofit을 활용한 서버 API 통신
- **Backend**: 사용자 정보, 저장 항목, 일정 및 알림 데이터 처리

## 5. 주요 구현 내용

### 5-1. Instagram 계정 연동

- 백엔드에서 발급한 연동 코드를 활용하여 인스타그램 계정 연동
- 연동 상태 조회 및 연동 해제
- 연동된 계정으로 전송한 DM을 백엔드에서 처리할 수 있도록 연결

### 5-2. 데이터 및 API 연동

- Retrofit2와 OkHttp를 활용한 REST API 통신
- JWT 기반 인증 토큰 관리
- 로그인 및 회원가입 기능 구현
- 저장 항목, 일정, 알림 관련 API 연동

### 5-3. 일정 및 알림 관리

- AI가 분류한 일정 정보 조회
- 사용자가 직접 일정 추가
- 일정 관련 알림 목록 조회 및 읽음 처리
- Firebase Cloud Messaging을 활용한 디바이스 토큰 등록 및 푸시 알림 수신 처리

## 6. 프로젝트를 통해 배운 점

- Jetpack Compose를 활용한 선언형 UI 개발 경험
- MVVM 구조를 기반으로 한 화면 및 데이터 관리
- Retrofit을 활용한 백엔드 API 연동 경험
- JWT를 활용한 사용자 인증 및 토큰 관리
- Firebase Cloud Messaging을 활용한 푸시 알림 구현
- Meta Developer 플랫폼을 활용한 Instagram DM 연동 환경 구축
- 프론트엔드, 백엔드, 디자이너 간의 협업을 통한 기능 개선 경험

## 7. 프로젝트 구조

```text
app/
└── src/
    └── main/
        ├── java/
        │   └── ...
        │       ├── api/
        │       ├── data/
        │       ├── service/
        │       ├── viewmodel/
        │       └── ...
        └── res/
```

※ 실제 패키지 및 디렉터리 구성에 맞게 수정해 주세요.

## 8. 관련 저장소

- **Frontend**: Dmember Android Application
- **Backend**: Dmember Spring Boot Server

## Related Repositories
- Backend: [github.com/Dmember/Dmember](https://github.com/Dmember/Dmember-back)
