package org.example.desgin.ride.sharing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

class RideService {
    private final Map<String, Driver> drivers = new HashMap<>();
    private final Map<String, Ride> rides = new HashMap<>();
    private final MatchingStrategy matching;
    private final PricingStrategy pricing;
    private final RideObserver notifier = new ConsoleNotifier();
    private final ReentrantLock lock = new ReentrantLock();
    private double surgeMultiplier = 1.0;

    RideService(MatchingStrategy matching, PricingStrategy pricing) {
        this.matching = matching;
        this.pricing = pricing;
    }

    void registerDriver(Driver driver) { drivers.put(driver.id, driver); }
    void setSurge(double multiplier) { this.surgeMultiplier = multiplier; }

    Ride requestRide(Rider rider, Location pickup, Location dropoff) {
        lock.lock();
        try {
            String rideId = UUID.randomUUID().toString().substring(0, 8);
            Ride ride = new Ride(rideId, rider, pickup, dropoff);
            ride.addObserver(notifier);
            rides.put(rideId, ride);

            Driver driver = matching.match(pickup, new ArrayList<>(drivers.values()));
            if (driver == null) throw new RuntimeException("No drivers available");
            driver.available = false;
            ride.assignDriver(driver);
            return ride;
        } finally { lock.unlock(); }
    }

    void startPickup(String rideId) { getRide(rideId).transitionTo(RideStatus.EN_ROUTE); }
    void startTrip(String rideId) { getRide(rideId).transitionTo(RideStatus.IN_PROGRESS); }

    Ride completeRide(String rideId) {
        lock.lock();
        try {
            Ride ride = getRide(rideId);
            ride.fare = pricing.calculateFare(ride.pickup, ride.dropoff, surgeMultiplier);
            ride.transitionTo(RideStatus.COMPLETED);
            if (ride.driver != null) ride.driver.available = true;
            return ride;
        } finally { lock.unlock(); }
    }

    void cancelRide(String rideId) {
        lock.lock();
        try {
            Ride ride = getRide(rideId);
            ride.transitionTo(RideStatus.CANCELLED);
            if (ride.driver != null) ride.driver.available = true;
        } finally { lock.unlock(); }
    }

    private Ride getRide(String rideId) {
        Ride ride = rides.get(rideId);
        if (ride == null) throw new IllegalArgumentException("Ride " + rideId + " not found");
        return ride;
    }
}