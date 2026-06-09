# State & Observer Patterns in Ride Sharing App

## Observer Pattern (Already Implemented)

### Problem it solves

Without Observer, `Ride` would be **tightly coupled** to notification logic:

```java
// BAD: Tight coupling
void transitionTo(RideStatus next) {
    status = next;
    System.out.println("Ride " + id + " changed to " + next);
    sendSMS(rider.phone, "Status: " + next);
    sendEmail(rider.email, "Status: " + next);
    sendPushNotification(rider.deviceId, "Status: " + next);
}
```

**Issues:**
1. **Violates Single Responsibility** - `Ride` shouldn't know HOW to notify
2. **Hard to extend** - Adding new notification channels requires modifying `Ride`
3. **Can't disable notifications** - Logic is hardcoded

### Your Observer solution

```java
// Ride.java
void transitionTo(RideStatus next) {
    RideStatus old = status;
    status = next;
    for (RideObserver obs : observers)  // Decoupled!
        obs.onStatusChange(id, rider.name, driverName, old, next);
}
```

**Benefits:**
- `Ride` doesn't care WHO listens or HOW they react
- Add `SMSNotifier`, `EmailNotifier`, `PushNotifier` without touching `Ride`
- Multiple observers can react independently (logging, analytics, notifications)
- Can add/remove observers at runtime

---

## State Pattern (Not Yet Implemented)

### Problem it solves

Your current design has **scattered conditional logic** based on status:

```java
// Current approach - logic scattered across RideService
void cancelRide(String rideId) {
    Ride ride = getRide(rideId);

    if (ride.getStatus() == RideStatus.REQUESTED) {
        // No cancellation fee
    } else if (ride.getStatus() == RideStatus.MATCHED) {
        // Charge 20% fee
    } else if (ride.getStatus() == RideStatus.IN_PROGRESS) {
        throw new IllegalStateException("Can't cancel in-progress ride");
    }

    ride.transitionTo(RideStatus.CANCELLED);
    if (ride.driver != null) ride.driver.available = true;
}
```

**Issues:**
1. **Conditional explosion** - Every method needs `if/switch` on status
2. **Behavior spread across classes** - `RideService` has state-specific logic
3. **Hard to maintain** - Adding new states requires finding all conditionals
4. **Violates Open/Closed** - Can't add states without modifying existing code

### State Pattern solution

```java
// Each state encapsulates its own behavior
class MatchedState implements RideState {
    public void cancel(Ride ride) {
        ride.chargeCancellationFee(0.20);  // 20% fee
        ride.releaseDriver();
        ride.setState(new CancelledState());
    }
}

class InProgressState implements RideState {
    public void cancel(Ride ride) {
        throw new IllegalStateException("Can't cancel in-progress ride");
    }
}

// Ride delegates to current state - no conditionals!
void cancel() {
    state.cancel(this);
}
```

**Benefits:**
- Eliminates conditionals - each state knows its own rules
- Localizes behavior - all MATCHED logic lives in `MatchedState`
- Easy to extend - add `SCHEDULED` state without touching existing states
- Self-documenting - transitions are explicit in each state class

---

## Real-World Example: Cancellation Policies

| Status | Cancellation Rule |
|--------|------------------|
| REQUESTED | Free cancellation |
| MATCHED | 20% fee (driver assigned) |
| EN_ROUTE | 50% fee (driver traveling) |
| IN_PROGRESS | Not allowed |

**Without State Pattern:**
```java
void cancelRide(String rideId) {
    Ride ride = getRide(rideId);
    switch (ride.getStatus()) {
        case REQUESTED:    /* no fee */  break;
        case MATCHED:      /* 20% fee */ break;
        case EN_ROUTE:     /* 50% fee */ break;
        case IN_PROGRESS:  throw new IllegalStateException();
    }
}
```
This switch repeats for every method — `startPickup()`, `complete()`, etc.

**With State Pattern:**
```java
class RequestedState  { void cancel(Ride r) { /* free  */ } }
class MatchedState    { void cancel(Ride r) { /* 20%   */ } }
class EnRouteState    { void cancel(Ride r) { /* 50%   */ } }
class InProgressState { void cancel(Ride r) { throw...; } }

// Clean delegation
void cancelRide(String rideId) {
    getRide(rideId).cancel();  // State handles it!
}
```

---

## Summary

| Pattern | Problem Solved | Use Case |
|---------|---------------|----------|
| **Observer** | Decouples event source from listeners | `Ride` notifies status changes without knowing who/how |
| **State** | Eliminates state-based conditionals | Each ride status has different behavior (fees, allowed actions) |

> **Current status:** Observer ✅ implemented. State ❌ not needed yet — the enum approach works fine for simple transitions. Add State Pattern when you need per-state behavior differences beyond just transition validation.
