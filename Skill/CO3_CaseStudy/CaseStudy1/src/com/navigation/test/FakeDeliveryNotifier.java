package com.navigation.test;

import com.navigation.ports.DeliveryNotifier;

public class FakeDeliveryNotifier implements DeliveryNotifier {

    @Override
    public void sendNotification(String message) {
        System.out.println("Fake notification: " + message);
    }
}