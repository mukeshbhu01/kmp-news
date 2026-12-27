# KMP News

A Kotlin Multiplatform (KMP) and Compose Multiplatform news application targeting **Android** and **iOS**, structured using **Clean Architecture** and **feature-based modularization**.

---

## Module Dependency Graph

```mermaid
flowchart TD
    androidApp[":androidApp"]
    iosApp["iosApp (Xcode)"]
    shared[":shared"]

    subgraph Features
        feedUi[":features:feed:ui"]
        feedDomain[":features:feed:domain"]
        summaryUi[":features:summary:ui"]
        summaryDomain[":features:summary:domain"]
    end

    subgraph Data
        dataFeed[":data:feed<br/>(Android-only)"]
    end

    subgraph Core
        coreCommon[":core:common"]
        coreFramework[":core:framework<br/>(Android-only)"]
    end

    androidApp --> shared
    iosApp -. "Shared.framework" .-> shared

    shared --> feedUi
    shared --> feedDomain
    shared --> summaryUi
    shared --> summaryDomain
    shared -. "androidMain" .-> dataFeed

    feedUi --> feedDomain
    feedUi --> coreCommon
    summaryUi --> coreCommon

    dataFeed --> feedDomain
    dataFeed --> coreFramework
```

> Dashed line from `:shared` to `:data:feed` indicates an `androidMain`-only dependency (`implementation(project(":data:feed"))` lives in `shared`'s `androidMain` source set).

---

## Architecture & Module Responsibilities

The project contains **9 Gradle modules** (plus the `iosApp` Xcode entry point) organized into four layers:

### App / Entry Points

| Module | Targets | Plugins | Responsibility |
| --- | --- | --- | --- |
| `:androidApp` | Android App (`compileSdk 37.2`, `minSdk 29`) | `androidApplication`, `composeCompiler` | Android entry point (`MainActivity`, `NewsApplication`). Initializes Koin via `initKoin` and hosts `NewsApp()`. |
| `iosApp/` | iOS (Xcode) | — | SwiftUI host entry point that embeds `MainViewController()` from the static `Shared` framework. |
| `:shared` | Android, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `composeMultiplatform`, `composeCompiler`, `kotlinx-serialization` | Umbrella KMP module exporting `Shared.framework` for iOS. Hosts `NewsApp`, **Navigation 3** graph (`Routes.kt`, `NewsNavigation.kt`), Koin bootstrap (`AppModule.kt`), and platform-bound `expect`/`actual` `dataModule`. |

### Feature Modules (`:features:*`)

Each feature is split into **domain** (pure KMP business logic) and **ui** (Compose Multiplatform presentation):

| Module | Targets | Plugins | Responsibility |
| --- | --- | --- | --- |
| `:features:feed:domain` | `jvm`, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform` | Pure Kotlin domain layer for News Feed: models (`NewsFeed`, `NewsArticle`, `NewsSource`), repository contract (`NewsFeedRepository`), use case (`GetFeedUseCase`), and `domainModule`. |
| `:features:feed:ui` | Android, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `composeMultiplatform`, `composeCompiler` | Feed presentation layer: `NewsFeedScreen`, `NewsError`, `NewsViewModel`, `NewsUiState`, `presentationModule`, Coil 3 image loading, and Compose resources. |
| `:features:summary:domain` | `jvm`, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform` | Pure Kotlin domain module scaffold (`model/`, `usecase/`, `repository/`) for future summary business logic. |
| `:features:summary:ui` | Android, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `composeMultiplatform`, `composeCompiler` | Summary screen (`NewsSummaryScreen`), Compose resources, and `expect`/`actual` `NewsWebView` (Android `WebView` implemented; iOS stub). |

### Data Modules (`:data:*`)

| Module | Targets | Plugins | Responsibility |
| --- | --- | --- | --- |
| `:data:feed` | Android | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `kotlinx-serialization` | Implements `NewsFeedRepository` (`NewsFeedRepositoryImpl`), remote API service (`NewsFeedService` / `NewsFeedServiceImpl` using Ktor), serializable DTOs, DTO-to-domain mappers, and `feedDataModule`. |

### Core Modules (`:core:*`)

| Module | Targets | Plugins | Responsibility |
| --- | --- | --- | --- |
| `:core:common` | Android, `iosArm64`, `iosSimulatorArm64` | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `composeMultiplatform`, `composeCompiler` | Shared Compose UI primitives (`DrawScaffold`) and shared Compose resources (e.g., navigation icons). |
| `:core:framework` | Android | `kotlinMultiplatform`, `androidMultiplatformLibrary`, `kotlinx-serialization` | Shared networking infrastructure: Ktor `HttpClient` builder (`ContentNegotiation` + `kotlinx.serialization` JSON + `Logging`) and `expect`/`actual` `httpClientEngin()` (OkHttp on Android). |

---

## Project Dependencies Matrix

| Module | Direct Project Dependencies | Key External Libraries |
| --- | --- | --- |
| `:androidApp` | `:shared` | `androidx-activity-compose`, `koin-android`, `koin-test` |
| `:shared` | **commonMain:** `:features:feed:ui`, `:features:feed:domain`, `:features:summary:ui`, `:features:summary:domain`<br/>**androidMain:** `:data:feed` | `kotlinx-compose-ui`, `kotlinx-navigation` (Navigation 3), `koin-core`, `kotlinx-serialization-json`, `androidx-activity-compose` |
| `:features:feed:ui` | `:core:common`, `:features:feed:domain` | `kotlinx-compose-ui`, `koin-presentation`, `coil-image` (Coil 3 + Ktor 3) |
| `:features:feed:domain` | — | `koin-core`, `kotlinx-coroutines` |
| `:features:summary:ui` | `:core:common` | `kotlinx-compose-ui`, `koin-core` |
| `:features:summary:domain` | — | `koin-core`, `kotlinx-coroutines` |
| `:data:feed` | `:core:framework`, `:features:feed:domain` | `koin-core`, `ktor-client-okhttp` |
| `:core:common` | — | `kotlinx-compose-ui` |
| `:core:framework` | — | `ktor-content-negotiation`, `ktor-serialization-json`, `ktor-logging`, `ktor-client-okhttp`, `koin-core`, `koin-android`, `kotlinx-compose-ui` |

---

## Cross-Cutting Concerns

### Dependency Injection (Koin)
- `initKoin()` in [AppModule.kt](./shared/src/commonMain/kotlin/com/mobile/news/di/AppModule.kt) aggregates:
  - `presentationModule` from `:features:feed:ui`
  - `domainModule` from `:features:feed:domain`
  - `expect val dataModule: Module` from `:shared`:
    - `androidMain` → `feedDataModule` (`:data:feed`)
    - `iosMain` → empty `module { }` (placeholder)

### Navigation (Navigation 3)
- Defined in `:shared` under `com.mobile.news.navigation`:
  - [Routes.kt](./shared/src/commonMain/kotlin/com/mobile/news/navigation/Routes.kt): `@Serializable` `NavKey` destinations (`NewsFeed`, `NewsSummary(storyUrl)`) and polymorphic `SavedStateConfiguration`.
  - [NewsNavigation.kt](./shared/src/commonMain/kotlin/com/mobile/news/navigation/NewsNavigation.kt): `NavDisplay` hosting `NewsFeedScreen` and `NewsSummaryScreen`.

### Platform-Specific Abstractions (`expect` / `actual`)
| Abstraction | Module | `androidMain` | `iosMain` |
| --- | --- | --- | --- |
| `dataModule` | `:shared` | Provides `feedDataModule` | Empty `module { }` (WIP) |
| `httpClientEngin()` | `:core:framework` | `OkHttpEngine` | Not configured yet (module is Android-only) |
| `NewsWebView(url, modifier)` | `:features:summary:ui` | `AndroidView` + `WebView` | Empty stub (WIP) |

---

## Tech Stack

Defined in [libs.versions.toml](./gradle/libs.versions.toml):

- **Kotlin**: `2.5.0`
- **Android Gradle Plugin**: `9.5.3` (`compileSdk 37.2`, `minSdk 29`, `targetSdk 37`, JVM `21`)
- **Compose Multiplatform**: `1.13.0`
- **Navigation 3**: `1.2.0` (`navigation3-ui`) / Lifecycle `2.11.0`
- **Koin**: `4.2.2`
- **Ktor**: `3.6.3`
- **Coil 3**: `3.7.0`
- **kotlinx.coroutines**: `1.11.0`
- **kotlinx.serialization**: `1.13.0`

---

## Current Platform Status & Notes

- **Android**: Full end-to-end flow (feed fetching via Ktor/OkHttp, Koin DI wiring, Coil image loading, and `WebView` article summary).
- **iOS**: Compiles with Compose Multiplatform, but `:data:feed` and `:core:framework` are currently Android-only. To enable full runtime support on iOS:
  1. Add `iosArm64()` and `iosSimulatorArm64()` targets to `:core:framework` and `:data:feed`.
  2. Add `io.ktor:ktor-client-darwin` and an `iosMain` `actual` for `httpClientEngin()`.
  3. Move `implementation(project(":data:feed"))` from `androidMain` to `commonMain` in `:shared` (and wire `feedDataModule` in `commonMain`).
  4. Implement `WKWebView` via `UIKitView` in `NewsWebView.ios.kt`.
- **Minor cleanup opportunities**:
  - `initKoin(config)` in [AppModule.kt](./shared/src/commonMain/kotlin/com/mobile/news/di/AppModule.kt) currently does not call `includes(config)`, so the `androidContext(...)` lambda passed from `NewsApplication` is ignored.
  - Several library modules (`:core:common`, `:features:feed:ui`, `:features:summary:ui`) declare `binaries.framework { baseName = "Shared" }`, which is only needed on the umbrella `:shared` module.
  - `:features:summary:domain` is currently an empty scaffold and is not yet depended on by `:features:summary:ui`.

---

## Running & Testing

- **Android app**: `./gradlew :androidApp:assembleDebug`
- **iOS app**: Open [./iosApp](./iosApp) in Xcode and run.
- **Android host tests**: `./gradlew :shared:testAndroidHostTest`
- **iOS simulator tests**: `./gradlew :shared:iosSimulatorArm64Test`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html).
