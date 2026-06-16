# Challenge: API Feature Accelerator

## Scenario

Product owners want a developer-facing explanation for every order decision. Today the service returns an action, but it does not explain the reasons in a structured way.

## Task

Add an `explainDecision` / `explain_decision` capability in your chosen track.

## Acceptance criteria

- Returns the recommended action.
- Returns risk score.
- Returns loyalty discount.
- Returns human-readable reasons.
- Handles invalid input consistently with the track's validation behavior.
- Includes meaningful tests.

## Suggested reasons

- High order total.
- Unsupported country.
- High item count.
- Loyalty discount applied.
- Review threshold reached.

## Copilot workflow focus

- Plan before code.
- Context-package only code and tests relevant to decision logic.
- Make one small change, run tests, and iterate.
