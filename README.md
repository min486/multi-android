# multi-android

Kotlin + Jetpack Compose 기반의 멀티모듈 MVI 아키텍처 연습 프로젝트

[JSONPlaceholder](https://jsonplaceholder.typicode.com/) API를 활용해 post 목록 조회 및 상세화면을 구현함

## 기술 스택

- Language - Kotlin
- UI - Jetpack Compose
- Architecture - MVI, Multi-Module, Clean Architecture
- DI - Hilt
- Network - Retrofit
- Serialization - Kotlinx Serialization
- Navigation - Navigation3
- Async - Coroutines, Flow

## 모듈 구조

```bash
multi-android
├── app             # 앱 진입점, Navigation 설정, DI 루트
├── presentation    # UI 레이어 (Screen, ViewModel, MVI 구성요소)
├── domain          # 비즈니스 로직 (Model, Repository 인터페이스, UseCase)
├── data            # 데이터 레이어 (API, DTO, Repository 구현체)
└── core            # 공통 인프라 (Retrofit/OkHttp 설정)
```

## 모듈 의존성

```
app
 └──→ presentation
 └──→ data
 └──→ domain
 └──→ core

presentation
 └──→ domain

data
 └──→ domain
 └──→ core
```

## 아키텍처

### MVI 패턴

단방향 데이터 흐름으로 UI 상태를 관리함

```
View → Intent → ViewModel → State → View
                    ↓
               SideEffect (일회성 이벤트)
```

### Clean Architecture 레이어

```
presentation  →  domain  ←  data
                              ↓
                            core
```
