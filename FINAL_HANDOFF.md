# DIGITWIN — IMPLEMENTATION & DEPLOYMENT HANDOFF

## What is wired in this bundle
1. **Android CI Build (`.github/workflows/build-android-apk.yml`)** — Builds `03-android-shell` on `ubuntu-latest` with JDK 17, Android SDK 34, and Gradle 8.7, uploading `app-debug.apk` (or `app-release-unsigned.apk` on manual release dispatch) as an Actions artifact.
2. **DB & Scheduler (`01-db-and-scheduler/`)** — PostgreSQL schema and cron runners for GitHub Actions and Cloudflare Workers.
3. **FastAPI Worker (`02-manus-worker/`)** — `/healthz`, `/v1/chat`, `/v1/tasks`, `/v1/agents`, `/v1/radar`, `/internal/find-due-jobs`, and `/internal/wake`.
4. **Android Shell (`03-android-shell/`)** — Jetpack Compose chat UI wired to `POST /v1/chat` via `BuildConfig.WORKER_BASE_URL`.
5. **Web App (`04-web-app/`)** — Next.js dashboard connected to `/v1/agents`, `/v1/radar`, `/v1/tasks`, and `/v1/chat`.

## Non-Negotiable Safeguards
- Consequential actions (`send`, `spend`, `book`, `delete`) default to `requires_approval = TRUE` (`waiting_for_approval`).
- Replace static demo client tokens with short-lived per-user JWT/OAuth tokens before public release.
