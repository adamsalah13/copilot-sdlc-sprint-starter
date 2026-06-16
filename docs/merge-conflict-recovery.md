# Merge conflict recovery quick guide

A merge conflict means Git cannot automatically combine your branch with the integration branch. It is not a failure; it is a coordination checkpoint.

## Immediate steps

```bash
git status
```

Find the files listed as conflicted. Open each conflicted file and search for these markers:

```text
<<<<<<< HEAD
my branch version
=======
integration branch version
>>>>>>> sprint/team-XX/integration
```

## Use Copilot safely

Good prompt:

```text
Explain this merge conflict in plain English. Identify the intent of each side and the tests I should run after resolving it. Do not rewrite the file automatically.
```

Avoid prompts like "fix all conflicts" unless the team has already decided which behavior to keep.

## Resolve

1. Choose the final behavior with the teammate or PR steward.
2. Edit the file so only the final code remains.
3. Remove all conflict markers.
4. Run the selected track validation command.
5. Commit the resolution.

```bash
git add <resolved-files>
git commit -m "Resolve integration conflict for Team XX"
git push
```

## When to ask for help

Raise a hand or pair with the PR steward when:

- More than one teammate edited the same function.
- A generated change rewrote a large file.
- You cannot explain which behavior should win.
- Tests fail after conflict resolution.
