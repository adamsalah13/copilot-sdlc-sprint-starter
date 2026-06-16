import unittest
from order_service import (
    calculate_total,
    calculate_loyalty_discount,
    risk_score,
    recommend_action,
    legacy_fulfillment_fee,
    OrderValidationError,
)


def sample_order(**overrides):
    order = {
        "customer_id": "C-100",
        "loyalty_tier": "GOLD",
        "country": "CA",
        "expedited": False,
        "items": [
            {"sku": "SKU-1", "quantity": 2, "unit_price": 20.0},
            {"sku": "SKU-2", "quantity": 1, "unit_price": 10.0},
        ],
    }
    order.update(overrides)
    return order


class OrderServiceTests(unittest.TestCase):
    def test_calculates_total(self):
        self.assertEqual(calculate_total(sample_order()), 50.0)

    def test_gold_discount(self):
        self.assertEqual(calculate_loyalty_discount(sample_order()), 5.0)

    def test_discount_is_capped(self):
        order = sample_order(items=[{"sku": "SKU-HIGH", "quantity": 1, "unit_price": 2000.0}])
        self.assertEqual(calculate_loyalty_discount(order), 50.0)

    def test_unsupported_country_requires_review(self):
        order = sample_order(country="ZZ", expedited=True, items=[{"sku": "A", "quantity": 6, "unit_price": 200.0}])
        self.assertEqual(recommend_action(order), "REVIEW")

    def test_missing_customer_id_is_invalid(self):
        with self.assertRaises(OrderValidationError):
            calculate_total(sample_order(customer_id=""))

    def test_legacy_fee_current_behavior(self):
        self.assertEqual(legacy_fulfillment_fee(sample_order()), 5.99)


if __name__ == "__main__":
    unittest.main()
