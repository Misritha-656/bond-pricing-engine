package com.bondengine.cashflow;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import com.bondengine.model.BondInstrument;
public class CashFlowScheduleTest {
    @Test
    public void testCashFlowGeneration() {

        BondInstrument bond = new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule = generator.generateSchedule(bond);

        assertEquals(4, schedule.size());

        assertEquals(0, new BigDecimal("400")
                .compareTo(schedule.get(0).getCouponAmount()));

        assertEquals(0, new BigDecimal("10000")
                .compareTo(schedule.get(3).getPrincipalAmount()));

        assertEquals(0, new BigDecimal("10400")
                .compareTo(schedule.get(3).getTotalAmount()));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testNullBondRejected() {

        CashFlowSchedule generator = new CashFlowSchedule();

        generator.generateSchedule(null);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testUnsupportedCouponFrequency() {

        BondInstrument bond = new BondInstrument(
                "BOND002",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                5
        );

        CashFlowSchedule generator = new CashFlowSchedule();

        generator.generateSchedule(bond);
    }
    @Test
    public void testIrregularMaturityDate() {

        BondInstrument bond = new BondInstrument(
                "BOND003",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2027, 10, 15),
                2
        );

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule = generator.generateSchedule(bond);

        assertEquals(4, schedule.size());

        assertEquals(
                LocalDate.of(2027, 10, 15),
                schedule.get(3).getPaymentDate()
        );

        assertEquals(0, new BigDecimal("10000")
                .compareTo(schedule.get(3).getPrincipalAmount()));
    }
    @Test
    public void testStubPeriodCouponCalculation() {

        BondInstrument bond = new BondInstrument(
                "BOND004",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2027, 10, 15),
                2
        );

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule = generator.generateSchedule(bond);

        BigDecimal expectedCoupon = new BigDecimal("400")
                .multiply(new BigDecimal("106"))
                .divide(
                        new BigDecimal("184"),
                        10,
                        RoundingMode.HALF_UP
                );

        assertEquals(0, expectedCoupon.compareTo(
                schedule.get(3).getCouponAmount()));
    }
    @Test
    public void testAct360Convention() {

        BondInstrument bond = createTestBond();

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule =
                generator.generateSchedule(bond, "ACT/360");

        BigDecimal expected = new BigDecimal("10000")
                .multiply(new BigDecimal("0.08"))
                .multiply(new BigDecimal("181"))
                .divide(new BigDecimal("360"), 10,
                        RoundingMode.HALF_UP);

        assertEquals(0, expected.compareTo(
                schedule.get(0).getCouponAmount()));
    }
    @Test
    public void testAct365Convention() {

        BondInstrument bond = createTestBond();

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule =
                generator.generateSchedule(bond, "ACT/365");

        BigDecimal expected = new BigDecimal("10000")
                .multiply(new BigDecimal("0.08"))
                .multiply(new BigDecimal("181"))
                .divide(new BigDecimal("365"), 10,
                        RoundingMode.HALF_UP);

        assertEquals(0, expected.compareTo(
                schedule.get(0).getCouponAmount()));
    }
    @Test
    public void test30_360Convention() {

        BondInstrument bond = createTestBond();

        CashFlowSchedule generator = new CashFlowSchedule();

        List<CashFlow> schedule =
                generator.generateSchedule(bond, "30/360");

        assertEquals(0, new BigDecimal("400").compareTo(
                schedule.get(0).getCouponAmount()));
    }
    @Test
    public void testDifferentConventionsProduceDifferentCoupons() {

        BondInstrument bond = createTestBond();

        CashFlowSchedule generator = new CashFlowSchedule();

        BigDecimal act360 = generator.generateSchedule(
                bond, "ACT/360").get(0).getCouponAmount();

        BigDecimal act365 = generator.generateSchedule(
                bond, "ACT/365").get(0).getCouponAmount();

        BigDecimal thirty360 = generator.generateSchedule(
                bond, "30/360").get(0).getCouponAmount();

        assertTrue(act360.compareTo(thirty360) > 0);
        assertTrue(thirty360.compareTo(act365) > 0);
    }
    private BondInstrument createTestBond() {

        return new BondInstrument(
                "BOND005",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );
    }
}
