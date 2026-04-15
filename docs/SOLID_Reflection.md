# SOLID Reflection

- **SRP (Single Responsibility Principle)**: Classes like `RideService`, `RiderService`, and `IdGenerator` manage only their specific duties. They don't cross into printing out CLI commands or evaluating data parsing exceptions.
- **OCP (Open/Closed Principle)**: New fare calculation or ride matching strategies can be added entirely by implementing `FareStrategy` and `RideMatchingStrategy` without modifying the `RideService`.
- **LSP (Liskov Substitution Principle)**: Instances of `NearestDriverStrategy` or `LeastActiveDriverStrategy` are perfectly interchangeable where `RideMatchingStrategy` is expected through DI.
- **ISP (Interface Segregation Principle)**: The strategy interfaces (`FareStrategy`, `RideMatchingStrategy`) are extremely small and focused on a single logical behavior.
- **DIP (Dependency Inversion Principle)**: `RideService` communicates with the matching mechanisms and fare algorithms via abstractions (`RideMatchingStrategy` and `FareStrategy`). It does not rely manually on instantiated classes.
