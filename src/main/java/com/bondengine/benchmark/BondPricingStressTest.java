package com.bondengine.benchmark;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;
import com.bondengine.pricing.BondValuationEngine;

public class BondPricingStressTest {

    public static void main(String[] args) {

        int totalBonds = 1000;
        int successful = 0;
        int failed = 0;

        long startTime = System.nanoTime();

        for (int i = 1; i <= totalBonds; i++) {

            try {
                String bondId = "STRESS" + i;
                BigDecimal faceValue =
                        new BigDecimal(5000 + (i * 10));

                BigDecimal couponRate =
                        new BigDecimal("0.04")
                                .add(new BigDecimal(i % 9)
                                .multiply(new BigDecimal("0.01")));

                BigDecimal marketYield =
                        new BigDecimal("0.05")
                                .add(new BigDecimal(i % 8)
                                .multiply(new BigDecimal("0.01")));

                int frequency = (i % 2 == 0) ? 2 : 4;

                BondInstrument bond = new BondInstrument(
                        bondId,
                        faceValue,
                        couponRate,
                        LocalDate.of(2026, 1, 1),
                        LocalDate.of(2028, 1, 1),
                        frequency
                );

                MarketDataProvider marketData =
                        new MarketDataProvider();

                marketData.updateMarketYield(
                        bondId,
                        marketYield
                );

                BondValuationEngine engine =
                        new BondValuationEngine(
                                new CashFlowSchedule(),
                                marketData
                        );

                BigDecimal price =
                        engine.calculatePresentValue(
                                bond,
                                "ACT/365"
                        );

                if (price != null &&
                        price.compareTo(BigDecimal.ZERO) > 0) {
                    successful++;
                } else {
                    failed++;
                }

            } catch (Exception e) {
                failed++;
            }
        }

        long endTime = System.nanoTime();

        double totalTimeMs =
                (endTime - startTime) / 1_000_000.0;

        double throughput =
                totalBonds / (totalTimeMs / 1000.0);

        System.out.println("====== BOND PRICING STRESS TEST ======");
        System.out.println("Total bonds: " + totalBonds);
        System.out.println("Successful: " + successful);
        System.out.println("Failed: " + failed);
        System.out.println("Execution time: " + totalTimeMs + " ms");
        System.out.println("Throughput: " + throughput + " bonds/second");
        System.out.println("======================================");
    }
}
