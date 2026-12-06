package com.bondengine;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;
import com.bondengine.pricing.BondValuationEngine;

public class App {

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
        BigDecimal price = engine.calculatePresentValue(
                bond,
                "ACT/365"
        );
        System.out.println("========== BOND PRICING ENGINE ==========");
        System.out.println("Bond ID: " + bond.getInstrumentId());
        System.out.println("Face Value: " + bond.getFaceValue());
        System.out.println("Coupon Rate: " + bond.getAnnualCouponRate());
        System.out.println("Market Yield: 0.10");
        System.out.println("Day Count Convention: ACT/365");
        System.out.println("Calculated Bond Price: " + price);
        System.out.println("=========================================");
    }
}

