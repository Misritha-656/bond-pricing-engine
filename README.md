# High-Precision Bond Pricing Engine

## 1. Project Overview

The High-Precision Bond Pricing Engine is a Java-based application
designed to calculate the present value of bonds using contractual cash
flows and market yields.

The engine handles bond instrument data, market data, cash-flow schedule
generation, day-count conventions, bond valuation, and price elasticity
of demand.

The system follows a modular architecture in which each component
performs a specific responsibility.

## 2. Key Features

-   Bond instrument creation and input validation.
-   Market yield storage and retrieval.
-   Cash-flow schedule generation.
-   Day-count convention calculations:
    -   ACT/360
    -   ACT/365
    -   30/360
-   Present value calculation using market yield.
-   Demand price elasticity calculation using the midpoint method.
-   Automated unit and integration tests.
-   Performance benchmarking and sequential stress testing.
-   Docker-based application execution.

## 3. Technologies Used

  Technology           Purpose
  -------------------- ----------------------------------------------
  Java 21              Core application development
  Apache Maven 3.9.9   Build and dependency management
  Maven Wrapper        Consistent Maven version across environments
  JUnit 4.13.2         Automated testing
  BigDecimal           Financial amount and rate calculations
  Java Time API        Date and maturity calculations
  HashMap              Market yield storage
  Docker               Containerized application execution

## 4. Project Architecture

The application is divided into the following modules:

### 4.1 Model Module

**BondInstrument**

Stores the bond's details:

-   Instrument ID
-   Face value
-   Annual coupon rate
-   Issue date
-   Maturity date
-   Coupon payment frequency

It validates the bond information before use.

### 4.2 Market Module

**MarketDataProvider**

Stores and retrieves market yields for individual bonds using a HashMap.

### 4.3 Convention Module

**BondConvention**

Stores the day-count convention and coupon payment frequency used for
bond calculations.

### 4.4 Day Count Module

**DayCountCalculator**

Calculates the year fraction between two dates based on the selected
convention:

-   ACT/360
-   ACT/365
-   30/360

### 4.5 Cash Flow Module

**CashFlow**

Represents an individual bond payment containing coupon and principal
amounts.

**CashFlowSchedule**

Generates the bond's scheduled coupon payments and principal repayment
at maturity.

### 4.6 Pricing Module

**BondValuationEngine**

Calculates the present value of future bond cash flows by discounting
them using the market yield and selected day-count convention.

### 4.7 Elasticity Module

**DemandElasticityAnalyzer**

Calculates price elasticity of demand using the midpoint (arc
elasticity) method.

### 4.8 Benchmark Module

Contains performance benchmarking and sequential stress-testing programs
to evaluate pricing execution time and successful processing of multiple
bonds.

## 5. Bond Pricing Formula

The present value of a bond is calculated as:

\[ P=\sum{=tex}\_{i=1}\^{n}\frac{CF_i}{(1+y/m)^{t_i m}}{=tex} \]

Where:

-   P = Present value of the bond
-   CFᵢ = Cash flow at payment period i
-   y = Annual market yield
-   m = Coupon payments per year
-   tᵢ = Year fraction from the issue date to payment date
-   n = Total number of cash flows

The implementation uses BigDecimal for financial amounts and
intermediate calculations, with fractional discounting performed using
Java's Math.pow.

## 6. Project Structure

<h3>Project Structure</h3>

bond-pricing-engine/<br>
├── .mvn/<br>
│&nbsp;&nbsp;&nbsp;└── wrapper/<br>
├── mvnw<br>
├── mvnw.cmd<br>
├── pom.xml<br>
├── Dockerfile<br>
├── README.md<br>
├── SUBMISSION.md<br>
├── src/<br>
│&nbsp;&nbsp; ├── main/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp; └── java/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; └── com/bondengine/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── App.java<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── model/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── market/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── conventions/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── daycount/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── cashflow/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── pricing/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; ├── elasticity/<br>
│&nbsp;&nbsp; │&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; └── benchmark/<br>
│&nbsp;&nbsp; └── test/<br>
│&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; └── java/<br>
│&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; └── com/bondengine/

The tree shows the main package layout. Individual test class names are
not listed here; the test source files are located under
`src/test/java`.

## 7. Prerequisites

-   JDK 21 or later.
-   Git (for repository management).
-   Docker Desktop (for Docker execution).

Maven Wrapper is included, so a separate Maven installation is not
required.

## 8. How to Build and Run

Open a terminal in the project root directory, where pom.xml is
located.

### One-command compilation and execution

**Windows PowerShell or CMD:**

``` powershell
.\mvnw.cmd clean compile exec:java
```

**Linux / macOS:**

``` bash
./mvnw clean compile exec:java
```

This single command performs three operations:

1.  clean -- removes previous build files.
2.  compile -- compiles the Java source code.
3.  exec:java -- executes the main application.

### Run automated tests

**Windows PowerShell or CMD:**

``` powershell
.\mvnw.cmd clean test
```

**Linux / macOS:**

``` bash
./mvnw clean test
```

### Run complete verification

**Windows PowerShell or CMD:**

``` powershell
.\mvnw.cmd clean verify
```

