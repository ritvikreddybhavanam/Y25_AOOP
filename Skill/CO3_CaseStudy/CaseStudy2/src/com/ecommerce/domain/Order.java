package com.ecommerce.domain;

import java.util.List;

public class Order {

    private final int orderId;
    private final String customerName;
    private final List<OrderItem> items;

    public Order(int orderId, String customerName, List<OrderItem> items) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.items = List.copyOf(items);
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalAmount() {

        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }
}