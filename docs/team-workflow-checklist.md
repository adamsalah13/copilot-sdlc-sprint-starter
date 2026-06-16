# Team workflow checklist

## Start of block

- [ ] Everyone is on the same shared repo.
- [ ] PR steward confirms `sprint/team-XX/integration` is current.
- [ ] Each developer has one assigned slice in the team canvas or GitHub Issues.
- [ ] Each developer starts from integration, not an old branch.

## Before editing

- [ ] Branch name follows `sprint/team-XX/<name>-<slice>`.
- [ ] Selected language track is known.
- [ ] Target files are identified.
- [ ] Non-goals are stated.
- [ ] Validation command is known.

## Before opening a PR

- [ ] Local diff reviewed.
- [ ] Selected track tests run.
- [ ] PR template completed.
- [ ] Copilot evidence captured.
- [ ] Risks and follow-up noted.

## Before merge

- [ ] Reviewer checked Files changed.
- [ ] PR steward confirms no conflicting merge is in progress.
- [ ] Validation evidence is present.
- [ ] Integration branch is still green or will be validated immediately after merge.

## Final demo

- [ ] Feature freeze announced.
- [ ] All accepted PRs merged to integration.
- [ ] Final validation command run from integration.
- [ ] Demo evidence captured.
- [ ] Presentation owner has final talking points.
