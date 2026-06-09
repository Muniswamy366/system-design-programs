package org.example.desgin.ride.sharing;

import java.util.List;

interface MatchingStrategy {
    Driver match(Location pickup, List<Driver> drivers);
}