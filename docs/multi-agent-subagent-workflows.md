# Multi-Agent and Subagent Workflows with GitHub Copilot

This repo includes lightweight agent-style assets for teaching GitHub Copilot as an SDLC peer. Use the real custom-agent experience where your IDE and tenant enable it. When it is not enabled, use the same files as role prompts in Copilot Chat.

## Terms

- **Agent**: a specialized Copilot role, such as Discovery, Tester, Reviewer, or PR Steward.
- **Custom agent**: a saved role configuration, usually a Markdown file under `.github/agents`, that can carry role instructions and, where supported, tool restrictions or handoff metadata.
- **Subagent**: a specialized agent invoked by a parent workflow for a focused task. The practical benefit is cleaner context: one role can investigate, test, or review without cluttering the main conversation.
- **Handoff**: a deliberate transition from one role to the next with a short context packet.
- **Fallback role prompt**: the same behavior copied into Chat manually when custom agents or subagent invocation are unavailable.

## Recommended sprint orchestration

1. **Orchestrator**: restates task, constraints, files in scope, definition of done, and validation command.
2. **Discovery**: maps architecture and change points. Read-only. No code edits.
3. **Planner**: creates a small plan with tests, risks, and rollback notes.
4. **Implementer**: edits only the approved step.
5. **Tester**: writes failing edge, boundary, invalid-input, and regression tests; analyzes failures before fixes.
6. **Reviewer**: checks correctness, security, reliability, maintainability, and test gaps.
7. **PR Steward**: drafts the PR summary and removes unverified claims.

## Handoff packet template

```text
Task:
Files in scope:
Evidence used:
Assumptions:
Changes made or proposed:
Validation command and result:
Risks or unresolved questions:
Next recommended role:
```

## Orchestrator prompt

```text
Act as the Orchestrator for this sprint task.
Use the repository instructions and selected challenge.
Coordinate Discovery, Planner, Implementer, Tester, Reviewer, and PR Steward roles.
After each role, stop and provide a handoff packet with evidence, assumptions, changed files, validation required, risks, and next action.
Do not allow implementation until discovery and planning are complete.
```

## Guardrails

- Keep each role focused. Do not ask one interaction to discover, implement, test, review, and write the PR all at once.
- Use read-only roles for discovery, planning, and review when supported.
- Do not let the implementer be the only reviewer.
- Require test evidence before merging or demoing a claim.
- Do not include secrets, regulated data, customer data, or environment-specific credentials in prompts.
- If a custom agent feature is not available, copy the role instructions into Copilot Chat and keep the handoff discipline manually.

## Files in this repo

- `.github/agents/orchestrator.agent.md`
- `.github/agents/discovery.agent.md`
- `.github/agents/implementer.agent.md`
- `.github/agents/tester.agent.md`
- `.github/agents/reviewer.agent.md`
- `.github/agents/pr-steward.agent.md`
- `.github/prompts/agent-orchestration.prompt.md`
- `.github/prompts/failing-edge-test.prompt.md`
