# Dmember Frontend

## 소개
Dmember Android Frontend 프로젝트입니다.

## 개발 환경
- Kotlin
- Jetpack Compose
- Android Studio

## 현재 구현 현황
- Home:
  <br>데이터 구조 정리(메인 위 박스, 아래 박스)
  <br>하단 네비게이션 구현<br>

- Archive:
  보관함 화면 구현<br>

- Calendar:
  <br>캘린더 화면 기본 구현
  <br>달력 UI 구현
  <br>날짜 클릭 기능 구현
  <br>날짜 포맷 정리
  <br>일정 있는 날짜 자동 점 표시
  <br>연도/월 하드코딩 제거
  <br>달력 자동 생성
  <br>이전 달/  다음 달 이동<br>

- Notifications:
  <br>알림 설정 구조 구현:
  <br>NotificationSetting 데이터 구조 추가
  <br>schedule 알림 ON/OFF 상태 관리
  <br>schedule 알림 방식 AI 추천 / 직접 설정 분리
  <br>직접 설정 시 D-n 값 입력 구조 구현
  <br>wishlist / study / ideas 알림 ON/OFF 상태 관리
  <br>저장일 기준 D+n 값 입력 구조 구현
  <br>MyPage에서 설정한 알림 값이 Notification 화면에 반영되도록 연결<br>
  
  <br>알림 화면 구현:
  <br>NotificationScreen 기본 UI 구현
  <br>schedule 알림 섹션 구현
  <br>wishlist / study / ideas 알림 섹션 구현
  <br>각 섹션 오른쪽에 현재 알림 설정값 표시
  <br>schedule 알림은 D-n / AI 추천 / OFF 표시
  <br>wishlist / study / ideas 알림은 D+n / OFF 표시
  <br>알림 리스트를 LazyColumn으로 변경하여 스크롤 가능하게 구현
  <br>리스트 아이템 내부 extraText 제거
  <br>알림 카드에는 제목 + 태그만 표시<br>
  
  <br>알림 데이터 구조 정리:
  <br>ReminderItem 데이터 클래스 추가
  <br>ArchiveItem과 ReminderItem 역할 분리
  <br>ArchiveItem은 스크랩 원본 데이터로 사용
  <br>ReminderItem은 알림 하나를 나타내는 데이터로 사용
  <br>notificationId를 기준으로 알림 하나하나 구분
  <br>한 게시물에 여러 알림이 올 수 있는 구조로 확장<br>

  <br>알림 읽음 처리 구현:
  <br>읽지 않은 알림은 카드 오른쪽 위 빨간 점 표시
  <br>ScrapListItem에 showUnreadDot 옵션 추가
  <br>readNotificationIds 상태 추가
  <br>알림 클릭 시 해당 notificationId를 읽음 처리
  <br>클릭한 알림의 빨간 점만 사라지도록 구현
  <br>ArchiveItem.id가 아니라 ReminderItem.notificationId 기준으로 읽음 처리<br>

  <br>한 게시물 여러 알림 테스트 구현:
  <br>flatMap을 사용해 한 ArchiveItem에서 여러 ReminderItem 생성
  <br>같은 게시물에 D-7, D-3, D-Day 같은 여러 알림이 생기는 상황 테스트
  <br>같은 게시물이 여러 번 보여도 각각 다른 notificationId를 가지도록 구현
  <br>하나의 알림만 클릭했을 때 해당 알림의 빨간 점만 사라지는지 확인<br>

  

  
- My Page:
  <br>연동됨 / 연동 해제됨 표시
  <br>클릭하면 팝업
  <br>예 / 아니요 처리
  <br>연동됨은 동시에 1개만 가능
  <br>schedule 알림 ON/OFF
  <br>schedule: AI 추천 / 직접 설정 선택
  <br>직접 설정 시 D-n 입력 가능
  <br>OFF면 설정 영역 비활성 느낌


## 실행 화면

<p>
  <img src="images/Screenshot_20260716_095156.png" width="220">
  <img src="images/Screenshot_20260716_095236.png" width="220">
  <img src="images/Screenshot_20260716_095245.png" width="220">
  <img src="images/Screenshot_20260718_210317.png" width="220">
  <img src="images/Screenshot_20260716_095258.png" width="220">
</p>
