package com.navigation.adapters;

import com.navigation.ports.DeliveryNotifier;

public class EmailNotificationAdapter implements DeliveryNotifier {

    @Override
    public void sendNotification(String message) {

        System.out.println("Sending email notification...");
        System.out.println("Message: " + message);
    }
}