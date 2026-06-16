package com.example.copilot;

public class OrderItem {
    public final String sku;
    public final int quantity;
    public final double unitPrice;

    public OrderItem(String sku, int quantity, double unitPrice) {
        this.sku = sku;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
}
