# AI lab protocol

## Stage 1 smoke tests

Use one active request with llama.cpp and the starting model below. Stream a synthetic Java explanation locally and repeat from the authorized workstation. For example, ask what Optional.of("ready").orElse("fallback") returns and why. Expect "ready" because the value is present. Ask for a JUnit assertion and check its expected value.

Record cold and warm time to first token, completion time, tokens/s when available and peak VRAM. Verify cancellation releases the slot, retry succeeds and the API is unreachable outside the approved path. Stop on exposure or memory failure. Reuse the sample for the IntelliJ demo.

## Stage 3 comparison matrix

The following full suite is deferred until after the plugin demo.

Target Linux on a dedicated RTX 3090 with 24 GB VRAM and 128 GB system RAM. Verify free memory before each benchmark.

- Start with Qwen3-Coder-30B-A3B-Instruct, 4-bit GGUF, estimated file size 18.6 GB. Measure runtime allocations separately.
- Evaluate Qwen3.8-27B for quality and Qwen2.5-Coder-14B for throughput. Verify exact model identifiers, instruction variants, rights and availability before testing. Record unavailable candidates and seek approval before substitutions.
- Compare llama.cpp and vLLM using verified compatible 4-bit builds per engine. Pin model revision, artifact checksum, quantization, engine version, offload and KV cache settings. Test quantized KV where supported. Label differing formats as configuration comparisons. Only attribute differences to engines when artifacts and settings match.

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
