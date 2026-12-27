# Roadmap

| Step | Outcome | Gate |
| --- | --- | --- |
| 1. GPU host | Verify Linux, choose a compatible 4-bit checkpoint and start vLLM | Local-only service responds within measured VRAM |
| 2. Private API | Exercise generation on the GPU host | Correct Java answer, streaming and controlled failure |
| 3. Java proxy | Add a small Spring Boot adapter | Only the protected proxy is reachable from the test workstation. Stream, cancel, timeout and error tests pass |
| 4. IntelliJ | Build a new plugin for chat and selected code | Owner accepts the synthetic [foundation demo](vision-and-scope.md) through the proxy |
| 5. Harden and pilot | Extend the proxy into a gateway, add features and evaluate shared use | Pass [release gates](backlog.md) before any colleague trial |

Stop at the first approved pilot review or 32 engineering days, whichever comes first. Record unresolved risks at the limit. No automatic rollout.
