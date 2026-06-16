package com.example.copilot;

import java.util.List;

public class Order {
    public final String customerId;
    public final String loyaltyTier;
    public final String country;
    public final boolean expedited;
    public final List<OrderItem> items;

    public Order(String customerId, String loyaltyTier, String country, boolean expedited, List<OrderItem> items) {
        this.customerId = customerId;
        this.loyaltyTier = loyaltyTier;
        this.country = country;
        this.expedited = expedited;
        this.items = items;
    }
}
