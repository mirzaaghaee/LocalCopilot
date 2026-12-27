# LocalCopilot

LocalCopilot is a self-hosted Java and Spring coding assistant experiment. First run Qwen3-Coder locally with llama.cpp on a dedicated Linux GPU. Then select synthetic Java in a new IntelliJ IDEA plugin and watch the explanation stream back over a restricted API.

Start with one developer. Add reviewed changes, retrieval, monitoring and an authenticated gateway after the demo. Only invite testers once the [pilot gates](docs/backlog.md) pass.

**Planning stage.** The target GPU is a dedicated RTX 3090. No executable release, GPU measurements or deployment yet. Start with the [first session](docs/first-session.md), [current status](docs/current-status.md) and [next actions](docs/next-actions.md).

- [Scope](docs/vision-and-scope.md) · [Architecture](docs/architecture.md) · [Decisions](docs/decision-log.md)
- [Roadmap](docs/roadmap.md) · [Backlog](docs/backlog.md) · [AI lab protocol](docs/ai-lab-evaluation.md)
- [Codex instructions](AGENTS.md) · [Contributing](CONTRIBUTING.md) · [Security](SECURITY.md)

Use synthetic examples only. Keep all private integrations outside this repository.
