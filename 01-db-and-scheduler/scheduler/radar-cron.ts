const { MANUS_WORKER_URL, MANUS_WORKER_TOKEN } = process.env;
if (!MANUS_WORKER_URL || !MANUS_WORKER_TOKEN) {
  throw new Error("Missing MANUS_WORKER_URL or MANUS_WORKER_TOKEN");
}

async function main(): Promise<void> {
  const headers = { authorization: `Bearer ${MANUS_WORKER_TOKEN}` };
  const due = await fetch(`${MANUS_WORKER_URL}/internal/find-due-jobs`, { headers });
  if (!due.ok) throw new Error(`find-due-jobs failed: ${due.status} ${await due.text()}`);
  const data = (await due.json()) as { jobs?: unknown[] };
  const jobs = data.jobs ?? [];
  if (jobs.length === 0) {
    console.log("No due jobs.");
    return;
  }
  const wake = await fetch(`${MANUS_WORKER_URL}/internal/wake`, {
    method: "POST",
    headers: { ...headers, "content-type": "application/json" },
    body: JSON.stringify({ jobs }),
  });
  if (!wake.ok) throw new Error(`wake failed: ${wake.status} ${await wake.text()}`);
  console.log(`Worker accepted wake request for ${jobs.length} job(s).`);
}

main().catch((err) => {
  console.error("radar cron failed:", err);
  process.exitCode = 1;
});
