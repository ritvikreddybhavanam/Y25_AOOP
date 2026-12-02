package com.navigation.test;

import com.navigation.domain.Location;
import com.navigation.domain.Route;
import com.navigation.ports.RouteCalculator;

public class FakeRouteCalculator implements RouteCalculator {

    @Override
    public Route calculateRoute(Location source, Location destination) {

        System.out.println("Using fake route calculator...");
        return new Route(source, destination, 12.5);
    }
}