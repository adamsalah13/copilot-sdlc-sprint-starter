# Architecture Notes

The starter repo models a small order decision service. Each language track implements equivalent deterministic business logic:

- Validate an order.
- Calculate order total.
- Calculate loyalty discount.
- Calculate risk score.
- Recommend an action: APPROVE or REVIEW.
- Calculate a legacy fulfillment fee with intentionally messy logic.

The code intentionally avoids external services and databases. This keeps the workshop focused on Copilot-assisted SDLC behaviors rather than environment setup.

## Intentional simplifications

- Business rules are deterministic and local.
- Tests use standard libraries or minimal runtime support.
- Some validation edge cases are intentionally incomplete so teams can discover them through tests.
- The legacy fee logic is intentionally refactorable.

## Production gaps to discuss

- Real authorization, authentication, and audit logging are not included.
- Real customer data, secrets, and regulated data should never be pasted into prompts outside approved tooling.
- Real observability, deployment, and API-layer concerns are represented only as discussion prompts.
