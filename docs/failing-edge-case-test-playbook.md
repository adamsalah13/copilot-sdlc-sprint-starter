# Failing Edge-Case Test Playbook

Use this playbook during Lab 6A. The purpose is to create a test that fails for a real product reason before asking Copilot to fix the code.

## Red/green sequence

1. Start from a passing baseline in one language track.
2. Ask Copilot for candidate edge cases without editing files.
3. Choose one expected business rule.
4. Add one test only. Do not change product code yet.
5. Run the test command and confirm the test fails for the expected reason.
6. Paste the failure output into Copilot and ask for likely causes before asking for edits.
7. Make the smallest validation fix.
8. Rerun all tests for the track.
9. Record the test command, result, and reasoning in the PR summary.

Recommended first case: negative item quantity should raise the track-specific validation exception. The starter repo intentionally does not fully validate quantity and unit price.

## Copilot prompt

```text
Review the validation logic and current tests. Do not edit files yet.
List edge cases that should be tested for item quantity and unit price.
For each case, include expected behavior, impacted function, and whether it should fail with the current implementation.
Recommend the single best failing test to write first.
```

## Python snippet

Add to `tracks/python/test_order_service.py`:

```python
def test_negative_quantity_is_invalid(self):
    order = sample_order(items=[{"sku": "BAD-QTY", "quantity": -1, "unit_price": 20.0}])
    with self.assertRaises(OrderValidationError):
        calculate_total(order)
```

Expected red result before the fix: `OrderValidationError` is not raised.

## Node.js snippet

Add to `tracks/node/orderService.test.js`:

```javascript
test('negative quantity is invalid', () => {
  const order = sampleOrder({ items: [{ sku: 'BAD-QTY', quantity: -1, unitPrice: 20.0 }] });
  assert.throws(() => calculateTotal(order), OrderValidationError);
});
```

Expected red result before the fix: `OrderValidationError` is not thrown.

## Java snippet

Add a call to `negativeQuantityIsInvalid();` in `main`, then add this helper test to `OrderServiceTest`:

```java
private static void negativeQuantityIsInvalid() {
    assertThrows(OrderValidationException.class, () ->
            OrderService.calculateTotal(new Order("C-100", "GOLD", "CA", false,
                    Arrays.asList(new OrderItem("BAD-QTY", -1, 20.0)))),
            "negative quantity");
}

private static void assertThrows(Class<? extends RuntimeException> expected, Runnable action, String label) {
    try {
        action.run();
        throw new AssertionError(label + " expected " + expected.getSimpleName());
    } catch (RuntimeException actual) {
        if (!expected.isInstance(actual)) throw actual;
    }
}
```

Expected red result before the fix: the assertion helper reports that the validation exception was expected.

## .NET snippet

Add a call to `NegativeQuantityIsInvalid();` in `Main`, then add this test method to `Program.cs`:

```csharp
private static void NegativeQuantityIsInvalid() =>
    Throws<OrderValidationException>(() =>
        OrderService.CalculateTotal(new Order("C-100", "GOLD", "CA", false,
            new List<OrderItem> { new("BAD-QTY", -1, 20m) })),
        "negative quantity");
```

Expected red result before the fix: the existing `Throws<T>` helper reports that the validation exception was expected.

## Suggested minimum fix

Ask Copilot to propose the smallest change in the validation function only. A good fix validates every item before totals, discounts, risk scoring, or fulfillment fee logic can use the data.

```text
Here is the failing test output. Before editing, list likely causes and the evidence for each.
Then propose the smallest validation-only code change that rejects negative or zero quantity and negative unit price without changing unrelated behavior.
```

## Evidence to capture for the PR

- Baseline command and result before adding the failing test.
- Failing test output after adding the edge-case test.
- Product-code fix summary.
- Full passing test command and result after the fix.
- Any Copilot suggestion that was changed or rejected.
