# Decision log

| ID | State | Decision and rationale |
| --- | --- | --- |
| D01 | Accepted | Keep inference local and public examples synthetic to preserve confidentiality |
| D02 | Planned | Use Spring Boot, PostgreSQL with pgvector and CPU embeddings to reserve GPU capacity for generation |
| D03 | Experimental | Start with llama.cpp and Qwen3-Coder-30B-A3B-Instruct Q4 GGUF at 4K and one generation. LAB-03 evaluates four slots and alternatives |
| D04 | Open | Choose AD-backed SSO or Keycloak/AD before GW-01 once supported protocols are known |
| D05 | Accepted | Build the IntelliJ plugin from scratch in stage 2. Verify installation in a sandbox IDE before implementing all six actions |
| D06 | Open | Defer public licensing until ownership and scope are confirmed. No rights assumed over private code, models or references |
| D07 | Accepted | Use a dedicated RTX 3090 for the lab. Measure available VRAM before choosing concurrency limits |

D08 — Accepted. Prove the restricted local API and minimal IntelliJ workflow before full benchmarking and backend work. Require a validated gateway before any pilot.
