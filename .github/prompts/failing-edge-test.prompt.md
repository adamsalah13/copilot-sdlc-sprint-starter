---
name: failing-edge-test
description: Identify and create one failing edge-case test before asking for a fix.
---
You are helping with a red/green validation loop.

Do not edit product code until a failing test is created and its failure is understood.

Steps:
1. Review the open validation logic and current tests.
2. List candidate edge cases for quantity, unit price, empty items, blank SKU, unsupported tier, country, and risk/action thresholds.
3. Recommend one high-signal edge case that should fail with the current implementation.
4. Draft one test only in the current language track.
5. Predict the expected failure message or failure shape.
6. After I run the test and paste output, list likely causes before suggesting a product-code fix.
7. Recommend the smallest validation change and the full test command to rerun.
