package com.ecommerce.payment;

public interface RefundablePaymentProcessor extends PaymentProcessor {

    void refundPayment(double amount);
}