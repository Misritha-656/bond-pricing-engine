package com.bondengine.conventions;

public class BondConvention {

    private final String dayCountConvention;
    private final int couponPaymentsPerYear;

    public BondConvention(
            String dayCountConvention,
            int couponPaymentsPerYear) {

        if (dayCountConvention == null ||
                dayCountConvention.isBlank()) {
            throw new IllegalArgumentException(
                    "Day-count convention is required");
        }

        if (couponPaymentsPerYear <= 0) {
            throw new IllegalArgumentException(
                    "Coupon payment frequency must be positive");
        }

        this.dayCountConvention = dayCountConvention;
        this.couponPaymentsPerYear = couponPaymentsPerYear;
    }

    public String getDayCountConvention() {
        return dayCountConvention;
    }

    public int getCouponPaymentsPerYear() {
        return couponPaymentsPerYear;
    }
}
