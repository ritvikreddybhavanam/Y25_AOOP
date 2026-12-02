package com.ecommerce.payment;

public class CreditCardPayment implements RefundablePaymentProcessor {

    @Override
    public void processPayment(double amount) {

        System.out.println("Credit card payment: Rs." + amount);
    }

    @Override
    public void refundPayment(double amount) {

        System.out.println("Credit card refund: Rs." + amount);
    }
}