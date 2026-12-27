# One task per session step

Read [status](docs/current-status.md), [next actions](docs/next-actions.md), [backlog](docs/backlog.md) and [security](SECURITY.md). Preserve unrelated edits.

1. Name one task, its objective, prerequisites and measurable acceptance criteria. Explain the underlying idea and why it matters in 2–5 minutes.
2. For Linux GPU or desktop IDE work, give the owner exact environment-appropriate commands or UI steps, expected output and a short list of safe evidence to return. Wait for results. Never guess an install command or ask for full logs.
3. For code, Codex implements the change, exercises the real entry point and tests failure paths and regressions. Show the diff, changed files, test commands, results and any gaps. Identify simulations explicitly. The owner reviews and accepts or requests fixes.
4. Verify evidence, fix issues within scope and update Git with the task ID, status and next action. Use Awaiting evidence or Awaiting review until checks pass and the owner explicitly accepts. Only then mark Done. Stop before the next task.

Execute approved work promptly. Resolve reversible details independently. Discuss only consequential changes to architecture, scope, cost or privacy. Give a short recommendation and obtain approval before switching approaches. Never use private code in cloud sessions.
