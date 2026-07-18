# Dmember Frontend

## 소개
Dmember Android Frontend 프로젝트입니다.

## 개발 환경
- Kotlin
- Jetpack Compose
- Android Studio

## 현재 구현 현황
- Home:
  데이터 구조 정리(메인 위 박스, 아래 박스)
  , 하단 네비게이션 구현

- Archive:
  보관함 화면 구현

- Calendar:
  캘린더 화면 기본 구현
  <br>달력 UI 구현
  <br>날짜 클릭 기능 구현
  <br>날짜 포맷 정리
  <br>일정 있는 날짜 자동 점 표시
  <br>연도/월 하드코딩 제거
  <br>달력 자동 생성
  <br>이전 달/  다음 달 이동

- Notifications:
- 알림 설정 구조 구현
- NotificationSetting 데이터 구조 추가
- schedule 알림 ON/OFF 상태 관리
- schedule 알림 방식 AI 추천 / 직접 설정 분리
- 직접 설정 시 D-n 값 입력 구조 구현
- wishlist / study / ideas 알림 ON/OFF 상태 관리
- 저장일 기준 D+n 값 입력 구조 구현
- MyPage에서 설정한 알림 값이 Notification 화면에 반영되도록 연결

  
- My Page:
  계정 2개 mock data
  , 연동됨 / 연동 해제됨 표시
  , 클릭하면 팝업
  , 예 / 아니요 처리
  , 연동됨은 동시에 1개만 가능
  , schedule 알림 ON/OFF
  , schedule: AI 추천 / 직접 설정 선택
  , 직접 설정 시 D-n 입력 가능
  , OFF면 설정 영역 비활성 느낌


## 실행 화면

<p>
  <img src="images/Screenshot_20260716_095156.png" width="220">
  <img src="images/Screenshot_20260716_095236.png" width="220">
  <img src="images/Screenshot_20260716_095245.png" width="220">
  <img src="images/Screenshot_20260716_095251.png" width="220">
  <img src="images/Screenshot_20260716_095258.png" width="220">
</p>
