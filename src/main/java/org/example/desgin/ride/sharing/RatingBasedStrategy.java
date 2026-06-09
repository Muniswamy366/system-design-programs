package org.example.desgin.ride.sharing;

import java.util.Comparator;
import java.util.List;

class RatingBasedStrategy implements MatchingStrategy {
    private final double maxRadiusKm;

    RatingBasedStrategy(double maxRadiusKm) { this.maxRadiusKm = maxRadiusKm; }

    public Driver match(Location pickup, List<Driver> drivers) {
        return drivers.stream()
            .filter(d -> d.available && d.location.distanceTo(pickup) <= maxRadiusKm)
            .max(Comparator.comparingDouble(d -> d.rating))
            .orElse(null);
    }
}