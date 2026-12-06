package com.bondengine.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.Test;

public class BondInstrumentTest {

    @Test
    public void testValidBondCreation() {

        BondInstrument bond = new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );

        org.junit.Assert.assertEquals(
                "BOND001",
                bond.getInstrumentId()
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroFaceValue() {

        new BondInstrument(
                "BOND001",
                BigDecimal.ZERO,
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeCouponRate() {

        new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("-0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                2
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidMaturityDate() {

        new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2028, 1, 1),
                LocalDate.of(2026, 1, 1),
                2
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroCouponFrequency() {

        new BondInstrument(
                "BOND001",
                new BigDecimal("10000"),
                new BigDecimal("0.08"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2028, 1, 1),
                0
        );
    }
}
