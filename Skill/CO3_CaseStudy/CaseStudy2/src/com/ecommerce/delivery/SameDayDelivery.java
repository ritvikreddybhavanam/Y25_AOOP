package com.ecommerce.delivery;

public class SameDayDelivery
        implements DeliveryService {

    @Override
    public void deliver(String customerName) {

        System.out.println("Same-day delivery scheduled for " + customerName);
    }
}