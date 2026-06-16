const APPROVED_COUNTRIES = new Set(["CA", "US"]);
const VALID_TIERS = new Set(["NONE", "SILVER", "GOLD", "PLATINUM"]);

class OrderValidationError extends Error {}

function validateOrder(order) {
  if (!order.customerId) throw new OrderValidationError("customerId is required");
  if (!VALID_TIERS.has(order.loyaltyTier || "NONE")) throw new OrderValidationError("unsupported loyalty tier");
  if (!Array.isArray(order.items) || order.items.length === 0) throw new OrderValidationError("at least one item is required");
  // Intentional validation gap for the sprint: quantity and unitPrice are not fully checked.
  for (const item of order.items) {
    if (!item.sku) throw new OrderValidationError("sku is required");
  }
}

function roundCurrency(value) {
  return Math.round(value * 100) / 100;
}

function calculateTotal(order) {
  validateOrder(order);
  return roundCurrency(order.items.reduce((sum, item) => sum + item.quantity * item.unitPrice, 0));
}

function calculateLoyaltyDiscount(order) {
  const total = calculateTotal(order);
  const rates = { NONE: 0, SILVER: 0.05, GOLD: 0.10, PLATINUM: 0.15 };
  const discount = total * rates[order.loyaltyTier || "NONE"];
  return roundCurrency(Math.min(discount, 50));
}

function riskScore(order) {
  const total = calculateTotal(order);
  let score = 0;
  if (total > 1000) score += 25;
  if (order.items.length > 5) score += 15;
  if (order.expedited === true) score += 10;
  if (!APPROVED_COUNTRIES.has(order.country || "CA")) score += 40;
  return Math.min(score, 100);
}

function recommendAction(order) {
  const score = riskScore(order);
  const total = calculateTotal(order);
  return score >= 70 || total > 5000 ? "REVIEW" : "APPROVE";
}

function legacyFulfillmentFee(order) {
  const total = calculateTotal(order);
  let fee = 0;
  if (total < 50) {
    fee = 8.99;
  } else {
    if (total < 100) {
      fee = 5.99;
    } else {
      if (order.expedited === true) {
        if (total > 1000) {
          fee = 19.99;
        } else {
          fee = 12.99;
        }
      } else {
        if ((order.country || "CA") === "US") {
          fee = 7.99;
        } else {
          fee = 0;
        }
      }
    }
  }
  return fee;
}

module.exports = {
  OrderValidationError,
  calculateTotal,
  calculateLoyaltyDiscount,
  riskScore,
  recommendAction,
  legacyFulfillmentFee,
};
