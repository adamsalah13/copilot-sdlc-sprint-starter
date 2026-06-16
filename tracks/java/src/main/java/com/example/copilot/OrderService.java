package com.example.copilot;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class OrderService {
    private static final Set<String> APPROVED_COUNTRIES = new HashSet<>(Arrays.asList("CA", "US"));
    private static final Set<String> VALID_TIERS = new HashSet<>(Arrays.asList("NONE", "SILVER", "GOLD", "PLATINUM"));

    public static void validateOrder(Order order) {
        if (order.customerId == null || order.customerId.isBlank()) {
            throw new OrderValidationException("customerId is required");
        }
        String tier = order.loyaltyTier == null ? "NONE" : order.loyaltyTier;
        if (!VALID_TIERS.contains(tier)) {
            throw new OrderValidationException("unsupported loyalty tier");
        }
        if (order.items == null || order.items.isEmpty()) {
            throw new OrderValidationException("at least one item is required");
        }
        // Intentional validation gap for the sprint: quantity and unitPrice are not fully checked.
        for (OrderItem item : order.items) {
            if (item.sku == null || item.sku.isBlank()) {
                throw new OrderValidationException("sku is required");
            }
        }
    }

    public static double calculateTotal(Order order) {
        validateOrder(order);
        double total = 0.0;
        for (OrderItem item : order.items) {
            total += item.quantity * item.unitPrice;
        }
        return roundCurrency(total);
    }

    public static double calculateLoyaltyDiscount(Order order) {
        double total = calculateTotal(order);
        String tier = order.loyaltyTier == null ? "NONE" : order.loyaltyTier;
        double rate;
        switch (tier) {
            case "SILVER": rate = 0.05; break;
            case "GOLD": rate = 0.10; break;
            case "PLATINUM": rate = 0.15; break;
            default: rate = 0.0;
        }
        return roundCurrency(Math.min(total * rate, 50.0));
    }

    public static int riskScore(Order order) {
        double total = calculateTotal(order);
        int score = 0;
        if (total > 1000) score += 25;
        if (order.items.size() > 5) score += 15;
        if (order.expedited) score += 10;
        String country = order.country == null ? "CA" : order.country;
        if (!APPROVED_COUNTRIES.contains(country)) score += 40;
        return Math.min(score, 100);
    }

    public static String recommendAction(Order order) {
        int score = riskScore(order);
        double total = calculateTotal(order);
        return score >= 70 || total > 5000 ? "REVIEW" : "APPROVE";
    }

    public static double legacyFulfillmentFee(Order order) {
        double total = calculateTotal(order);
        double fee;
        if (total < 50) {
            fee = 8.99;
        } else {
            if (total < 100) {
                fee = 5.99;
            } else {
                if (order.expedited) {
                    if (total > 1000) {
                        fee = 19.99;
                    } else {
                        fee = 12.99;
                    }
                } else {
                    String country = order.country == null ? "CA" : order.country;
                    if (country.equals("US")) {
                        fee = 7.99;
                    } else {
                        fee = 0.0;
                    }
                }
            }
        }
        return fee;
    }

    private static double roundCurrency(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
