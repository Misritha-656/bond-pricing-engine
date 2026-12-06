package com.bondengine.cashflow;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.bondengine.daycount.DayCountCalculator;
import com.bondengine.model.BondInstrument;

public class CashFlowSchedule {

    private final DayCountCalculator dayCountCalculator =
            new DayCountCalculator();
    public List<CashFlow> generateSchedule(BondInstrument bond) {

        if (bond == null) {
            throw new IllegalArgumentException(
                    "Bond instrument is required");
        }

        List<CashFlow> schedule = new ArrayList<>();

        BigDecimal faceValue = bond.getFaceValue();
        BigDecimal annualCouponRate = bond.getAnnualCouponRate();
        int frequency = bond.getCouponPaymentsPerYear();

        if (12 % frequency != 0) {
            throw new IllegalArgumentException(
                    "Unsupported coupon frequency");
        }

        BigDecimal regularCoupon = faceValue
                .multiply(annualCouponRate)
                .divide(BigDecimal.valueOf(frequency),
                        10, RoundingMode.HALF_UP);

        int monthsBetweenPayments = 12 / frequency;
        LocalDate previousDate = bond.getIssueDate();

        while (previousDate.isBefore(bond.getMaturityDate())) {

            LocalDate nextDate = previousDate.plusMonths(
                    monthsBetweenPayments);

            LocalDate paymentDate = nextDate.isAfter(
                    bond.getMaturityDate())
                    ? bond.getMaturityDate() : nextDate;

            BigDecimal couponAmount = regularCoupon;

            if (paymentDate.isBefore(nextDate)) {

                long actualDays = java.time.temporal.ChronoUnit.DAYS
                        .between(previousDate, paymentDate);

                long regularPeriodDays =
                        java.time.temporal.ChronoUnit.DAYS
                                .between(previousDate, nextDate);

                couponAmount = regularCoupon
                        .multiply(BigDecimal.valueOf(actualDays))
                        .divide(BigDecimal.valueOf(regularPeriodDays),
                                10, RoundingMode.HALF_UP);
            }

            BigDecimal principalAmount = BigDecimal.ZERO;

            if (paymentDate.equals(bond.getMaturityDate())) {
                principalAmount = faceValue;
            }

            schedule.add(new CashFlow(
                    paymentDate, couponAmount, principalAmount));

            previousDate = paymentDate;
        }

        return schedule;
    }
    public List<CashFlow> generateSchedule(
            BondInstrument bond,
            String convention) {

        if (bond == null) {
            throw new IllegalArgumentException(
                    "Bond instrument is required");
        }

        if (convention == null || convention.isBlank()) {
            throw new IllegalArgumentException(
                    "Day-count convention is required");
        }

        List<CashFlow> schedule = new ArrayList<>();

        BigDecimal faceValue = bond.getFaceValue();
        BigDecimal annualCouponRate = bond.getAnnualCouponRate();

        int frequency = bond.getCouponPaymentsPerYear();

        if (12 % frequency != 0) {
            throw new IllegalArgumentException(
                    "Unsupported coupon frequency");
        }

        int monthsBetweenPayments = 12 / frequency;

        LocalDate previousDate = bond.getIssueDate();

        while (previousDate.isBefore(bond.getMaturityDate())) {

            LocalDate nextDate = previousDate.plusMonths(
                    monthsBetweenPayments);

            LocalDate paymentDate = nextDate.isAfter(
                    bond.getMaturityDate())
                    ? bond.getMaturityDate() : nextDate;
            double yearFraction =
                    dayCountCalculator.calculateYearFraction(
                            previousDate,
                            paymentDate,
                            convention);
            BigDecimal couponAmount = faceValue
                    .multiply(annualCouponRate)
                    .multiply(BigDecimal.valueOf(yearFraction))
                    .setScale(10, RoundingMode.HALF_UP);
            BigDecimal principalAmount = BigDecimal.ZERO;

            if (paymentDate.equals(bond.getMaturityDate())) {
                principalAmount = faceValue;
            }

            schedule.add(new CashFlow(
                    paymentDate,
                    couponAmount,
                    principalAmount));

            previousDate = paymentDate;
        }

        return schedule;
    }
}
