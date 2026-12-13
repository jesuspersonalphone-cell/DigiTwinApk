const WORKER_URL = process.env.NEXT_PUBLIC_WORKER_URL || "http://localhost:8080";
const CLIENT_TOKEN = process.env.NEXT_PUBLIC_CLIENT_TOKEN || "";

export async function workerFetch<T>(path: string, init: RequestInit = {}): Promise<T> {
  const headers: Record<string, string> = {
    "Content-Type": "application/json",
    ...(init.headers as Record<string, string> | undefined),
  };
  if (CLIENT_TOKEN) {
    headers["Authorization"] = `Bearer ${CLIENT_TOKEN}`;
  }

  const res = await fetch(`${WORKER_URL}${path}`, {
    ...init,
    headers,
    cache: "no-store",
  });
  if (!res.ok) {
    const text = await res.text();
    throw new Error(`API ${res.status}: ${text}`);
  }
  return res.json() as Promise<T>;
}
