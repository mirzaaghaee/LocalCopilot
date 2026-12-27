# Working agreement

The user owns product priorities and accepts tradeoffs. Codex owns implementation, tests, debugging and documentation. Read [status](docs/current-status.md), [next actions](docs/next-actions.md), [backlog](docs/backlog.md) and [security](SECURITY.md) before editing.

1. Check the working tree and preserve unrelated edits. Pick one authorized task ID and state its observable acceptance gate.
2. Deliver the smallest end-to-end slice. Resolve reversible issues independently. Ask before changing scope, stack, privacy boundaries or cost. Record approved changes in the decision log.
3. Exercise the real entry point with synthetic success and failure cases. Run regression tests. Label simulations and untested hardware explicitly.
4. Review staged files for sensitive content. Update status and next actions. Report changed files, commands, observed outcomes, failed gates and the next task. Never mark a gate passed from a plan or mock alone.

Keep public work synthetic. Never retrieve private material for a cloud coding session.
