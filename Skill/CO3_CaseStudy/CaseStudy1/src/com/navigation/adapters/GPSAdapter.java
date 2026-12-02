package com.navigation.adapters;

import com.navigation.domain.Location;
import com.navigation.ports.LocationProvider;

public class GPSAdapter implements LocationProvider {

    @Override
    public Location getCurrentLocation() {
        System.out.println("Connecting to GPS...");
        return new Location(17.3850, 78.4867);
    }
}
