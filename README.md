# DigiTwin — Full Implementation Bundle

This archive contains the connected DigiTwin starter stack with automated GitHub Actions APK builds:
- `.github/workflows/build-android-apk.yml` — GitHub Actions workflow (`ubuntu-latest`, JDK 17, Android SDK 34, Gradle 8.7) that compiles `app-debug.apk` and uploads it as an artifact.
- `01-db-and-scheduler/` — PostgreSQL 15+ schema and GitHub Actions / Cloudflare cron triggers.
- `02-manus-worker/` — Stateless FastAPI worker with `/v1/chat`, `/v1/tasks`, `/v1/radar`, `/v1/agents`, `/internal/find-due-jobs`, and `/internal/wake`.
- `03-android-shell/` — Kotlin/Compose mobile app wired to `/v1/chat` with `gradle.properties` AndroidX configuration and configurable `WORKER_BASE_URL`.
- `04-web-app/` — Next.js 14 App Router dashboard connected to the FastAPI backend API.
- `FINAL_HANDOFF.md` — deployment checklist, security notes, and remaining production considerations.

## 03. Optional URL Override

Set a repository variable named `WORKER_BASE_URL`, or pass a custom URL from **Actions > Run workflow**, without editing Gradle files.

## 04. Download APK Artifact

Open the finished workflow run and download `digitwin-apk-debug`, which contains `app-debug.apk` ready to install on Android 8.0+ (API 26+).
