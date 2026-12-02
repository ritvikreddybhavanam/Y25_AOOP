package com.navigation.ports;

import com.navigation.domain.Delivery;

public interface DeliveryRepository {
    void saveDelivery(Delivery delivery);
}