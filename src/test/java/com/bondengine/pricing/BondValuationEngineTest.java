package com.bondengine.pricing;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.conventions.BondConvention;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;

public class BondValuationEngineTest {

    private BondInstrument createBond() {

        return new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );
    }

    private BondValuationEngine createEngine() {

        MarketDataProvider marketData = new MarketDataProvider();

        marketData.updateMarketYield(
                "BOND001",
                new BigDecimal("0.10")
        );

        return new BondValuationEngine(
                new CashFlowSchedule(),
                marketData
        );
    }
    private BigDecimal calculatePrice(
            String id,
            String faceValue,
            String couponRate,
            String marketYield,
            int frequency) {

        BondInstrument bond = new BondInstrument(
                id,
                new BigDecimal(faceValue),
                new BigDecimal(couponRate),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                frequency
        );

        MarketDataProvider marketData = new MarketDataProvider();

        marketData.updateMarketYield(
                id,
                new BigDecimal(marketYield)
        );

        BondValuationEngine engine = new BondValuationEngine(
                new CashFlowSchedule(),
                marketData
        );

        return engine.calculatePresentValue(bond, "ACT/365");
    }
    @Test
    public void testBondPresentValue() {

        BondInstrument bond = createBond();

        BondValuationEngine engine = createEngine();

        BigDecimal price = engine.calculatePresentValue(bond);

        assertEquals(
                9645.404949583763,
                price.doubleValue(),
                0.000001
        );
    }
    @Test(expected = IllegalArgumentException.class)
    public void testMissingMarketDataThrowsException() {

        BondInstrument bond = new BondInstrument(
                "BOND002",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );

        MarketDataProvider marketData = new MarketDataProvider();

        BondValuationEngine engine = new BondValuationEngine(
                new CashFlowSchedule(),
                marketData
        );

        engine.calculatePresentValue(bond);
    }
    @Test
    public void testACT360Pricing() {

        BondValuationEngine engine = createEngine();

        BigDecimal price = engine.calculatePresentValue(
                createBond(),
                "ACT/360"
        );

        assertTrue(price.compareTo(BigDecimal.ZERO) > 0);
    }
    @Test
    public void testACT365Pricing() {

        BondValuationEngine engine = createEngine();

        BigDecimal price = engine.calculatePresentValue(
                createBond(),
                "ACT/365"
        );

        assertTrue(price.compareTo(BigDecimal.ZERO) > 0);
    }
    @Test
    public void testThirty360Pricing() {

        BondValuationEngine engine = createEngine();

        BigDecimal price = engine.calculatePresentValue(
                createBond(),
                "30/360"
        );

        assertTrue(price.compareTo(BigDecimal.ZERO) > 0);
    }
    @Test
    public void testDifferentConventionsProduceDifferentPrices() {

        BondValuationEngine engine = createEngine();

        BigDecimal act360 = engine.calculatePresentValue(
                createBond(), "ACT/360");

        BigDecimal act365 = engine.calculatePresentValue(
                createBond(), "ACT/365");

        BigDecimal thirty360 = engine.calculatePresentValue(
                createBond(), "30/360");

        assertTrue(act360.compareTo(thirty360) < 0);

        assertTrue(thirty360.compareTo(act365) < 0);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testNullConventionRejected() {

        BondValuationEngine engine = createEngine();

        engine.calculatePresentValue(createBond(), null);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testEmptyConventionRejected() {

        BondValuationEngine engine = createEngine();

        engine.calculatePresentValue(createBond(), "");
    }
    @Test
    public void testBondConventionPricing() {

        BondValuationEngine engine = createEngine();

        BondConvention convention =
                new BondConvention("ACT/360", 2);

        BigDecimal price =
                engine.calculatePresentValueWithConvention(
                        createBond(),
                        convention
                );

        assertTrue(price.compareTo(BigDecimal.ZERO) > 0);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testMismatchedCouponFrequencyRejected() {

        BondValuationEngine engine = createEngine();

        BondConvention convention =
                new BondConvention("ACT/360", 4);

        engine.calculatePresentValueWithConvention(
                createBond(),
                convention
        );
    }
    @Test(expected = IllegalArgumentException.class)
    public void testNullBondConventionRejected() {

        BondValuationEngine engine = createEngine();

        engine.calculatePresentValueWithConvention(
                createBond(),
                null
        );
    }
    @Test
    public void testDifferentFaceValues() {

        BigDecimal smallBond = calculatePrice(
                "BOND101", "5000", "0.08", "0.10", 2);

        BigDecimal largeBond = calculatePrice(
                "BOND102", "50000", "0.08", "0.10", 2);

        assertTrue(largeBond.compareTo(smallBond) > 0);

        assertEquals(
                smallBond.doubleValue() * 10,
                largeBond.doubleValue(),
                0.000001
        );
    }
    @Test
    public void testDifferentCouponRates() {

        BigDecimal lowCoupon = calculatePrice(
                "BOND103", "10000", "0.04", "0.08", 2);

        BigDecimal highCoupon = calculatePrice(
                "BOND104", "10000", "0.12", "0.08", 2);

        assertTrue(highCoupon.compareTo(lowCoupon) > 0);
    }
    @Test
    public void testDifferentMarketYields() {

        BigDecimal lowYield = calculatePrice(
                "BOND105", "10000", "0.08", "0.05", 2);

        BigDecimal highYield = calculatePrice(
                "BOND106", "10000", "0.08", "0.12", 2);

        assertTrue(lowYield.compareTo(highYield) > 0);
    }
    @Test
    public void testDifferentCouponFrequencies() {

        BigDecimal annualPayments = calculatePrice(
                "BOND107", "10000", "0.08", "0.10", 1);

        BigDecimal quarterlyPayments = calculatePrice(
                "BOND108", "10000", "0.08", "0.10", 4);

        assertTrue(annualPayments.compareTo(BigDecimal.ZERO) > 0);

        assertTrue(quarterlyPayments.compareTo(BigDecimal.ZERO) > 0);
    }
}
