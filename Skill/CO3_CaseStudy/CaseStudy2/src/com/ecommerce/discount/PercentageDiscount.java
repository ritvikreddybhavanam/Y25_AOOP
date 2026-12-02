package com.ecommerce.discount;

public class PercentageDiscount implements DiscountPolicy {

    private final double percentage;

    public PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double amount) {

        return amount - (amount * percentage / 100);
    }
}