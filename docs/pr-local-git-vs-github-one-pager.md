# PRs, Local Git, and GitHub - One Page Reference

## Mental model

**Local Git** is your private working area: working tree, staging area, local commits, local branches, and local test runs.

**GitHub** is the shared remote collaboration layer: pushed branches, pull requests, reviews, checks, comments, branch protection, and merge records.

**A pull request** is not a local branch. It is the GitHub review conversation and proposed merge from a compare branch into a base branch.

## Core flow

```text
edit locally -> test -> git status -> git add -p -> git commit
       -> git push -u origin HEAD
       -> open PR on GitHub
       -> review comments and checks
       -> local fixes + commits + push
       -> merge when approved
```

## Commands you will use today

```bash
git switch -c sprint/<team>/<challenge>   # create local branch
git status                                # see local state
git diff                                  # inspect unstaged changes
git add -p                                # stage intentional chunks
git commit -m "Add validation for negative quantities"
git fetch origin                          # update remote tracking info
git pull --rebase origin main             # replay local work on latest base
git push -u origin HEAD                   # publish current branch and set upstream
```

## PR checklist

- Problem and scope are clear.
- Changed files are easy to review.
- Validation evidence is included: commands and results.
- Risks and follow-up work are honest.
- Copilot-generated claims have been manually verified.
- Review comments are resolved with commits, not just conversation.

## Common misconceptions

| Misconception | Correction |
|---|---|
| Commit means PR | A commit is a history checkpoint. A PR is opened on GitHub after the branch is pushed. |
| Push means merge | Push publishes branch commits. Merge changes the base branch after approval/checks. |
| Local pass means production ready | Local tests are evidence. CI, review, and policy still matter. |
| Copilot draft means final PR | Copilot can draft the PR summary. Developers must verify and edit claims. |
