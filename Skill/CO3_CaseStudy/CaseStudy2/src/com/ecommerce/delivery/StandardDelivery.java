package com.ecommerce.delivery;

public class StandardDelivery implements DeliveryService {

    @Override
    public void deliver(String customerName) {

        System.out.println("Standard delivery scheduled for " + customerName);
    }
}