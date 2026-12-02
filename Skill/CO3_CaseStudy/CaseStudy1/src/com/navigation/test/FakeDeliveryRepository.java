package com.navigation.test;

import com.navigation.domain.Delivery;
import com.navigation.ports.DeliveryRepository;

public class FakeDeliveryRepository implements DeliveryRepository {

    @Override
    public void saveDelivery(Delivery delivery) {
        System.out.println("Delivery saved in fake in-memory repository.");
    }
}