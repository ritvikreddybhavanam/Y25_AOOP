package com.navigation.domain;

public class Route {
    private final Location source;
    private final Location destination;
    private final double distance;

    public Route(Location source, Location destination,
                 double distance) {
        this.source = source;
        this.destination = destination;
        this.distance = distance;
    }

    public double getDistance() {
        return distance;
    }

    public String toString() {
        return "Source: " + source +
                "\nDestination: " + destination +
                "\nDistance: " + distance + " km";
    }
}