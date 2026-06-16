package com.example.copilot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OrderServiceTest {
    public static void main(String[] args) {
        calculatesTotal();
        calculatesGoldDiscount();
        discountIsCapped();
        unsupportedCountryRequiresReview();
        missingCustomerIdIsInvalid();
        legacyFeeCurrentBehavior();
        System.out.println("All Java tests passed");
    }

    private static Order sampleOrder() {
        return new Order("C-100", "GOLD", "CA", false, Arrays.asList(
                new OrderItem("SKU-1", 2, 20.0),
                new OrderItem("SKU-2", 1, 10.0)
        ));
    }

    private static void calculatesTotal() {
        assertEquals(50.0, OrderService.calculateTotal(sampleOrder()), "total");
    }

    private static void calculatesGoldDiscount() {
        assertEquals(5.0, OrderService.calculateLoyaltyDiscount(sampleOrder()), "discount");
    }

    private static void discountIsCapped() {
        Order order = new Order("C-100", "GOLD", "CA", false, Arrays.asList(new OrderItem("SKU-HIGH", 1, 2000.0)));
        assertEquals(50.0, OrderService.calculateLoyaltyDiscount(order), "discount cap");
    }

    private static void unsupportedCountryRequiresReview() {
        List<OrderItem> items = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            items.add(new OrderItem("A" + i, 1, 200.0));
        }
        Order order = new Order("C-100", "GOLD", "ZZ", true, items);
        assertEquals("REVIEW", OrderService.recommendAction(order), "review action");
    }

    private static void missingCustomerIdIsInvalid() {
        try {
            OrderService.calculateTotal(new Order("", "GOLD", "CA", false, Arrays.asList(new OrderItem("SKU-1", 1, 20.0))));
            throw new AssertionError("expected validation exception");
        } catch (OrderValidationException expected) {
            // expected
        }
    }

    private static void legacyFeeCurrentBehavior() {
        assertEquals(5.99, OrderService.legacyFulfillmentFee(sampleOrder()), "legacy fee");
    }

    private static void assertEquals(double expected, double actual, String label) {
        if (Math.abs(expected - actual) > 0.0001) {
            throw new AssertionError(label + " expected " + expected + " but got " + actual);
        }
    }

    private static void assertEquals(String expected, String actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " expected " + expected + " but got " + actual);
        }
    }
}
