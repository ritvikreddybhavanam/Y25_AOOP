package com.ecommerce.builder;

import com.ecommerce.domain.Order;
import com.ecommerce.domain.OrderItem;
import com.ecommerce.domain.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderBuilder {

    private int orderId;
    private String customerName;
    private final List<OrderItem> items = new ArrayList<>();

    public OrderBuilder setOrderId(int orderId) {
        this.orderId = orderId;
        return this;
    }

    public OrderBuilder setCustomerName(String customerName) {

        this.customerName = customerName;
        return this;
    }

    public OrderBuilder addProduct(Product product, int quantity) {

        if (product == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid product or quantity");
        }

        items.add(new OrderItem(product, quantity));
        return this;
    }

    public Order build() {

        if (orderId <= 0 || customerName == null || customerName.isBlank() || items.isEmpty()) {

            throw new IllegalStateException("Order details are incomplete");
        }

        return new Order(orderId, customerName, items);
    }
}