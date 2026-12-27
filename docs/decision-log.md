# Decisions

| ID | State | Decision |
| --- | --- | --- |
| D01 | Accepted | Local inference only, synthetic public examples and no raw code logs |
| D02 | Planned | PostgreSQL, pgvector and CPU embeddings after foundation |
| D03 | Provisional | Prefer vLLM with a compatible 4-bit Qwen3-Coder-30B-A3B-Instruct checkpoint. Verify fit on Ampere. Consider llama.cpp with Q4 GGUF only if vLLM cannot fit or perform reliably and the owner approves |
| D04 | Open | Select AD-backed SSO or Keycloak/AD before GW-01 |
| D05 | Accepted | Build a new IntelliJ plugin in step 4. It calls only the Java proxy |
| D06 | Open | Confirm rights before licensing. No rights assumed over private materials or models |
| D07 | Accepted | Dedicated RTX 3090, 24 GB VRAM. Measure available memory |
| D08 | Revised | The foundation includes a minimal Java/Spring Boot proxy. Defer full gateway features and comparative benchmarks until the plugin works end to end |
| D09 | Accepted | One task at a time with concise teaching, owner-run environment checks and explicit acceptance |
