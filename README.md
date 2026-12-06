# DueMate

DueMate is a mobile app for keeping track of what you owe and when it is due: subscriptions, bills, and documents. The same screens and account flow run on Android and iOS.

What you can do today:

- Open the app and land on a splash screen that checks whether you are already signed in.
- Create an account with your name, email, and password. The app sends your timezone with the registration request, then signs you in.
- Log in with email and password. A failed attempt stays on the form and shows the error.
- Stay signed in. The access token, name, and email are saved on the device, so the next launch skips login and opens the dashboard.
- See your name and email on the dashboard, then log out. Logging out clears the saved session and returns you to login.

Subscriptions, bills, and documents are the next pieces of the product. The dashboard is the home screen they will live on. Auth is wired to `api/v1/auth/login` and `api/v1/auth/register`.

This is a **Kotlin Multiplatform** project. Those screens, the navigation, the API client, and the saved session are written once in Kotlin and Compose. The Android and iOS projects are thin shells: they start the app and hand control to that shared module.

## Modules

| Module | What it is |
|---|---|
| `composeApp` | Shared code. Compose UI, ViewModels, use cases, API client, and local session storage. |
| `androidApp` | Android application. `MainActivity` shows the shared `App()`. |
| `iosApp` | iOS application. SwiftUI hosts the shared UI through `MainViewController()`. |

Inside `composeApp`, platform-specific code sits next to the shared code:

- `commonMain` — code that runs on both platforms
- `androidMain` — Android implementations (OkHttp, emulator API host)
- `iosMain` — iOS implementations (Darwin HTTP client, simulator API host)

## Requirements

- **Android Studio** with Android Gradle Plugin 9.4 support. Use **Rabbit 2 (2026.2.2)** or newer. Older studios stop at AGP 8.13 and will refuse to open this project.
- **JDK 17** or newer (Android Studio’s bundled JDK is fine)
- **Xcode 16+** with an iOS Simulator, only if you are running the iOS app
- A DueMate API on port **8000** for login and registration

## Run the Android app

1. Open this folder in Android Studio and wait for Gradle sync.
2. Select the **androidApp** run configuration.
3. Pick an emulator or a device and press Run.

From the terminal:

```bash
./gradlew :androidApp:installDebug
```

The Android emulator reaches a local API at `http://10.0.2.2:8000/`.

## Run the iOS app

1. Open Xcode once and install an iOS Simulator runtime (**Xcode → Settings → Components**).
2. In Android Studio, select the **iosApp** run configuration.
3. Pick a simulator and press Run.

The iOS Simulator reaches a local API at `http://127.0.0.1:8000/`.

You can also open `iosApp/iosApp.xcodeproj` in Xcode and run the **iosApp** scheme. The Xcode build compiles the shared Kotlin framework before launching the app.

The app bundle id is `com.duemate`. Change it in `iosApp/Configuration/Config.xcconfig` and in the Xcode target if you need a different id.

## Shared app flow

`App()` in `composeApp` is the same entry on both platforms. It opens `DueMateNavHost`:

1. **Splash** reads the saved session and sends you to the dashboard or to login.
2. **Login** and **Register** talk to the API and store the session with DataStore.
3. **Dashboard** shows the signed-in user and logs them out.

## Where to change things

| Task | Where |
|---|---|
| Add a screen | `composeApp/src/commonMain/kotlin/com/duemate/presentation` |
| Add a route | `core/navigation/AppRoute.kt` |
| Add an API call | `data/remote`, then a repository and use case |
| Change the API host | `AndroidApiConfig.kt` and `IosApiConfig.kt` |
| Android-only startup | `androidApp/src/main/kotlin/com/duemate` |
| iOS-only startup | `iosApp/iosApp/iOSApp.swift` and `ContentView.swift` |

Dependency versions live in `gradle/libs.versions.toml`.
