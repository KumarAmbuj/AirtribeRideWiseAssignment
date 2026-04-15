# Object Relationships

- **Rider → Ride**: Association. A rider requests a ride.
- **Driver → Ride**: Association. A driver completes a ride.
- **Ride → FareReceipt**: Composition. A ride calculates and holds its specific fare receipt upon completion. The lifecycle of a Receipt strictly rests within the host ride entity.
- **RideService → Strategies**: Composition. The ride system relies on dynamic matching and fare interfaces to perform calculations dynamically.
