package com.bondengine.integration;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;
import com.bondengine.pricing.BondValuationEngine;

public class BondPricingIntegrationTest {

    @Test
    public void testCompleteBondPricingWorkflow() {
        BondInstrument bond = new BondInstrument(
                "BOND100",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );
        MarketDataProvider marketData = new MarketDataProvider();

        marketData.updateMarketYield(
                "BOND100",
                new BigDecimal("0.10")
        );
        CashFlowSchedule schedule = new CashFlowSchedule();
        BondValuationEngine engine = new BondValuationEngine(
                schedule,
                marketData
        );
        BigDecimal price = engine.calculatePresentValue(bond);
        assertTrue(price.compareTo(BigDecimal.ZERO) > 0);

        assertEquals(
                9645.404949583763,
                price.doubleValue(),
                0.000001
        );
    }
}

