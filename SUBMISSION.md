# Problem 1 – High-Precision Bond Pricing Engine

**Candidate Name:** Velpuri Misritha  
**Institution & Roll Identifier:** VIT-AP University | 23BCE9090  
**GitHub Repository Link:** https://github.com/Misritha-656/bond-pricing-engine
**Target Commit Hash:** 2445379f3f4ff331f72ab7dc16a832d8559664e6

## 1. Problem Definition

The objective is to develop a deterministic bond pricing engine that calculates the present value of contractual cash flows using bond details, market yields, cash-flow schedules, and day-count conventions. The system also supports price elasticity of demand calculations. Input validation, modularity, and reliable handling of edge cases are essential.

## 2. Solution Approach with Use Case

The application follows these steps:

1. Create a bond using its ID, face value, coupon rate, issue date, maturity date, and coupon frequency.
2. Store and retrieve the corresponding market yield.
3. Select ACT/360, ACT/365, or 30/360.
4. Generate coupon and principal payment schedules.
5. Calculate year fractions for payment periods.
6. Discount future cash flows using the market yield to calculate the bond price.
7. Calculate demand price elasticity using the midpoint method.

**Design decisions:** Java BigDecimal is used for financial amounts to reduce decimal rounding errors. The Java Time API handles date calculations. HashMap provides instrument-ID-based market-yield lookup.

## 3. User Interface Design

The application provides a command-line interface (CLI). Users execute the application and view bond details and calculated prices in the terminal. A graphical interface is outside the current implementation scope.

## 4. System Architecture & Technical Approach

The application uses Java 21 compatibility and Maven.

The pricing model calculates present value:

\[
P=\sum_{i=1}^{n}\frac{CF_i}{(1+y/m)^{t_i m}}
\]

Where P is the bond price, CFᵢ is a cash flow, y is the annual market yield, m is the coupon frequency, and tᵢ is the year fraction from the issue date to the payment date.

**Main modules:**

- `BondInstrument`: Stores bond details and validates inputs.
- `MarketDataProvider`: Stores and retrieves market yields.
- `BondConvention`: Represents the day-count convention and coupon frequency.
- `DayCountCalculator`: Calculates year fractions.
- `CashFlow` and `CashFlowSchedule`: Represent and generate payments.
- `BondValuationEngine`: Calculates discounted cash flows and bond price.
- `DemandElasticityAnalyzer`: Calculates price elasticity using the midpoint method.

The modular design separates financial calculations, market data, and cash-flow generation.

## 5. Invariants, Concurrency & Edge Conditions

The implementation validates the following conditions:

- Face value must be positive.
- Coupon rate and market yield must not be negative.
- Maturity date must be after issue date.
- Coupon frequency must be positive and supported.
- Cash-flow amounts must not be negative.
- Missing market data and unsupported conventions are rejected.
- Invalid elasticity inputs are rejected.

The project contains **45 automated JUnit tests** covering validation, market data, day-count calculations, schedules, pricing, elasticity, integration, and out-of-sample scenarios.

The HashMap-based market-data provider is not thread-safe. Concurrent access would require synchronization or a suitable concurrent data structure.

## 6. Empirical Benchmarks & Performance Metrics

The project passed 45 automated JUnit tests and Maven verification.

**Environment:**

- Runtime: JDK 25.0.2
- Compiler target: Java 21
- Maven Wrapper: 3.9.9
- JUnit: 4.13.2

**Performance benchmark:** 10,000 single-threaded pricing iterations after warm-up.

| Metric | Result |
|---|---:|
| Total execution time | 84.383 ms |
| Average execution time | 8.4383 microseconds |
| Throughput | 118,507 bonds/second |

**Sequential stress test:**

| Metric | Result |
|---|---:|
| Total bonds | 1,000 |
| Successful | 1,000 |
| Failed | 0 |
| Execution time | 81.3897 ms |
| Throughput | 12,286.57 bonds/second |

These are local measurements from single-threaded/sequential tests, not concurrent-load or production-scale benchmarks.

## 7. Trade-Off Analysis & Scalability Limits

BigDecimal improves monetary calculation reliability but requires more processing than primitive numeric types. Fractional discounting uses Math.pow, which introduces double-precision conversion.

The in-memory HashMap is suitable for the current implementation but does not provide persistence or thread-safe concurrent updates.

At 10× workload, repeated date calculations, schedule generation, object allocation, and market-data access may become bottlenecks. Potential improvements include caching reusable calculations, concurrent data structures, profiling-guided optimization, and yield-curve support.

Current limitations include simplified 30/360 calculations, no settlement-date accrued interest, and no full yield-curve model.

## 8. AI Assistance Audit Log

**AI tools used:**

1. **ChatGPT (OpenAI):** Used to review implementation approaches, investigate selected debugging issues, discuss test scenarios, and prepare technical documentation.
2. **Google Gemini:** Used to explore implementation approaches and understand technical concepts.

**Flawed AI-generated logic and correction:** An initial pricing implementation did not correctly apply the selected day-count convention throughout cash-flow scheduling and discounting. This issue was identified during code review and corrected by implementing convention-aware scheduling and discounting. The updated implementation was checked using automated tests.

AI tools assisted development; implementation decisions, code, and test results were reviewed during the project.
