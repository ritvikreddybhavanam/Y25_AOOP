package com.ecommerce.service;

import com.ecommerce.domain.Order;

public class InvoiceGenerator {

    public void generateInvoice(Order order, double finalAmount) {

        System.out.println("\n===== INVOICE =====");

        System.out.println("Order ID: " + order.getOrderId());

        System.out.println("Customer: " + order.getCustomerName());

        System.out.println("\nProducts:");

        order.getItems().forEach(item -> {System.out.println(item.getProduct().getProductName() + " x " + item.getQuantity() + " = Rs." + item.getSubtotal());});

        System.out.println("Original Amount: Rs." + order.getTotalAmount());

        System.out.println("Final Amount: Rs." + finalAmount);

        System.out.println("===================");
    }
}