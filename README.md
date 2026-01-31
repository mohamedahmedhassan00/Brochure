# Brochures (NIA-style)

This app fetches brochure data from
`https://mobile-s3-test-assets.aws-sdlc-bonial.com/shelf.json`, filters for
`brochure` / `brochurePremium` within 5km, and renders them in a Compose grid.
Premium items span full width; portrait uses 2 columns and landscape uses 3.

## Architecture

- **UI**: Jetpack Compose + Material 3
- **State**: Unidirectional data flow (Flow -> ViewModel -> UI state)
- **DI**: Hilt with KSP
- **Data**: Retrofit + Kotlinx Serialization

### Data flow

`ShelfApi` -> `DefaultBrochureRepository` -> `GetBrochuresUseCase` ->
`BrochureViewModel` -> `BrochureScreen`

## File-by-file guide

### Root / Gradle

- `settings.gradle.kts`
  - Declares the Gradle settings and includes the `app` module.
- `build.gradle.kts`
  - Root build configuration; uses version catalogs for dependencies.
- `gradle.properties`
  - Global Gradle properties and Android build settings.
- `gradle/libs.versions.toml`
  - Central version catalog. Contains Kotlin/Compose/Hilt/KSP/Retrofit/Coil
    versions aligned with Now in Android tooling.
- `gradlew`, `gradlew.bat`, `gradle/wrapper/*`
  - Gradle wrapper scripts and wrapper configuration.

### App module config

- `app/build.gradle.kts`
  - App module setup: Compose enabled, Hilt plugin applied, KSP configured.
  - Declares dependencies: Compose, Hilt, Retrofit, OkHttp, Kotlinx Serialization,
    Coil, and test libraries.
- `app/proguard-rules.pro`
  - ProGuard/R8 rules for release builds (currently minimal default rules).

### App entry + manifest

- `app/src/main/AndroidManifest.xml`
  - Declares the app, INTERNET permission, and `MainActivity`.
  - Registers `BrochuresApplication` as the Hilt application class.
- `app/src/main/java/mo/study/brochures/BrochuresApplication.kt`
  - `@HiltAndroidApp` entry point required for Hilt code generation.
- `app/src/main/java/mo/study/brochures/MainActivity.kt`
  - Single-activity setup. Hosts `BrochureRoute` inside a `Scaffold`.

### Data layer (network + repository)

- `app/src/main/java/mo/study/brochures/data/remote/ShelfApi.kt`
  - Retrofit interface. `GET shelf.json` returns `ShelfResponse`.
- `app/src/main/java/mo/study/brochures/data/remote/ShelfModels.kt`
  - Kotlinx Serialization DTOs for the JSON response. Only fields needed by
    the app are modeled. Unknown fields are ignored by the Json config.
- `app/src/main/java/mo/study/brochures/data/repository/BrochureRepository.kt`
  - Repository contract. Exposes a `Flow<List<Brochure>>`.
- `app/src/main/java/mo/study/brochures/data/repository/DefaultBrochureRepository.kt`
  - Fetches the shelf JSON, maps only `brochure` / `brochurePremium` items into
    domain models, and emits the list via Flow on `Dispatchers.IO`.
- `app/src/main/java/mo/study/brochures/data/di/NetworkModule.kt`
  - Hilt module that provides `Json`, `OkHttpClient`, `Retrofit`, and `ShelfApi`.
- `app/src/main/java/mo/study/brochures/data/di/RepositoryModule.kt`
  - Hilt module that provides `BrochureRepository`.

### Domain layer (models + use case)

- `app/src/main/java/mo/study/brochures/domain/Brochure.kt`
  - Domain model used by UI and business logic.
  - `ContentType` maps raw API strings to strong types.
- `app/src/main/java/mo/study/brochures/domain/GetBrochuresUseCase.kt`
  - Applies the 5km distance filter and exposes a `Flow<List<Brochure>>`.
- `app/src/main/java/mo/study/brochures/domain/di/UseCaseModule.kt`
  - Hilt module providing `GetBrochuresUseCase`.

### UI layer (Compose + ViewModel)

- `app/src/main/java/mo/study/brochures/ui/BrochureViewModel.kt`
  - `@HiltViewModel` state holder. Uses a refresh `SharedFlow` to trigger
    loading and exposes `BrochureUiState` via `stateIn`.
  - Emits `Loading`, `Success`, or `Error` based on use case output.
- `app/src/main/java/mo/study/brochures/ui/BrochureScreen.kt`
  - `BrochureRoute` wires the ViewModel using `hiltViewModel()`.
  - `BrochureScreen` renders loading, error, empty, or grid states.
  - `BrochureGrid` uses `LazyVerticalGrid` with:
    - 2 columns in portrait, 3 in landscape
    - premium items spanning the full width
  - `BrochureCard` shows the image (Coil) and retailer name.
- `app/src/main/java/mo/study/brochures/ui/theme/Color.kt`
  - Color definitions for the Material 3 theme.
- `app/src/main/java/mo/study/brochures/ui/theme/Theme.kt`
  - Applies the app theme and system UI configuration.
- `app/src/main/java/mo/study/brochures/ui/theme/Type.kt`
  - Typography definitions for the theme.

### Resources

- `app/src/main/res/values/strings.xml`
  - App name and string resources.
- `app/src/main/res/values/themes.xml`, `app/src/main/res/values/colors.xml`
  - Theme and color resources used by the app theme.
- `app/src/main/res/drawable/ic_brochure_placeholder.xml`
  - Placeholder vector shown when a brochure image is missing or fails to load.
- `app/src/main/res/xml/backup_rules.xml`, `app/src/main/res/xml/data_extraction_rules.xml`
  - Android backup and data extraction configuration.
- `app/src/main/res/mipmap-*/ic_launcher*.webp` and
  `app/src/main/res/mipmap-anydpi/ic_launcher*.xml`
  - Launcher icons for different screen densities.
- `app/src/main/res/drawable/ic_launcher_foreground.xml`
  - Foreground layer for the adaptive launcher icon.

### Tests

- `app/src/test/java/mo/study/brochures/domain/GetBrochuresUseCaseTest.kt`
  - Unit tests for distance filtering and content type mapping.
- `app/src/test/java/mo/study/brochures/ExampleUnitTest.kt`
  - Default template unit test (can be removed or replaced).
- `app/src/androidTest/java/mo/study/brochures/ExampleInstrumentedTest.kt`
  - Default template instrumented test (can be expanded for UI testing).

## Build & test

- Unit tests: `./gradlew testDebugUnitTest`
- Assemble debug APK: `./gradlew assembleDebug`
