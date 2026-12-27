# Executable backlog

All tasks pending. Each row gives the task, prerequisite, responsible party, output and acceptance test. **C** means Codex writes and tests the change or prepares the analysis. **O** means the owner runs exact instructions on the actual host or desktop and returns sanitized evidence. **C+O** combines both. Every row requires owner acceptance under the [working agreement](../AGENTS.md).

## Foundation

| ID | After | Who | Output | Pass when |
| --- | --- | --- | --- | --- |
| LAB-01 | — | O | [Read-only inventory](first-session.md) | OS, architecture, GPU, free VRAM, driver, CUDA capability, RAM and disk recorded. Optional tools identified or marked absent |
| LAB-02 | LAB-01 | C | Pinned candidate and runtime plan | Verify checkpoint identity, rights, checksum source, 4-bit format, Ampere kernel support, driver compatibility and memory budget. Stop on unknown compatibility |
| LAB-03 | LAB-02 | O | Installed vLLM and weights | Runtime version and artifact checksum match the approved plan |
| LAB-04 | LAB-03 | O | Private model process | Loopback-only listener, successful health check and measured free VRAM at one active slot |
| API-01 | LAB-04 | O | Local generation sample | [Java smoke test](ai-lab-evaluation.md) passes and latency is recorded |
| API-02 | API-01 | O | Streaming and failure trace | Multiple chunks and completion observed. Invalid input fails cleanly and a valid retry works |
| PX-01 | API-02 | C | Spring Boot contract and fake adapter | HTTP test accepts valid chat, rejects malformed input and exposes no provider fields |
| PX-02 | PX-01 | C | vLLM adapter | Stream reaches client before completion. Disconnect cancels upstream. Timeout and outage produce distinct safe errors |
| PX-03 | PX-02 | C | Restricted proxy | Missing or invalid credential denied, valid request works and synthetic canaries absent from logs |
| PX-04 | PX-03 | O | Workstation connection | Only proxy forwarded over SSH. Authenticated Java stream succeeds, unauthorized request fails and inference stays host-only |
| IDE-01 | PX-04 | C+O | New plugin and chat | Sandbox IDE loads plugin and streams text through proxy only |
| IDE-02 | IDE-01 | C+O | Selection and controls | Preview matches selection, cancel frees upstream, outage shows safe retry and editor stays unchanged |
| IDE-03 | IDE-02 | O | Foundation demonstration | Repeat the Java sample in IntelliJ, verify correct explanation, cancel a second stream and retry successfully |

## After foundation

| ID | After | Who | Output | Pass when |
| --- | --- | --- | --- | --- |
| APP-01 | IDE-03 | C | System prompt and context limits | Untrusted instructions and oversize input pass negative tests |
| APP-02 | APP-01 | C+O | One [action](vision-and-scope.md) per iteration | Repeat for tests, bug finding, refactoring and component creation. Reject stale edits, require diff approval and run fixture tests |
| GW-01 | APP-02 | C+O | AD-backed SSO and allowlisted accounts | Invalid JWTs, unlisted and revoked accounts denied. Verify TLS and session isolation |
| GW-02 | GW-01 | C | Admission controls | Hours, quotas, duplicate denial, fair bounded queue and slot recovery tested |
| RAG-01 | GW-02 | C | Retrieval with provenance | Synthetic permissions tests prove citations and exclude unauthorized or revoked sources |
| OBS-01 | RAG-01 | C | Restricted dashboard | Token totals match fixtures, latency and failures visible, no raw content or non-admin access |
| PERF-01 | OBS-01 | C+O | [Load and quality report](ai-lab-evaluation.md) | Agree thresholds first. Record safe cap and regression results or declare no-go |
| OPS-01 | PERF-01 | C+O | Release review | Require performance pass, policy clearance, tested isolation, log redaction, rollback and removal of demo access |
| OPS-02 | OPS-01 | O | Approved private build and trial | Authorized testers report sanitized findings. Review quality, latency, privacy and errors before expansion. Roll back on failure |
