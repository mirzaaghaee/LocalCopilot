# Foundation architecture

IntelliJ → authenticated SSH tunnel → Spring Boot proxy → vLLM. Both services bind to loopback on the dedicated Linux GPU host. Only the proxy gets a workstation-local forward. Use a separate developer credential over the tunnel and keep it outside source and logs. Synthetic data only.

The plugin previews selected Java or sends text chat. It knows one proxy endpoint. The Java boundary accepts a message and optional selection and emits text deltas, completion or a safe error. A server-side adapter owns the model identifier, provider payloads and stream decoding. No arbitrary upstream URLs. Propagate disconnect and cancellation, bound connect and response time, distinguish timeout from unavailable, and never return raw upstream errors. No body logging or external fallback.

Prefer vLLM with verified 4-bit Qwen3-Coder-30B-A3B-Instruct on RTX 3090. Start with one generation and 4096 total tokens including output. Measure real allocations. See the [lab protocol](ai-lab-evaluation.md) before choosing a build.

## After the foundation

Extend the proxy into the sole shared gateway. Retire demo credentials and tunnels. Before shared access, validate encrypted transport, AD-backed SSO or Keycloak/AD federation, JWT signature, issuer, audience and expiry, allowlists, isolation and revocation. Enforce hours, quotas, one queued or active request per user and a fair bounded queue with expiry.

Use CPU Qwen3-Embedding-0.6B with PostgreSQL full-text search and pgvector. Ingest only licensed, authorized sources. Filter both search paths by ACL before ranking, recheck permissions before assembly, cite versioned sections and purge revoked material. Treat retrieved text as untrusted.

Restrict monitoring to admins. Track token usage, queue delay, first-token latency, throughput, GPU memory, errors, cancellations and aggregate quality without prompt content.
