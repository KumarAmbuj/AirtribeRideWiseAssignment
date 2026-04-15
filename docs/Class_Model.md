# Class Model

- **Rider**: Stores rider info (id, name, location).
- **Driver**: Stores driver info (id, name, location, vehicle type, availability, trip count).
- **Ride**: Manages ride details (requestor, assigned driver, status, distance).
- **FareReceipt**: Handles billing information generated upon completion.
- **Enums**: RideStatus (`REQUESTED`, `ASSIGNED`, `COMPLETED`, `CANCELLED`), VehicleType (`BIKE`, `AUTO`, `CAR`).
