# Option 2 — Stateless FastAPI Worker

## Endpoints
- `GET /healthz` — Health check.
- `POST /v1/chat` — Conversational AI orchestrator, message persistence, and task creation.
- `GET /v1/tasks`, `POST /v1/tasks/{task_id}/approve`, `POST /v1/tasks/{task_id}/cancel`
- `GET /v1/agents`, `POST /v1/agents`
- `GET /v1/radar`, `POST /v1/radar`
- `GET /internal/find-due-jobs`, `POST /internal/wake`
