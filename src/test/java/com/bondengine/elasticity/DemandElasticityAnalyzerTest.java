package com.bondengine.elasticity;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class DemandElasticityAnalyzerTest {

    @Test
    public void testDemandElasticity() {

        DemandElasticityAnalyzer analyzer =
                new DemandElasticityAnalyzer();

        BigDecimal result = analyzer.calculateElasticity(
                new BigDecimal("1000"),
                new BigDecimal("900"),
                new BigDecimal("100"),
                new BigDecimal("120")
        );

        assertEquals(
                -1.7272727272727272,
                result.doubleValue(),
                0.000001
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testSamePriceThrowsException() {

        DemandElasticityAnalyzer analyzer =
                new DemandElasticityAnalyzer();

        analyzer.calculateElasticity(
                new BigDecimal("1000"),
                new BigDecimal("1000"),
                new BigDecimal("100"),
                new BigDecimal("120")
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroDemandThrowsException() {

        DemandElasticityAnalyzer analyzer =
                new DemandElasticityAnalyzer();

        analyzer.calculateElasticity(
                new BigDecimal("1000"),
                new BigDecimal("900"),
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );
    }
}
