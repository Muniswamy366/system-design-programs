package org.example.desgin.ride.sharing;

class ConsoleNotifier implements RideObserver {
    public void onStatusChange(String rideId, String riderName, String driverName,
                               RideStatus oldStatus, RideStatus newStatus) {
        String driverInfo = (driverName != null) ? " (driver: " + driverName + ")" : "";
        System.out.printf("  [RIDE %s] %s -> %s | rider: %s%s%n",
            rideId, oldStatus, newStatus, riderName, driverInfo);
    }
}