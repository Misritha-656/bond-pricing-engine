package com.bondengine.daycount;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DayCountCalculator {

    public double calculateYearFraction(
            LocalDate startDate,
            LocalDate endDate,
            String convention) {
        if (startDate == null || endDate == null ||
                !endDate.isAfter(startDate)) {

            throw new IllegalArgumentException(
                    "Invalid date range"
            );
        }
        if (convention == null || convention.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Day-count convention is required"
            );
        }
        long actualDays = ChronoUnit.DAYS.between(
                startDate,
                endDate
        );

        switch (convention.trim().toUpperCase()) {

            case "ACT/360":
                return (double) actualDays / 360;

            case "ACT/365":
                return (double) actualDays / 365;

            case "30/360":

                int startDay = Math.min(
                        startDate.getDayOfMonth(), 30
                );

                int endDay = Math.min(
                        endDate.getDayOfMonth(), 30
                );

                int days360 =
                        (endDate.getYear() - startDate.getYear()) * 360
                        + (endDate.getMonthValue()
                        - startDate.getMonthValue()) * 30
                        + (endDay - startDay);

                return (double) days360 / 360;

            default:
                throw new IllegalArgumentException(
                        "Unsupported day-count convention: " + convention
                );
        }
    }
}
