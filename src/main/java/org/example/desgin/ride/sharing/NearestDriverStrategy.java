package org.example.desgin.ride.sharing;

import java.util.Comparator;
import java.util.List;

class NearestDriverStrategy implements MatchingStrategy {
    public Driver match(Location pickup, List<Driver> drivers) {
        return drivers.stream()
            .filter(d -> d.available)
            .min(Comparator.comparingDouble(d -> d.location.distanceTo(pickup)))
            .orElse(null);
    }
}