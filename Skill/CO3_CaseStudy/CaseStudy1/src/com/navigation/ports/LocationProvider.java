package com.navigation.ports;

import com.navigation.domain.Location;

public interface LocationProvider {
    Location getCurrentLocation();
}