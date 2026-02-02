# Brochures

This app fetches brochure data from
`https://mobile-s3-test-assets.aws-sdlc-bonial.com/shelf.json`, filters for
`brochure` / `brochurePremium` within 5km, and renders them in a Compose grid.
Premium items span full width; portrait uses 2 columns and landscape uses 3.
The base URL is defined in the data module BuildConfig, and a custom serializer
skips non-brochure payloads.

## Architecture

- **UI**: Jetpack Compose + Material 3 + Navigation Compose
- **State**: ViewModel + StateFlow, refresh via SharedFlow
- **DI**: Hilt with KSP
- **Data**: Retrofit + Kotlinx Serialization (custom content serializer)
- **Modules**: app, data, domain, screens, core-ui, build-logic

### Data flow

`ShelfApi` -> `DefaultBrochureRepository` -> `GetBrochuresUseCase` ->
`BrochureViewModel` -> `BrochureScreen` / `BrochureContent`

### Tests

- `domain/src/test/java/mo/study/brochures/domain/GetBrochuresUseCaseTest.kt`
  - Unit tests for distance filtering and content type mapping.

## Build & test

- Unit tests: `./gradlew testDebugUnitTest`
- Assemble debug APK: `./gradlew assembleDebug`
