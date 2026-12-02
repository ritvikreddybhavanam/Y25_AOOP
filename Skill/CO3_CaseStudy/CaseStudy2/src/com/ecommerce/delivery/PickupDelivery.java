package com.ecommerce.delivery;

public class PickupDelivery implements DeliveryService {

    @Override
    public void deliver(String customerName) {

        System.out.println(customerName + " can collect the order from the store.");
    }
}