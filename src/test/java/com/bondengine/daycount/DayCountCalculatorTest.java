package com.bondengine.daycount;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class DayCountCalculatorTest {
    @Test
    public void testActual360Convention() {

        DayCountCalculator calculator = new DayCountCalculator();

        double result = calculator.calculateYearFraction(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 4, 1),
                "ACT/360"
        );

        assertEquals(0.25, result, 0.000001);
    }
    @Test
    public void testActual365Convention() {

        DayCountCalculator calculator = new DayCountCalculator();

        double result = calculator.calculateYearFraction(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 4, 1),
                "ACT/365"
        );

        assertEquals(90.0 / 365.0, result, 0.000001);
    }
    @Test
    public void testThirty360Convention() {

        DayCountCalculator calculator = new DayCountCalculator();

        double result = calculator.calculateYearFraction(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 4, 1),
                "30/360"
        );

        assertEquals(0.25, result, 0.000001);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testNullConventionRejected() {

        DayCountCalculator calculator = new DayCountCalculator();

        calculator.calculateYearFraction(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 4, 1),
                null
        );
    }
    @Test(expected = IllegalArgumentException.class)
    public void testEmptyConventionRejected() {

        DayCountCalculator calculator = new DayCountCalculator();

        calculator.calculateYearFraction(
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 4, 1),
                ""
        );
    }
}
