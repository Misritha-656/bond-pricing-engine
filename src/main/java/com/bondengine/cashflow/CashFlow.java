package com.bondengine.cashflow;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CashFlow {

    private final LocalDate paymentDate;
    private final BigDecimal couponAmount;
    private final BigDecimal principalAmount;

    public CashFlow(
            LocalDate paymentDate,
            BigDecimal couponAmount,
            BigDecimal principalAmount) {

        if (paymentDate == null) {
            throw new IllegalArgumentException("Payment date is required");
        }

        if (couponAmount == null ||
                couponAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid coupon amount");
        }

        if (principalAmount == null ||
                principalAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid principal amount");
        }

        this.paymentDate = paymentDate;
        this.couponAmount = couponAmount;
        this.principalAmount = principalAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public BigDecimal getCouponAmount() {
        return couponAmount;
    }

    public BigDecimal getPrincipalAmount() {
        return principalAmount;
    }

    public BigDecimal getTotalAmount() {
        return couponAmount.add(principalAmount);
    }
}

