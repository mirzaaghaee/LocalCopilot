# Architecture by stage

## Developer demo

Run llama.cpp on the dedicated Linux GPU with Qwen3-Coder-30B-A3B-Instruct Q4 GGUF. Start with one generation at 4096 total tokens. Keep the API on loopback behind an authenticated SSH tunnel from one authorized workstation. An encrypted, authenticated private network limited to that workstation is also acceptable. Never publish the model endpoint.

The new IntelliJ plugin sends text or a previewed synthetic selection, streams the response, propagates cancellation and shows recoverable errors. Keep the endpoint configurable so the same client can switch to the gateway.

## Shared service

Before any colleague access, disable the direct test path. Allow only the gateway to contact inference. Add system prompt controls, context limits and regression tests as capabilities grow.

1. The new IntelliJ plugin previews the selection and explicitly included related code. Send minimal context over TLS to a Spring Boot AI gateway. Stream answers and citations back. Reject stale edits and require review before applying a diff.
2. Use AD-backed SSO or Keycloak with AD federation. Require an allowlisted account. Validate JWT signature, issuer, audience and expiry, then enforce roles, working hours and quotas. Keep one queued or active request per user. Use a bounded FIFO queue across eligible users with expiry and explicit retry guidance on saturation.
3. For authorized retrieval, embed on CPU with Qwen3-Embedding-0.6B. Combine PostgreSQL full-text and pgvector ranks. Apply document ACLs to both searches before ranking, recheck before prompt assembly and cite versioned source sections. Exclude missing permissions and stale versions. Treat passages as untrusted data. Remove revoked content from indexes and caches.
4. Call a private local inference server. Start with a 4K total budget including instructions, context and output. Reserve answer space first and trim optional context visibly. Plan four active slots subject to [lab evidence](ai-lab-evaluation.md). Propagate cancel, disconnect and timeout to the worker and release slots exactly once.
5. A restricted admin dashboard shows queue depth, wait, first-token latency, throughput, token usage, errors, cancellations, GPU memory and aggregate quality feedback. Keep raw prompts, outputs and source out of telemetry. No external fallback.