**Linux / macOS:**

``` bash
./mvnw clean verify
```

## 9. Input

The application uses the following sample bond:

 ### Bond Details

| Parameter | Value |
|:---|:---|
| Bond ID | BOND001 |
| Face Value | 10000 |
| Annual Coupon Rate | 0.08 |
| Market Yield | 0.10 |
| Issue Date | 2026-01-01 |
| Maturity Date | 2028-01-01 |
| Coupon Frequency | 2 |
| Day Count Convention | ACT/365 |

## 10. Output


### BOND PRICING ENGINE

**Bond ID:** BOND001

**Face Value:** 10000

**Coupon Rate:** 0.08

**Market Yield:** 0.10

**Day Count Convention:** ACT/365

**Calculated Bond Price:** 9645.409605901508803617832736394763


## 11. Testing and Invariant Verification

The project contains **45 automated JUnit tests** covering:

-   Bond instrument validation.
-   Market data validation.
-   Day-count calculations.
-   Cash-flow schedule generation.
-   Bond valuation.
-   Day-count convention handling.
-   Demand elasticity calculations.
-   Integration scenarios.
-   Out-of-sample pricing scenarios.
-   Bond price behavior under different face values, coupon rates,
    market yields, and coupon frequencies.

Tests can be executed using:

``` powershell
.\mvnw.cmd clean test
```

## 12. Performance Benchmarking and Stress Testing

### 12.1 Performance Benchmark

A basic single-threaded benchmark was executed using 10,000 pricing
iterations after a warm-up phase.

  Metric                                   Result
  ------------------------ ----------------------
  Measured iterations                      10,000
  Total execution time                  84.383 ms
  Average execution time      8.4383 microseconds
  Throughput                 118,507 bonds/second

### 12.2 Sequential Stress Test

A sequential workload of 1,000 bonds was executed with varying bond
inputs.

  Metric                               Result
  ------------------ ------------------------
  Total bonds                           1,000
  Successful bonds                      1,000
  Failed bonds                              0
  Execution time                   81.3897 ms
  Throughput           12,286.57 bonds/second

These are observed results from basic local tests. They are not
concurrent-load or production-scale performance measurements.

### 12.3 Running Performance Tests

First, compile the project:

**Windows PowerShell or CMD:**

``` powershell
.\mvnw.cmd clean compile
```

Run the performance benchmark:

``` powershell
java -cp target/classes com.bondengine.benchmark.BondPricingBenchmark
```

Run the sequential stress test:

``` powershell
java -cp target/classes com.bondengine.benchmark.BondPricingStressTest
```

Run the complete automated test suite:

``` powershell
.\mvnw.cmd clean test
```

Verify the complete Maven build:

``` powershell
.\mvnw.cmd clean verify
```

**Important:** The two standalone Java commands above assume the class
names are `BondPricingBenchmark` and `BondPricingStressTest`, and that
both classes declare the package `com.bondengine.benchmark`. Confirm the
actual filenames and package declarations in your source code before
using these commands.

## 13. Run with Docker

### Prerequisites

-   Install and start Docker Desktop.
-   Open a terminal in the project root directory (the folder containing
    the `Dockerfile`).

### Step 1: Build the Docker image

``` bash
docker build -t bond-pricing-engine .
```

This command builds the Docker image using the project's Dockerfile and
tags it as `bond-pricing-engine`.

### Step 2: Run the application

``` bash
docker run --rm bond-pricing-engine
```

This command runs the bond pricing engine inside a Docker container. The
`--rm` option automatically removes the container after execution.

### Result

The application starts inside Docker and displays the bond pricing
output in the terminal.

The Docker build also executes the Maven verification process defined in
the Dockerfile before creating the final runtime image.

## 14. Design Decisions and Limitations

### Design Decisions

-   Modular architecture separates financial calculations from data
    management.
-   BigDecimal is used for financial amounts to reduce decimal rounding
    errors.
-   Java LocalDate is used for date-based calculations.
-   JUnit is used to validate functionality and important edge cases.
-   Maven Wrapper provides a consistent Maven runtime version.
-   Docker provides a consistent containerized execution environment.

### Limitations

-   The 30/360 implementation uses simplified day adjustment rules and
    does not cover every market-specific variant.
-   Valuation currently uses the issue date as the reference date.
-   Settlement-date accrued interest is not implemented.
-   The pricing engine uses a single market yield rather than a full
    yield curve.
-   Fractional-period discounting uses Math.pow and therefore involves
    double-precision arithmetic.
-   Market data storage uses an in-memory HashMap and does not provide
    concurrent access guarantees.

## 15. Future Enhancements

-   Support for additional market-specific day-count conventions.
-   Settlement-date and accrued-interest calculations.
-   Yield-curve-based discounting.
-   Improved concurrency support for market data.
-   Performance optimization for large bond portfolios.
-   More comprehensive stress testing and benchmarking.

## 16. Conclusion

The project provides a modular Java-based bond pricing application that
generates cash flows, applies day-count conventions, calculates present
value, and analyzes demand elasticity.

Its modular structure, automated tests, Docker-based execution, and
initial performance measurements provide a foundation for further
financial-engineering enhancements.
