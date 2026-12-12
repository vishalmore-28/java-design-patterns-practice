# BankingProxy — Protection Proxy Design Pattern in Spring Boot

Demonstrates the Protection Proxy pattern for banking operations (`deposit`, `withdraw`, `getBalance`, `checkBalance`), where `BankServiceProxy` intercepts invalid amounts and overdrafts before delegating to `BankServiceImpl`.

## Package Structure
- `com` — `BankingProxyApplication` Spring Boot entry point
- `com.service` — `BankService` interface and `BankServiceImpl` real subject
- `com.proxy` — `@Primary` `BankServiceProxy` enforcing validation & balance rules
- `com.runner` — `BankRunner` (`CommandLineRunner`) exercising valid and blocked scenarios

## Bugs Fixed & Enhancements
1. **Removed concrete downcasting in `BankServiceProxy`**: Added `getBalance()` to `BankService` interface so the proxy delegates cleanly through the interface instead of `instanceof BankServiceImpl` casting.
2. **Switched `BankRunner` to depend on `BankService` interface**: Marked `BankServiceProxy` as `@Primary` with `@Qualifier("bankServiceImpl")` injection so clients stay decoupled from the proxy concrete class.
3. **Added operation counters & JUnit 5 tests**: Tracked approved vs blocked operations in `BankServiceProxy` and verified overdraft/negative-amount protection with JUnit 5.

## Build, Test & Run
```bash
mvn test
```
