# Backlog and acceptance gates

All tasks pending. Each milestone requires evidence for every row in its group.

| ID | Deliverable | Acceptance evidence |
| --- | --- | --- |
| LAB-01 | Host and artifact inventory | Sanitized Linux, GPU, driver, CUDA, available memory and dedicated GPU baseline plus license and compatibility matrix |
| LAB-02 | Synthetic benchmark suite | 30 unique tasks with reproducible oracles and a runner that distinguishes a known pass from a known failure |
| LAB-03 | Runtime comparison | [Protocol](ai-lab-evaluation.md) results, skipped cells with reasons, selected configuration and tested cap or no-go |
| GW-01 | Secured streaming endpoint | Valid token streams locally, invalid token denied, offline server fails closed |
| GW-02 | Admission and dashboard | Burst tests show bounded fair wait, duplicate denial, quota and hours enforcement, slot recovery on cancel and redacted admin-only metrics |
| RAG-01 | Rights-aware ingestion | Unauthorized source rejected, version replacement and revocation remove stale hits |
| RAG-02 | Hybrid search | Allowed query cites expected section, denied and revoked queries reveal no snippets or titles |
| IDE-01 | New IntelliJ plugin and context | Build from scratch and install in a sandbox IDE. Verify selection preview, related-file opt-in and cancellation |
| IDE-02 | Six actions | Demonstrate each action, rejected diff leaves tree intact, accepted diff passes fixture tests, stale diff blocked |
| OPS-01 | Readiness | Exercise restore, rollback, outage and privacy checks, assign incident owner |
| OPS-02 | Pilot | Review 10 then 30 then 150 users, require owner sign-off, stable agreed latency and quality, zero OOM and no access leaks at each stage. Pause and revert to previous cohort on failure |
