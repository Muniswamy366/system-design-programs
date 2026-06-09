package org.example.desgin.ride.sharing;

class DistanceBasedPricing implements PricingStrategy {
    private final double baseFare;
    private final double ratePerKm;

    DistanceBasedPricing(double baseFare, double ratePerKm) {
        this.baseFare = baseFare;
        this.ratePerKm = ratePerKm;
    }

    public double calculateFare(Location pickup, Location dropoff, double surge) {
        double distance = pickup.distanceTo(dropoff);
        return Math.round((baseFare + ratePerKm * distance) * surge * 100.0) / 100.0;
    }
}