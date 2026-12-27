# AI lab protocol

## Host and private API

Target Linux on a dedicated RTX 3090 with 24 GB VRAM and 128 GB system RAM. Verify actual resources. Prefer Qwen3-Coder-30B-A3B-Instruct in a compatible 4-bit format on vLLM. No checkpoint or runtime has been validated. Before downloading, verify the publisher, revision, license, checksum source, quantization scheme, model support, Ampere kernels and driver compatibility against the exact runtime release. Budget weights, workspace and KV cache. Assume neither BF16 nor FP8 support. Start at one generation and 4096 total tokens. Only consider llama.cpp with Q4 GGUF after documented fit or performance problems and owner approval.

Run API-01 and API-02 on GPU-host loopback. Ask what Optional.of("ready").orElse("fallback") returns and why. Expect "ready" because the value is present. Check a JUnit assertion against the result. Record cold and warm first-token and completion times, peak VRAM and tokens/s when available. Verify streaming, malformed request rejection and recovery. Repeat through the authenticated proxy at PX-04 and the plugin at IDE-03. Never forward the inference port.

## PERF-01 after foundation

Evaluate Qwen3.8-27B for quality and Qwen2.5-Coder-14B for throughput only after verifying exact identities, rights and compatible artifacts. Record skipped configurations. Pin model revisions, checksums, engine versions, offload and KV settings. Test quantized KV where supported. If a fallback comparison is approved, label different 4-bit artifacts as different configurations and avoid attributing differences to the engine alone.

## Thirty synthetic cases

Each row lists five independent tasks in ID order. Freeze prompts, inputs, expected facts or hidden tests before scoring.

| IDs | Action | Cases |
| --- | --- | --- |
| J01–05 | Answer | Bean scopes, transaction propagation, lazy loading, validation groups, HTTP idempotency |
| J06–10 | Explain | Stream grouping, Optional fallback, proxy self-invocation, exception advice, future composition |
| J11–15 | Generate tests | Empty cart, rounding boundary, missing entity, Mockito retry count, invalid MockMvc payload |
| J16–20 | Find bugs | Shared mutable state, resource leak, inverted comparator, N+1 reads, swallowed interruption |
| J21–25 | Refactor | Extract price policy, constructor injection, simplify nesting, isolate clock, deduplicate mapping |
| J26–30 | Create | Order DTO, paged controller, repository query, validation annotation, exception handler |

Run generated code in a disposable network-disabled sandbox with limits and no secrets. Score first attempts only. Code must compile and pass hidden tests. Generated tests must pass a correct fixture and catch its seeded defect. Blind-review prose against required facts and reject material errors. Report passes out of 30 and per category, with failures and truncations retained.

## Load and decision

Use identical task text, model-native templates, fixed decoding and seed where supported. Fit each request into 4096 total tokens with 1024 reserved for output. Warm up separately, rotate engine order and repeat the same traffic trace three times per cell. Record token counts and wall time to expose tokenizer differences.

Offer 1, 4, 6 and 10 concurrent requests from distinct synthetic users. Start with a single smoke request and cap active generations at four. Queue excess. Only test six active after four is stable with memory headroom, then ten after six. Stop on OOM or instability. Soak each proposed operating cap for at least 30 minutes.

Record sample size, p50/p95 queue wait, arrival-to-first-token, free-slot first-token and completion latency, per-stream decode tokens/s, aggregate output tokens per wall second, peak VRAM, failures, cancellations and OOM count.

Aspirations are p95 free-slot first token under 5 seconds, 10 tokens/s per active user and zero sustained OOM. No results yet. Exclude unstable configurations. Compare quality first among configurations meeting service targets, then throughput. Report tradeoffs and request a decision if none qualify. Never infer a safe cap from offered load alone.
