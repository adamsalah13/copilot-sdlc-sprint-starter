from dataclasses import dataclass
from typing import List, Dict, Any


class OrderValidationError(ValueError):
    pass


APPROVED_COUNTRIES = {"CA", "US"}
VALID_TIERS = {"NONE", "SILVER", "GOLD", "PLATINUM"}


def validate_order(order: Dict[str, Any]) -> None:
    if not order.get("customer_id"):
        raise OrderValidationError("customer_id is required")
    if order.get("loyalty_tier", "NONE") not in VALID_TIERS:
        raise OrderValidationError("unsupported loyalty tier")
    if not order.get("items"):
        raise OrderValidationError("at least one item is required")
    # Intentional validation gap for the sprint: quantity and unit_price are not fully checked.
    for item in order["items"]:
        if not item.get("sku"):
            raise OrderValidationError("sku is required")


def calculate_total(order: Dict[str, Any]) -> float:
    validate_order(order)
    return round(sum(item["quantity"] * item["unit_price"] for item in order["items"]), 2)


def calculate_loyalty_discount(order: Dict[str, Any]) -> float:
    total = calculate_total(order)
    tier = order.get("loyalty_tier", "NONE")
    rates = {"NONE": 0.0, "SILVER": 0.05, "GOLD": 0.10, "PLATINUM": 0.15}
    discount = total * rates[tier]
    return round(min(discount, 50.0), 2)


def risk_score(order: Dict[str, Any]) -> int:
    total = calculate_total(order)
    score = 0
    if total > 1000:
        score += 25
    if len(order["items"]) > 5:
        score += 15
    if order.get("expedited", False):
        score += 10
    if order.get("country", "CA") not in APPROVED_COUNTRIES:
        score += 40
    return min(score, 100)


def recommend_action(order: Dict[str, Any]) -> str:
    score = risk_score(order)
    total = calculate_total(order)
    if score >= 70 or total > 5000:
        return "REVIEW"
    return "APPROVE"


def legacy_fulfillment_fee(order: Dict[str, Any]) -> float:
    total = calculate_total(order)
    fee = 0.0
    if total < 50:
        fee = 8.99
    else:
        if total < 100:
            fee = 5.99
        else:
            if order.get("expedited", False):
                if total > 1000:
                    fee = 19.99
                else:
                    fee = 12.99
            else:
                if order.get("country", "CA") == "US":
                    fee = 7.99
                else:
                    fee = 0.0
    return fee
