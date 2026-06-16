# Start here if you are new to GitHub or GitHub Copilot

This file mirrors the **v1.7 all-lab enriched click-through lab guide** and the **v1.8 single-root starter repo packaging fix**. Use it as the quick landing page inside the starter repository.


## 0. Confirm the ZIP extracted correctly

After extracting the v1.8 starter ZIP, you should see one top-level folder:

```text
copilot-sdlc-sprint-starter-repo/
```

Open this folder in VS Code. Do not open a parent folder that contains multiple starter repo folders.

The `tracks/` subfolders are expected to look similar because they provide equivalent Python, Node.js, Java, and .NET versions of the same lab domain. Choose one track for the day.

## 1. Open the repo in VS Code

Use one of these paths:

### Path A - Git clone in VS Code

1. Open the instructor-provided GitHub or GitHub Enterprise repository URL.
2. Click **Code > Local** and copy the HTTPS or SSH URL recommended by the instructor.
3. In VS Code, press **Ctrl+Shift+P** / **Command+Shift+P**.
4. Type **Git: Clone**, paste the URL, choose a local folder, then click **Open**.

### Path B - GitHub Desktop

1. Open GitHub Desktop.
2. Click **File > Clone Repository**.
3. Paste the URL or choose the repository from the list.
4. Click **Repository > Open in Visual Studio Code**.

### Path C - ZIP fallback

1. Extract the ZIP first.
2. In VS Code, choose **File > Open Folder** and select the extracted repo folder.
3. ZIP fallback supports local lab work, but it does not support normal team PR collaboration from that machine.

Expected result: VS Code opens one folder named `copilot-sdlc-sprint-starter-repo`. Explorer shows `.github`, `challenges`, `docs`, `tracks`, and `scripts`. If you also see a sibling folder named `repo_v17`, you are using the old ZIP; switch to v1.8.

## 2. Verify Copilot

1. In VS Code, click the **Accounts** icon and sign in with the approved GitHub account.
2. Open Copilot Chat from the Chat/Copilot icon or Command Palette.
3. Paste this readiness prompt:

```text
You are my workshop setup assistant. Reply with one sentence confirming that Copilot Chat is available. Do not write code and do not edit files.
```

Expected result: Copilot responds without editing files.

## 3. Choose one language track

Use one track for the whole day.

| Track | Folder | Baseline command |
|---|---|---|
| Python | `tracks/python` | `python -m unittest` |
| Node.js | `tracks/node` | `node orderService.test.js` |
| Java | `tracks/java` | `rm -rf out && javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java && java -cp out com.example.copilot.OrderServiceTest` |
| .NET | `tracks/dotnet` | `dotnet run` |

See `docs/multi-track-lab-map.md` for exact files, commands, and gotchas.

## 4. Collaborate from individual machines

Use **one shared team repository** and **one team integration branch**.

1. PR steward creates `sprint/team-XX/integration` from `main`.
2. Each developer creates a personal branch from integration, for example `sprint/team-07/avi-edge-tests`.
3. Each developer opens a PR back to `sprint/team-XX/integration`.
4. A teammate reviews the PR.
5. PR steward merges one approved PR at a time.
6. Everyone pulls integration after each merge announcement.
7. Final demo comes only from the latest green integration branch.

Quick command pattern:

```bash
git fetch origin
git checkout sprint/team-XX/integration
git pull origin sprint/team-XX/integration
git checkout -b sprint/team-XX/your-name-your-slice
```

## 5. Follow the v1.7 lab loop

Every lab now follows the same pattern:

1. Confirm starting branch and open the exact files.
2. Ask Copilot for analysis or a small step before editing.
3. Keep changes limited to your selected track and assigned files.
4. Review `git diff` before committing.
5. Run the selected-track validation command.
6. Record evidence in `docs/team-canvas.md` or the PR body.
7. Open a PR back to the team integration branch.

## 6. If custom agents are not enabled

Open `.github/agents` or `.github/prompts`, copy the relevant role or prompt, and paste it into Copilot Chat manually.

Recommended role order:

1. Discovery
2. Planner
3. Implementer
4. Tester
5. Reviewer
6. PR Steward

The goal is not to use every feature. The goal is to practice a repeatable SDLC peer workflow.
