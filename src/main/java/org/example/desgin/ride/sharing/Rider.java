package org.example.desgin.ride.sharing;

class Rider {
    final String id;
    final String name;
    double rating;

    Rider(String id, String name) {
        this.id = id;
        this.name = name;
        this.rating = 5.0;
    }
}