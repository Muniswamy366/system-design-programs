package org.example.desgin.ride.sharing;

class Driver {
    final String id;
    final String name;
    Location location;
    double rating;
    boolean available;

    Driver(String id, String name, Location location, double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.available = true;
    }
}