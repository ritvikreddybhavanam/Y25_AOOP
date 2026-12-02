package com.navigation.ports;

import com.navigation.domain.Location;
import com.navigation.domain.Route;

public interface RouteCalculator {
    Route calculateRoute(Location source, Location destination);
}