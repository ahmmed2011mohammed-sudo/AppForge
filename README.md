# AppForge

AppForge is a lightweight Arabic-first web code editor packaged in an Android WebView.

## Repository layout

The Android Gradle project lives in `app forge/` (the directory name contains a space).

- `app forge/settings.gradle` — Gradle project configuration.
- `app forge/build.gradle` — Android Gradle Plugin version.
- `app forge/app/build.gradle` — Android application configuration.
- `app forge/app/src/main/AndroidManifest.xml` — Android app declaration.
- `app forge/app/src/main/java/com/appforge/studio/MainActivity.java` — WebView entry point.
- `app forge/app/src/main/assets/www/index.html` — bundled application page.
- `app forge/app/src/main/assets/www/app.js` — editor and preview logic.
- `app forge/app/src/main/assets/www/style.css` — interface styles.

## Build the APK locally

Requirements: JDK 17, Android SDK, and Gradle 8.7.

From the repository root:

```bash
cd "app forge"
gradle --no-daemon assembleDebug
```

The debug APK is generated at:

```
app forge/app/build/outputs/apk/debug/app-debug.apk
```

## Build with GitHub Actions

The workflow at `.github/workflows/build-apk.yml` runs on pushes to the Android project, pull requests targeting `main`, and manual dispatch.

After a successful run, download the `AppForge-debug-apk` artifact from the workflow run's **Artifacts** section. This is a debug APK for testing, not a Play Store release-signed package.

## Android app behavior and AI backend

The Android app loads the bundled page from `assets/www/index.html`, so the editor, live preview, and local project saving work without a fixed LAN IP address.

The repository currently contains no server implementation for `/api/status` or `/api/generate`. Consequently, AI generation requires the separate AppForge web server and a configured AI provider key. The APK explains this limitation instead of trying to contact a hard-coded local server.

## App configuration

- Application ID: `com.appforge.studio`
- Minimum Android version: API 23 (Android 6.0)
- Compile SDK: 35
- Target SDK: 28
- Version: 1.0.0
