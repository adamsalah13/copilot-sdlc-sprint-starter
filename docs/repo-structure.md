# Starter repo structure

After extracting `copilot-sdlc-sprint-starter-repo-v1.8.zip`, you should see **one** top-level folder:

```text
copilot-sdlc-sprint-starter-repo/
```

Open that folder in VS Code. The root should contain:

```text
.github/
challenges/
docs/
scripts/
tracks/
AGENTS.md
CHANGELOG.md
README.md
START_HERE_NEW_TO_GITHUB_COPILOT.md
```

There should **not** be a second top-level folder such as `repo_v17/`. That folder was a packaging artifact from the previous ZIP and has been removed.

## What each folder is for

| Folder | Purpose |
|---|---|
| `.github/` | Copilot instructions, prompt files, agent profiles, issue template, and PR template. |
| `challenges/` | Innovation Sprint challenge briefs and scoring rubric. |
| `docs/` | Architecture notes, team collaboration process, lab companion maps, and evidence templates. |
| `scripts/` | Cross-track verification scripts. |
| `tracks/` | Language-specific starter apps for Python, Node.js, Java, and .NET. |

## Language tracks

The `tracks/` folder intentionally contains four similar-looking subfolders. That is expected. Teams choose **one** track for the day and ignore the others unless they want to compare implementations.

```text
tracks/python/
tracks/node/
tracks/java/
tracks/dotnet/
```

