package com.navigation.adapters;

import com.navigation.domain.Delivery;
import com.navigation.ports.DeliveryRepository;

public class MySQLDeliveryAdapter implements DeliveryRepository {

    @Override
    public void saveDelivery(Delivery delivery) {
        System.out.println("Saving to database...");
        System.out.println("Delivery ID: " + delivery.getDeliveryId());
        System.out.println("Delivery saved successfully");
    }
}
