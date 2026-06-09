package org.example.desgin.ride.sharing;

interface RideObserver {
    void onStatusChange(String rideId, String riderName, String driverName,
                        RideStatus oldStatus, RideStatus newStatus);
}