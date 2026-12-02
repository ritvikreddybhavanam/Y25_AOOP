package com.navigation.test;

import com.navigation.domain.Location;
import com.navigation.ports.LocationProvider;

public class FakeLocationProvider implements LocationProvider {

    @Override
    public Location getCurrentLocation() {
        System.out.println("Using fake GPS location...");
        return new Location(17.3850, 78.4867);
    }
}