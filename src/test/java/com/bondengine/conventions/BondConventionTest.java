package com.bondengine.conventions;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class BondConventionTest {

    @Test
    public void testValidBondConvention() {

        BondConvention convention = new BondConvention(
                "ACT/365",
                2
        );

        assertEquals(
                "ACT/365",
                convention.getDayCountConvention()
        );

        assertEquals(
                2,
                convention.getCouponPaymentsPerYear()
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testEmptyDayCountConvention() {

        new BondConvention("", 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroCouponFrequency() {

        new BondConvention("ACT/365", 0);
    }
}

