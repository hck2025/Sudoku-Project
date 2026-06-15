# Sudoku Android App

Simple Sudoku game implemented for Android using Java.

## 프로젝트 개요

- Android 앱으로 구현된 스도쿠 게임
- 9x9 보드 생성 및 숫자 입력 기능 제공
- 세 가지 난이도 선택(상/중/하)
- 셀 길게 누르면 메모 입력 모드 표시
- 숫자가 겹치면 충돌 표시

## 주요 기능

- 보드 생성: `BoardGenerator.java`
  - 3x3 매트릭스를 조합하여 9x9 스도쿠 보드 생성
  - 난수를 이용해 모양이 달라지는 퍼즐 생성
- 사용자 입력: `MainActivity.java`
  - 숫자 입력용 팝업 숫자판
  - 초기값은 클릭 불가로 표시
  - 난이도 변경 시 게임 초기화
  - 입력 충돌 체크 (행, 열, 3x3 그룹)
- 메모 기능: `CustomButton.java`, `MemoDialog.java`
  - 셀에 메모를 남기고 삭제 가능
  - 메모는 숫자가 채워지면 자동 제거
- UI 구조
  - `activity_main.xml`: 게임판, 난이도 라디오 버튼, 리셋 버튼, 숫자 입력판
  - `dialog.xml`: 메모 다이얼로그
  - `memo.xml`: 메모 표시용 그리드

## 프로젝트 구성

- `app/src/main/java/com/example/sudoku/`
  - `MainActivity.java`
  - `BoardGenerator.java`
  - `CustomButton.java`
  - `MemoDialog.java`
- `app/src/main/res/layout/`
  - `activity_main.xml`
  - `dialog.xml`
  - `memo.xml`
- Android Gradle 설정
  - `build.gradle` (루트 및 `app` 모듈)
  - `gradle/libs.versions.toml`
  - `settings.gradle`

## 빌드 및 실행

1. Android Studio에서 `Sudoku` 프로젝트 열기
2. Gradle 동기화 진행
3. Android 기기 또는 에뮬레이터 선택 후 실행

## 요구 사항

- Android SDK 36
- 최소 SDK 24
- Java 11 호환

## 개선 아이디어

- 퍼즐 완성 여부 자동 감지 및 축하 메시지 추가
- 타이머 및 점수 시스템
- 힌트 기능
- 게임 저장/불러오기
- 다양한 테마 및 색상 스타일

## 라이선스

이 프로젝트는 개인 학습용으로 작성된 예제입니다.
