package org.example.desgin.ride.sharing;

interface PricingStrategy {
    double calculateFare(Location pickup, Location dropoff, double surge);
}