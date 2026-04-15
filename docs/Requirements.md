# RideWise Requirements

## Functional Requirements
- Register Riders and Drivers.
- Maintain locations and availability status.
- Allow riders to request rides and specify distance.
- Match a ride using strategies (Nearest Driver, Least Active Driver).
- Complete a ride and calculate fare based on chosen strategy (Default, Peak Hour).
- Track ride statuses (`REQUESTED`, `ASSIGNED`, `COMPLETED`, `CANCELLED`).

## Non-Functional Requirements
- Maintainable and readable codebase incorporating SOLID principles.
- Low coupling between services.
- Extensible via interfaces.
- Clear entity boundaries mirroring a production class layout.
