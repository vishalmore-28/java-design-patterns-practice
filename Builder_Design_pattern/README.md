# Builder_Design_pattern — Fluent Builder Pattern in Java & Spring Boot

Demonstrates the GoF Builder pattern with immutable domain objects (`A`, `TravelBooking`) and fluent builders (`ABuilder`, `TravelBookingBuilder`) executed via a Spring Boot `CommandLineRunner`.

## Package Structure
- `com` — `BuilderDesignPatternApplication` Boot entry point with `CommandLineRunner`
- `com.builder.model` — Immutable `A` and `TravelBooking` domain objects
- `com.builder.pattern` — Fluent `ABuilder` and `TravelBookingBuilder`
- `com.builder.validation` — `BeanValidator` guards for non-blank fields, positive passenger counts, and distinct routes

## Bugs Fixed & Enhancements
1. **Made domain models immutable & validated**: Replaced mutable zero-arg setters on `A` and `TravelBooking` with validated constructor enforcement inside `build()`.
2. **Fixed naming & data typos**: Renamed `setPassangers` -> `setPassengers`, corrected `"Hydrabad"` -> `"Hyderabad"`, and activated Task 1 (`ABuilder`) alongside Task 2 (`TravelBookingBuilder`).
3. **Organized packages & added JUnit 5 tests**: Separated `model`, `pattern`, and `validation` packages and added unit tests covering fluent construction, route mismatch (`source == destination`), and invalid passenger counts.

## Build, Test & Run
```bash
mvn test
```
