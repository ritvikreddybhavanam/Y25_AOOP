package com.ecommerce.service;

import com.ecommerce.domain.Order;
import com.ecommerce.payment.PaymentProcessor;
import com.ecommerce.discount.DiscountPolicy;
import com.ecommerce.delivery.DeliveryService;

public class OrderManager {

    private final PaymentProcessor paymentProcessor;
    private final DiscountPolicy discountPolicy;
    private final DeliveryService deliveryService;
    private final InvoiceGenerator invoiceGenerator;

    public OrderManager(PaymentProcessor paymentProcessor, DiscountPolicy discountPolicy, DeliveryService deliveryService, InvoiceGenerator invoiceGenerator) {

        this.paymentProcessor = paymentProcessor;
        this.discountPolicy = discountPolicy;
        this.deliveryService = deliveryService;
        this.invoiceGenerator = invoiceGenerator;
    }

    public void processOrder(Order order) {

        System.out.println("\n===== ORDER PROCESSING =====");

        double originalAmount = order.getTotalAmount();

        double finalAmount = discountPolicy.applyDiscount(originalAmount);

        System.out.println("Discount applied successfully.");

        paymentProcessor.processPayment(finalAmount);

        deliveryService.deliver(order.getCustomerName());

        invoiceGenerator.generateInvoice(order, finalAmount);

        System.out.println(
                "\nOrder processed successfully!"
        );
    }
}