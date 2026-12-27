# Backlog and acceptance gates

All tasks pending. Use synthetic data through stage 3. Keep the stage 2 demo as a regression test.

| ID | Deliverable | Evidence required |
| --- | --- | --- |
| LAB-01 | Install local model | Check host and artifact rights, verify checksum, record runtime configuration and stream one local answer |
| LAB-02 | Restricted API | Run [smoke tests](ai-lab-evaluation.md) from the authorized workstation, verify access boundaries and record latency |
| IDE-01 | New IntelliJ plugin | Build and install in a sandbox IDE. Chat and previewed selection reach the restricted API and stream back |
| IDE-02 | End-to-end demo | Explain synthetic Java correctly, cancel mid-stream, handle disconnect and retry without editing files |
| APP-01 | Prompts and actions | Test system prompt, context limits, untrusted instructions and each [action](vision-and-scope.md). Rejected or stale diffs leave files intact, accepted changes pass fixture tests |
| GW-01 | Gateway and accounts | Move plugin to Spring Boot. Validate AD allowlist, JWT rejection, revocation, TLS and user isolation. Block direct model access and external fallback |
| GW-02 | Controls and dashboard | Test quotas, working hours, duplicate denial, bounded fair queue, cancellation recovery, admin permissions and content-free usage metrics |
| RAG-01 | Authorized retrieval | Check licenses, version updates and citations. Denied or revoked sources reveal no text or titles |
| LAB-03 | Regression and load | Run the [full protocol](ai-lab-evaluation.md) and gateway regressions. Record safe limits, quality and latency against agreed thresholds or stop |
| OPS-01 | Release readiness | Require stage 3 passes, policy approval, redaction checks, tested rollback and a named incident owner before private distribution |
| OPS-02 | Staged trials | Collect sanitized feedback on authorized projects. Review quality, errors, latency, memory and policy before each increase. Roll back on failure |
