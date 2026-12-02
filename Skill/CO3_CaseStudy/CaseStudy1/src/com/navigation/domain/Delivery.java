package com.navigation.domain;

public class Delivery {
    private final int deliveryId;
    private final String customerName;
    private final Coordinates destination;

    public Delivery(int deliveryId, String customerName,
                    Coordinates destination) {
        this.deliveryId = deliveryId;
        this.customerName = customerName;
        this.destination = destination;
    }

    public int getDeliveryId() {
        return deliveryId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Coordinates getDestination() {
        return destination;
    }
}