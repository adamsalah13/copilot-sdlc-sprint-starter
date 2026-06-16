# Java Track

This track uses `javac` and a small main-method test runner with no external dependencies.

Run baseline tests:

```bash
javac -d out src/main/java/com/example/copilot/*.java src/test/java/com/example/copilot/*.java && java -cp out com.example.copilot.OrderServiceTest
```
