# Option 3 — Android Shell

Kotlin / Jetpack Compose starter app, package `com.aplusglobal.digitwin`, wired to `POST /v1/chat`.

## Automated APK Build (GitHub Actions)
Push this repository to GitHub (`main` or `master`) or run **Actions > Build DigiTwin Android APK > Run workflow**.
The workflow in `.github/workflows/build-android-apk.yml` installs JDK 17, Android SDK 34, and Gradle 8.7 on `ubuntu-latest`, builds `app-debug.apk`, and uploads it as a downloadable workflow artifact.

## Local Build
- Open `03-android-shell/` in Android Studio (JDK 17, Android SDK 34), or run `gradle wrapper && ./gradlew assembleDebug`.
- Override `WORKER_BASE_URL` at build time via `WORKER_BASE_URL=https://your-worker.example gradle assembleDebug`.
- `usesCleartextTraffic` is enabled for local HTTP emulator testing.
