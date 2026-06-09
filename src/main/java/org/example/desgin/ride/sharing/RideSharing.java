package org.example.desgin.ride.sharing;

public class RideSharing {
    public static void main(String[] args) {
        RideService service = new RideService(
            new NearestDriverStrategy(),
            new DistanceBasedPricing(50.0, 12.0)
        );

        service.registerDriver(new Driver("d1", "Ravi", new Location(12.9716, 77.5946), 4.8));
        service.registerDriver(new Driver("d2", "Suresh", new Location(12.9352, 77.6245), 4.9));
        service.registerDriver(new Driver("d3", "Priya", new Location(12.9611, 77.6387), 4.6));

        Rider amit = new Rider("r1", "Amit");
        Location pickup = new Location(12.9700, 77.6000);
        Location dropoff = new Location(12.9250, 77.5600);

        System.out.println("=== Requesting a ride ===");
        Ride ride = service.requestRide(amit, pickup, dropoff);
        System.out.println("  Matched with: " + ride.driver.name);

        System.out.println("\n=== Driver heading to pickup ===");
        service.startPickup(ride.id);

        System.out.println("\n=== Trip started ===");
        service.startTrip(ride.id);

        System.out.println("\n=== Trip completed ===");
        Ride completed = service.completeRide(ride.id);
        System.out.println("  Fare: Rs " + completed.fare);

        System.out.println("\n=== Surge pricing ride (1.8x) ===");
        service.setSurge(1.8);
        Rider neha = new Rider("r2", "Neha");
        Ride ride2 = service.requestRide(neha,
            new Location(12.9600, 77.5800), new Location(12.9100, 77.5500));
        System.out.println("  Matched with: " + ride2.driver.name);
        service.startPickup(ride2.id);
        service.startTrip(ride2.id);
        Ride completed2 = service.completeRide(ride2.id);
        System.out.println("  Surge fare: Rs " + completed2.fare);

        System.out.println("\n=== Invalid transition test ===");
        try {
            service.startTrip(ride.id);
        } catch (IllegalStateException e) {
            System.out.println("  Correctly rejected: " + e.getMessage());
        }
    }
}