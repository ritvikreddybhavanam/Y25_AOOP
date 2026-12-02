package com.ecommerce.payment;

public class CashOnDeliveryPayment
        implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {

        System.out.println("Cash on Delivery selected: Rs." + amount);
    }
}