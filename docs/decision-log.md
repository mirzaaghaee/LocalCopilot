# Decision log

| ID | State | Decision and rationale |
| --- | --- | --- |
| D01 | Accepted | Keep inference local and public examples synthetic to preserve confidentiality |
| D02 | Planned | Use Spring Boot, PostgreSQL with pgvector and CPU embeddings to reserve GPU capacity for generation |
| D03 | Experimental | Start at 4K total context and four active slots. LAB-03 determines safe limits, engine and model |
| D04 | Open | Choose existing SSO or Keycloak/AD before GW-01 once supported protocols are known |
| D05 | Accepted | Build the IntelliJ plugin from scratch in M4. Verify installation in a sandbox IDE before implementing all six actions |
| D06 | Open | Defer public licensing until ownership and scope are confirmed. No rights assumed over private code, models or references |
| D07 | Accepted | Use a dedicated RTX 3090 for the lab. Measure available VRAM before choosing concurrency limits |

Append the reason, evidence and superseded ID when changing a decision.
