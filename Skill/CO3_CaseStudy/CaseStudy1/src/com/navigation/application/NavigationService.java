package com.navigation.application;

import com.navigation.domain.*;
import com.navigation.ports.*;

public class NavigationService {
    private final LocationProvider locationProvider;
    private final DeliveryRepository repository;
    private final RouteCalculator routeCalculator;
    private final DeliveryNotifier notifier;

    public NavigationService(LocationProvider locationProvider, DeliveryRepository deliveryRepository, RouteCalculator routeCalculator, DeliveryNotifier deliveryNotifier) {
        this.locationProvider = locationProvider;
        this.repository = deliveryRepository;
        this.routeCalculator = routeCalculator;
        this.notifier = deliveryNotifier;
    }

    public void startNavigation(Delivery delivery) {
        System.out.println("\n==== SMART NAVIGATION ====");

        Location source = locationProvider.getCurrentLocation();

        Coordinates coordinates = delivery.getDestination();

        Location destination = new Location(coordinates.getLatitude(), coordinates.getLongitude());

        Route route = routeCalculator.calculateRoute(source, destination);

        System.out.println("\nRoute Details:");
        System.out.println(route);

        repository.saveDelivery(delivery);

        notifier.sendNotification("Delivery " + delivery.getDeliveryId() + " navigation started.");

        System.out.println("\nNavigation started successfully");
    }
}
