package com.navigation.adapters;

import com.navigation.domain.Location;
import com.navigation.domain.Route;
import com.navigation.ports.RouteCalculator;

public class DijkstraRouteAdapter implements RouteCalculator{

    @Override
    public Route calculateRoute(Location source, Location destination) {
        System.out.println("Calculating shortest route using routing adapter..");
        double latDifference = destination.getLatitude() - source.getLatitude();
        double lonDifference = destination.getLongitude() - source.getLongitude();
        double distance = Math.sqrt(latDifference * latDifference + lonDifference * lonDifference) * 111;
        return new Route(source, destination, distance);
    }
}
