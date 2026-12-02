package com.navigation;

import com.navigation.application.NavigationService;
import com.navigation.adapters.*;
import com.navigation.domain.*;
import com.navigation.ports.*;

public class Main {

    public static void main(String[] args) {
        LocationProvider gps = new GPSAdapter();

        DeliveryRepository repository = new MySQLDeliveryAdapter();

        RouteCalculator calculator = new DijkstraRouteAdapter();

        DeliveryNotifier notifier = new EmailNotificationAdapter();

        NavigationService navigation = new NavigationService(gps, repository, calculator, notifier);

        Delivery delivery = new Delivery(101, "Rahul", new Coordinates(17.4000, 78.5000));

        navigation.startNavigation(delivery);
    }
}