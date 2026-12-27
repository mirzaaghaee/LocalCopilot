# First Codex session

The RTX 3090 is dedicated. Build the IntelliJ plugin from scratch in M4. Keep this session focused on host readiness.

Open the repository root and use this prompt when ready to start the lab.

> Read AGENTS.md and docs/current-status.md. Work on LAB-01 only. Check the branch and existing edits. Prepare a sanitized host and artifact compatibility matrix. Distinguish reported, observed and unknown values. Record blockers and update status and next actions. Show the evidence and stop before downloading weights or changing the host.

On an authorized Linux GPU host, these read-only checks can establish the baseline.

```sh
grep '^PRETTY_NAME=' /etc/os-release
nvidia-smi --query-gpu=name,driver_version,memory.total,memory.free --format=csv
nvidia-smi | grep 'CUDA Version'
nvcc --version
free -h
```

Record only relevant values. The driver CUDA capability and installed toolkit version are separate fields. Mark a missing toolkit as unknown pending verification. Never paste full host logs.

End the session with the task ID, changed files, checks and results, open decisions and next gate. If the machine is unavailable, leave LAB-01 open.
