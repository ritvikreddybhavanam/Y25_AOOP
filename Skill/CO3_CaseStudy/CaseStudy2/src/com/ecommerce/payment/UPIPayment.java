package com.ecommerce.payment;

public class UPIPayment implements PaymentProcessor {

    @Override
    public void processPayment(double amount) {

        System.out.println("UPI payment: Rs." + amount);
    }
}