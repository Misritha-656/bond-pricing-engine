package com.bondengine.benchmark;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;
import com.bondengine.pricing.BondValuationEngine;

public class BondPricingBenchmark {

    public static void main(String[] args) {

        BondInstrument bond = new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );

        MarketDataProvider marketData = new MarketDataProvider();

        marketData.updateMarketYield(
                "BOND001",
                new BigDecimal("0.10")
        );

        CashFlowSchedule schedule = new CashFlowSchedule();

        BondValuationEngine engine = new BondValuationEngine(
                schedule,
                marketData
        );

        int warmupIterations = 1000;
        int benchmarkIterations = 10000;

        BigDecimal checksum = BigDecimal.ZERO;

        for (int i = 0; i < warmupIterations; i++) {
            engine.calculatePresentValue(bond, "ACT/365");
        }

        long startTime = System.nanoTime();

        for (int i = 0; i < benchmarkIterations; i++) {

            BigDecimal price =
                    engine.calculatePresentValue(bond, "ACT/365");

            checksum = checksum.add(price);
        }

        long endTime = System.nanoTime();

        long totalTime = endTime - startTime;

        double averageTime =
                (double) totalTime / benchmarkIterations;

        double throughput =
                benchmarkIterations /
                (totalTime / 1_000_000_000.0);

        System.out.println("====== BOND PRICING BENCHMARK ======");

        System.out.println("Warm-up iterations: "
                + warmupIterations);

        System.out.println("Benchmark iterations: "
                + benchmarkIterations);

        System.out.println("Total time: "
                + totalTime / 1_000_000.0 + " ms");

        System.out.println("Average time per pricing: "
                + averageTime / 1000.0 + " microseconds");

        System.out.println("Throughput: "
                + throughput + " bonds/second");

        System.out.println("Checksum: " + checksum);

        System.out.println("===================================");
    }
}

