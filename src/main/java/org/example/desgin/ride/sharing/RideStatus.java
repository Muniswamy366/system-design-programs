package org.example.desgin.ride.sharing;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

enum RideStatus {
    REQUESTED, MATCHED, EN_ROUTE, IN_PROGRESS, COMPLETED, CANCELLED;

    private static final Map<RideStatus, Set<RideStatus>> VALID = Map.of(
        REQUESTED, EnumSet.of(MATCHED, CANCELLED),
        MATCHED, EnumSet.of(EN_ROUTE, CANCELLED),
        EN_ROUTE, EnumSet.of(IN_PROGRESS, CANCELLED),
        IN_PROGRESS, EnumSet.of(COMPLETED),
        COMPLETED, EnumSet.noneOf(RideStatus.class),
        CANCELLED, EnumSet.noneOf(RideStatus.class)
    );

    boolean canTransitionTo(RideStatus next) {
        return VALID.getOrDefault(this, EnumSet.noneOf(RideStatus.class)).contains(next);
    }
}