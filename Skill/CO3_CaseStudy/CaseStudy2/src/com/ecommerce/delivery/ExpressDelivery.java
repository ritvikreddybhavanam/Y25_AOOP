package com.ecommerce.delivery;

public class ExpressDelivery implements DeliveryService {

    @Override
    public void deliver(String customerName) {

        System.out.println("Express delivery scheduled for " + customerName);
    }
}