# Study With AI

`Study With AI`는 사용자가 작성한 학습 노트를 바탕으로 AI 질문 답변과
객관식 퀴즈를 제공하는 Android 학습 도우미 앱입니다.

## 주요 기능

- 학습 노트 작성, 저장, 상세 보기, 삭제
- 선택한 노트를 기반으로 OpenAI에 질문하고 답변 확인
- 선택한 노트에서 AI 객관식 문제 5개 생성
- 문제별 즉시 채점 및 복습이 필요한 핵심 개념 표시
- AI 질문 기록과 문제 풀이 결과를 활용한 학습 리포트
- 앱 실행 시간대 기록을 기반으로 한 집중 시간 분석

## 기술 스택

- Kotlin
- Jetpack Compose
- Material 3
- Android SharedPreferences
- OpenAI Responses API
- OpenAI Structured Outputs

## 실행 환경

- Android Studio
- Android SDK 36
- 최소 Android SDK 34
- JDK 11 이상
- OpenAI API Key

## 시작하기

1. Android Studio에서 프로젝트를 엽니다.
2. 프로젝트 루트의 `local.properties` 파일에 OpenAI API 키를 추가합니다.

```properties
OPENAI_API_KEY=발급받은_API_KEY
```

3. Gradle Sync를 실행합니다.
4. 에뮬레이터 또는 Android 기기에서 `app`을 실행합니다.

터미널에서 디버그 APK를 빌드하려면 다음 명령을 사용합니다.

```powershell
.\gradlew.bat :app:assembleDebug
```

## 사용 방법

1. `노트` 화면에서 제목, 과목, 학습 내용을 입력하고 저장합니다.
2. `AI 질문` 화면에서 노트를 선택하고 궁금한 내용을 질문합니다.
3. `문제` 화면에서 노트를 선택하고 `선택한 노트로 AI 문제 생성` 버튼을 누릅니다.
4. 생성된 문제를 풀고 즉시 채점 결과를 확인합니다.
5. `리포트` 화면에서 오답 기록, 복습 위험도, 집중 시간대를 확인합니다.

## AI 연동 방식

앱은 `https://api.openai.com/v1/responses` 주소로 직접 요청합니다.

- AI 질문: 선택한 노트와 사용자 질문을 함께 전달합니다.
- AI 문제 생성: 선택한 노트를 전달하고 JSON Schema 기반 Structured Outputs로
  객관식 문제 5개를 받습니다.
- 기본 모델: `gpt-5.4-mini`

## 보안 주의사항

현재 구조는 개인 로컬 개발 용도입니다. `local.properties` 파일은 Git에서
제외되지만, 디버그 APK에는 API 키가 포함됩니다. APK를 외부에 공유하거나
스토어에 배포하면 안 됩니다.

실제 서비스로 배포할 때는 Android 앱에서 OpenAI API를 직접 호출하지 말고,
API 키를 보관하는 별도 백엔드 서버를 통해 요청해야 합니다.

## 프로젝트 구조

```text
studywithai/
├─ app/
│  ├─ build.gradle.kts
│  └─ src/main/
│     ├─ AndroidManifest.xml
│     └─ java/com/example/studywithai/
│        └─ MainActivity.kt
├─ gradle/
├─ build.gradle.kts
├─ settings.gradle.kts
└─ local.properties
```

현재 주요 화면과 OpenAI 호출 로직은 `MainActivity.kt`에 구현되어 있습니다.
