package com.navigation.test;

import com.navigation.application.NavigationService;
import com.navigation.domain.*;
import com.navigation.ports.*;

public class TestApplication {
    public static void main(String[] args) {
        LocationProvider gps = new FakeLocationProvider();
        DeliveryRepository repository = new FakeDeliveryRepository();
        RouteCalculator calculator = new FakeRouteCalculator();
        DeliveryNotifier notifier = new FakeDeliveryNotifier();
        NavigationService navigation = new NavigationService(gps, repository, calculator, notifier);
        Delivery delivery = new Delivery(101, "Rahul", new Coordinates(17.4000, 78.5000));
        navigation.startNavigation(delivery);
    }
}