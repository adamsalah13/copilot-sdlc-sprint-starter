---
name: agent-orchestration
description: Coordinate Copilot roles across discovery, planning, implementation, testing, review, and PR summary.
---
Act as the Orchestrator for our selected challenge.

Coordinate these roles in order:
1. Discovery
2. Planner
3. Implementer
4. Tester
5. Reviewer
6. PR Steward

After each role, stop and produce this handoff packet:

```text
Task:
Files in scope:
Evidence used:
Assumptions:
Changes made or proposed:
Validation command/result:
Risks or unresolved questions:
Next recommended role:
```

Rules:
- Do not implement before discovery and planning are complete.
- Keep changes small and reviewable.
- Ask for missing evidence instead of guessing.
- Require tests or other validation before claiming success.
- Distinguish assumptions from facts.
- Do not include secrets, credentials, real customer data, or policy-sensitive content.
