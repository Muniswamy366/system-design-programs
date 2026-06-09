package org.example.desgin.ride.sharing;

import java.util.ArrayList;
import java.util.List;

class Ride {
    final String id;
    final Rider rider;
    final Location pickup;
    final Location dropoff;
    Driver driver;
    private RideStatus status;
    double fare;
    private final List<RideObserver> observers = new ArrayList<>();

    Ride(String id, Rider rider, Location pickup, Location dropoff) {
        this.id = id;
        this.rider = rider;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.status = RideStatus.REQUESTED;
    }

    RideStatus getStatus() { return status; }

    void addObserver(RideObserver obs) { observers.add(obs); }

    void transitionTo(RideStatus next) {
        if (!status.canTransitionTo(next))
            throw new IllegalStateException(
                "Cannot go from " + status + " to " + next);
        RideStatus old = status;
        status = next;
        String driverName = (driver != null) ? driver.name : null;
        for (RideObserver obs : observers)
            obs.onStatusChange(id, rider.name, driverName, old, next);
    }

    void assignDriver(Driver d) {
        this.driver = d;
        transitionTo(RideStatus.MATCHED);
    }
}