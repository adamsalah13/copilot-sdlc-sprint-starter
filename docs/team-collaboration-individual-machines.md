# Team collaboration process for individual machines

Use this process when each team member is working on their own laptop, local IDE, runtime, and Copilot session.

## Operating model

- One shared GitHub or GitHub Enterprise repository is the team source of truth.
- One shared integration branch is the team's demo-ready branch: `sprint/team-XX/integration`.
- Each developer works on a personal branch from the integration branch.
- Pull requests target the integration branch, not another teammate's laptop.
- The PR steward merges one reviewed PR at a time and announces when everyone must pull.
- The validation owner runs the selected track test command after important merges and before the final demo.

## Roles

| Role | Responsibilities |
|---|---|
| PR steward / integration captain | Creates and protects the integration branch by team agreement, monitors open PRs, merges in a controlled order, announces sync points. |
| Workstream owner | Owns one issue/slice, creates a personal branch, keeps changes small, runs validation, opens PR. |
| Reviewer | Reviews teammate PRs for scope, correctness, tests, validation evidence, and unintended AI edits. |
| Validation owner | Runs baseline and final validation on the integration branch, captures command output for the demo. |
| Context steward | Updates `docs/team-canvas.md`, shared assumptions, work board, and prompt/context notes. |

## Branch naming

```text
sprint/team-XX/integration
sprint/team-XX/<name>-<slice>
```

Examples:

```text
sprint/team-07/integration
sprint/team-07/avi-edge-tests
sprint/team-07/maria-api-validation
sprint/team-07/sam-pr-evidence
```

## Initial setup

The PR steward creates the integration branch once:

```bash
git switch main
git pull
git switch -c sprint/team-XX/integration
git push -u origin HEAD
```

Each developer creates a personal branch from integration:

```bash
git fetch origin
git switch sprint/team-XX/integration
git pull
git switch -c sprint/team-XX/<name>-<slice>
git push -u origin HEAD
```

## Work rhythm

| Moment | Team behavior |
|---|---|
| Start of sprint block | Everyone pulls the latest integration branch before editing. |
| Before Copilot edits | Prompt Copilot with branch, selected track, target files, non-goals, and validation command. |
| Every 15-20 minutes | Commit/push useful progress and update `docs/team-canvas.md`. |
| Before PR | Author reviews diff, runs the selected track validation command, and records evidence. |
| PR review | Reviewer checks the Files changed tab and asks at least one correctness or test question. |
| Merge | PR steward merges one approved PR at a time into integration. |
| After merge | Everyone pulls integration before continuing work. |
| Final demo | Feature freeze, pull integration, run final validation, demo only from latest green integration branch. |

## PR readiness checklist

A branch is ready for review when:

- [ ] It targets one coherent slice of work.
- [ ] It changes only the selected track and intentional documentation.
- [ ] The author reviewed the diff locally or in GitHub.
- [ ] The selected track validation command was run after the final edit.
- [ ] The PR includes command output, risks, and follow-up.
- [ ] The PR explains what Copilot helped with and what a human accepted, changed, or rejected.

## Sync after another teammate merges

```bash
git switch sprint/team-XX/integration
git pull
git switch sprint/team-XX/<name>-<slice>
git merge sprint/team-XX/integration
```

Beginner option: after your PR is merged, delete the old branch and create a new branch from the updated integration branch for your next slice.

## Conflict recovery

1. Stop editing and tell the PR steward.
2. Run `git status`.
3. Open the conflicted files and look for `<<<<<<<`, `=======`, and `>>>>>>>` markers.
4. Ask Copilot to explain both sides of the conflict, but do not ask it to auto-resolve without review.
5. Choose the correct behavior as a team.
6. Remove conflict markers, run the selected track tests, commit the resolution, and push again.

Safe conflict prompt:

```text
Explain this merge conflict in plain English. Identify what came from my branch, what came from the integration branch, and what business behavior each side appears to preserve. Do not rewrite the file until I decide which behavior to keep.
```

## Locked-down fallback

If a teammate cannot push to GitHub, do not stop the sprint.

- Keep one integration machine as the source of truth.
- The blocked teammate exports a patch with `git diff > team-XX-name-slice.patch` or shares the exact changed file snippets.
- The integration captain applies one change at a time, runs tests, and records the contributor in `docs/team-canvas.md`.
- The team still writes a PR-style summary with validation evidence.

This fallback is only for classroom constraints. Use real branches and PRs whenever possible.
