package com.bondengine.model;
import java.math.BigDecimal;
import java.time.LocalDate;
public class BondInstrument {
    private final String instrumentId;
    private final BigDecimal faceValue;
    private final BigDecimal annualCouponRate;
    private final LocalDate issueDate;
    private final LocalDate maturityDate;
    private final int couponPaymentsPerYear;
    public BondInstrument(
            String instrumentId,
            BigDecimal faceValue,
            BigDecimal annualCouponRate,
            LocalDate issueDate,
            LocalDate maturityDate,
            int couponPaymentsPerYear) {

        if (instrumentId == null || instrumentId.isBlank()) {
            throw new IllegalArgumentException("Instrument ID is required");
        }

        if (faceValue == null ||
                faceValue.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Face value must be positive");
        }

        if (annualCouponRate == null ||
                annualCouponRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Coupon rate cannot be negative");
        }

        if (issueDate == null || maturityDate == null ||
                !maturityDate.isAfter(issueDate)) {
            throw new IllegalArgumentException("Invalid bond dates");
        }

        if (couponPaymentsPerYear <= 0) {
            throw new IllegalArgumentException("Payment frequency must be positive");
        }

        this.instrumentId = instrumentId;
        this.faceValue = faceValue;
        this.annualCouponRate = annualCouponRate;
        this.issueDate = issueDate;
        this.maturityDate = maturityDate;
        this.couponPaymentsPerYear = couponPaymentsPerYear;
    }
    public String getInstrumentId() {
        return instrumentId;
    }

    public BigDecimal getFaceValue() {
        return faceValue;
    }

    public BigDecimal getAnnualCouponRate() {
        return annualCouponRate;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getMaturityDate() {
        return maturityDate;
    }

    public int getCouponPaymentsPerYear() {
        return couponPaymentsPerYear;
    }
}

