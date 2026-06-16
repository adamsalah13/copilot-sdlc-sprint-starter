# GitHub Copilot Advanced SDLC Sprint Starter

This repository supports **GitHub Copilot as SDLC Expert and Peer Developer**: a one-day advanced workshop and Innovation Sprint for experienced developers.

The repo is intentionally small but realistic enough to practice the SDLC loop:

1. Understand the codebase.
2. Package the right context for Copilot.
3. Plan before editing.
4. Implement a small change.
5. Validate with tests.
6. Review, refactor, secure, and document.
7. Prepare a pull request and demo.

## v1.8 packaging note

The starter ZIP now extracts to **one** top-level folder only:

```text
copilot-sdlc-sprint-starter-repo/
```

The duplicate-looking `repo_v17/` folder from the previous ZIP was a packaging artifact and has been removed. See [docs/repo-structure.md](docs/repo-structure.md) for the expected layout.

## New to GitHub or Copilot?

Start with [START_HERE_NEW_TO_GITHUB_COPILOT.md](START_HERE_NEW_TO_GITHUB_COPILOT.md), then follow the click-through lab guide v1.7 or newer.

## Choose one language track

Teams choose **one** track. You are not expected to complete all tracks.

| Track | Directory | Baseline command |
|---|---|---|
| Python | `tracks/python` | `python -m unittest` |
| Node.js | `tracks/node` | `node orderService.test.js` |
| Java | `tracks/java` | `javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java && java -cp out com.example.copilot.OrderServiceTest` |
| .NET | `tracks/dotnet` | `dotnet run` |

The four language folders under `tracks/` are intentionally similar. They provide equivalent exercises for different developer platforms.

## Sprint branch convention

Use one integration branch per team and personal branches per work slice.

```bash
# PR steward creates this once
sprint/team-07/integration

# Each developer creates a personal branch from integration
sprint/team-07/alex-edge-tests
sprint/team-07/riley-feature-step1
sprint/team-07/morgan-pr-evidence
```

## Challenges

- [API Feature Accelerator](challenges/api-feature-accelerator.md)
- [Legacy Code Modernizer](challenges/legacy-code-modernizer.md)
- [Test Coverage Maximizer](challenges/test-coverage-maximizer.md)

## AI customization assets

- Repository-wide instructions: `.github/copilot-instructions.md`
- Prompt files: `.github/prompts/*.prompt.md`
- Agent-style profiles: `.github/agents/*.agent.md`
- Fallback team instructions: `AGENTS.md`

If your enterprise tenant does not enable prompt files or custom agents, copy the relevant content into Copilot Chat manually.

## Lab support files

- [Repo structure guide](docs/repo-structure.md)
- [Multi-track lab map](docs/multi-track-lab-map.md)
- [Lab Guide v1.7 all-lab enrichment map](docs/lab-guide-v17-all-lab-enrichment-map.md)
- [Lab evidence log template](docs/lab-evidence-log-template.md)

Use these when a lab step says "selected track" or asks for evidence. They include exact file paths, validation commands, collaboration handoffs, and track-specific gotchas for Python, Node.js, Java, and .NET.

## Add-on playbooks

- [Failing edge-case test playbook](docs/failing-edge-case-test-playbook.md)
- [Multi-agent and subagent workflows](docs/multi-agent-subagent-workflows.md)
- [PRs, local Git, and GitHub one-pager](docs/pr-local-git-vs-github-one-pager.md)
- [Team collaboration on individual machines](docs/team-collaboration-individual-machines.md)
- [Team workflow checklist](docs/team-workflow-checklist.md)
- [Merge conflict recovery](docs/merge-conflict-recovery.md)

Use these additions during the setup, agent/subagent, red/green test, PR, and team integration labs. They are designed to work with custom agents where enabled and as copy/paste role prompts where custom agent or subagent features are not available.

## Definition of done for the sprint

A team is done when it can show:

- A scoped plan and context summary.
- A working code change or validated refactor/test improvement.
- Test evidence from the selected language track.
- A short PR-style rationale.
- A note explaining how Copilot helped and where human judgment was required.

## Team collaboration on individual machines

Recommended flow: one shared team repo, one integration branch, personal branches from integration, small PRs back to integration, PR steward merges, everyone pulls after each merge, final demo from the latest green integration branch.

