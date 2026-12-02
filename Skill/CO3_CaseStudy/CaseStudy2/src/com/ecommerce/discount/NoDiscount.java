package com.ecommerce.discount;

public class NoDiscount implements DiscountPolicy {

    @Override
    public double applyDiscount(double amount) {
        return amount;
    }
}