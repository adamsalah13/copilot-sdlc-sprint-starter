# Lab Guide v1.7 - All-lab enrichment map

The v1.7 lab guide is a full enrichment pass, not a patch to only one section. It keeps the multi-track click-through depth from v1.4 and the individual-machine collaboration model from v1.5, then applies both across every lab.

## What changed globally

Every lab now includes:

- Starting state and expected artifact.
- Click / Type / Run style actions.
- Exact files to open.
- Copy/paste Copilot prompts.
- Selected-track validation commands.
- Expected result and evidence to capture.
- Individual-machine collaboration handoff.
- If-blocked guidance for GitHub, Copilot, runtime, or permission issues.

## Lab-by-lab enrichment

| Lab | Workflow | New v1.7 enrichment |
|---|---|---|
| 0A | VS Code and Copilot readiness | Exact UI path, sign-in checks, first harmless prompt, evidence, common blockers. |
| 0B | Repo acquisition | ZIP, Git clone, and GitHub Desktop paths with expected folder verification. |
| 0C | Baseline validation | Runtime checks and exact commands for Python, Node.js, Java, and .NET. |
| 0D | Individual-machine collaboration | Team remote, integration branch, personal branches, GitHub and Desktop alternatives. |
| 0E | Team sync rhythm | When to pull, when to PR, PR steward merge sequence, demo branch rule. |
| 1 | Copilot as SDLC peer | No-edit Copilot prompts, peer review of answers, evidence capture. |
| 2 | Team conventions | Files to edit, conventions checklist, PR target, team handoff. |
| 2A | Agents/subagents | Custom agent files, fallback role prompts, handoff packets, collaboration map. |
| 3 | Codebase comprehension | Context package, track-specific files, architecture notes, validation map. |
| 4 | Challenge plan | Challenge narrowing, per-developer work slicing, branches, PR targets, checkpoint script. |
| 5 | Feature delivery | Sync-before-edit, track files, one-step Copilot edit, diff review, validation, PR steps. |
| 6A | Failing edge-case test | Full red/green flow and concrete snippets for every track. |
| 6B | Debugging | Failure capture, Copilot diagnosis without editing, minimal fix loop, team broadcast. |
| 7 | Maintenance | Refactoring, security/reliability review, CHANGELOG evidence, validation guardrails. |
| 8 | Local Git vs GitHub PR | Status/diff/stage/commit/push/PR mapping, browser and Desktop paths. |
| 8A | Team PR integration | Author, reviewer, PR steward, conflict recovery, post-merge sync. |
| 9 | Final demo | Demo branch, validation evidence, speaker roles, judge-ready narrative. |

## Team collaboration rule

All personal branches should target:

```text
sprint/team-XX/integration
```

Demo only from the latest green integration branch.
