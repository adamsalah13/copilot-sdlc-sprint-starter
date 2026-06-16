# Multi-track lab map

Use this file with the v1.4 lab guide. Choose one language track and stay with it for the whole Innovation Sprint.

| Track | Folder | Source file(s) | Test file / runner | Baseline command |
|---|---|---|---|---|
| Python | `tracks/python` | `order_service.py` | `test_order_service.py` | `python -m unittest` |
| Node.js | `tracks/node` | `orderService.js` | `orderService.test.js` | `node orderService.test.js` |
| Java | `tracks/java` | `src/main/java/com/example/copilot/*.java` | `src/test/java/com/example/copilot/OrderServiceTest.java` | `javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java && java -cp out com.example.copilot.OrderServiceTest` |
| .NET | `tracks/dotnet` | `Program.cs` | `Program.cs` console test runner | `dotnet run` |

## Track vocabulary

| Concept | Python | Node.js | Java | .NET |
|---|---|---|---|---|
| Validation exception | `OrderValidationError` | `OrderValidationError` | `OrderValidationException` | `OrderValidationException` |
| Calculate total | `calculate_total(order)` | `calculateTotal(order)` | `OrderService.calculateTotal(order)` | `OrderService.CalculateTotal(order)` |
| Validation method | `validate_order(order)` | `validateOrder(order)` | `OrderService.validateOrder(order)` | `OrderService.ValidateOrder(order)` |
| Add a new test by... | Adding a method inside `OrderServiceTests` | Adding a `test(...)` block | Adding a private static method and calling it from `main()` | Adding a private static method and calling it from `Main()` |

## Red/green edge-case lab reminder

The recommended starter case is: negative quantity should raise the track-specific validation exception.

Add the failing test first. Confirm it fails for the expected reason. Only then apply the smallest validation fix in the selected track's source file.

## Track-specific gotchas

- Python: run from `tracks/python`; unittest discovery expects `test_*.py` files.
- Node.js: no `npm install` is required; tests use built-in `assert`.
- Java: new test methods do not run unless called from `main()`.
- .NET: new test methods do not run unless called from `Main()`.
