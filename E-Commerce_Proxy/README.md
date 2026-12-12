# E-Commerce_Proxy — Authentication & Authorization Proxy in Spring Boot

Demonstrates the Protection Proxy pattern for an e-commerce catalog (`viewProduct`, `viewProductDetails`, `purchaseProduct`), enforcing guest, read-only user, and authorized-buyer access controls before delegating to `ProductServiceImpl`.

## Package Structure
- `com` — `ECommerceProxyApplication` Spring Boot entry point
- `com.model` — Immutable `Product` Java 17/25 record
- `com.service` — `ProductService` interface and `ProductServiceImpl` catalog service
- `com.proxy` — `@Primary` `ProductServiceProxy` enforcing authentication & authorization
- `com.runner` — `ProductRunner` exercising guest, read-only, and authorized flows

## Bugs Fixed & Enhancements
1. **Added real multi-item catalog & lookup validation**: Replaced hardcoded single-product printouts in `ProductServiceImpl` with a `Product` record catalog (`101` Laptop, `102` Smartphone, `103` Headphones) and guards for non-positive or unknown product IDs.
2. **Removed duplicate print/TODO clutter & returned verifiable outcomes**: Methods return explicit status/receipt strings so both CLI output and automated JUnit 5 assertions verify access denials and purchases.
3. **Added `@Primary` proxy wiring & JUnit 5 role tests**: Verified guest denial, authenticated read-only access, authorized purchase, and invalid product ID handling.

## Build, Test & Run
```bash
mvn test
```
