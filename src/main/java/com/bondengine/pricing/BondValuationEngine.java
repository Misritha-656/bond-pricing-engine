package com.bondengine.pricing;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

import com.bondengine.cashflow.CashFlow;
import com.bondengine.cashflow.CashFlowSchedule;
import com.bondengine.conventions.BondConvention;
import com.bondengine.daycount.DayCountCalculator;
import com.bondengine.market.MarketDataProvider;
import com.bondengine.model.BondInstrument;

public class BondValuationEngine {

    private static final MathContext MC = MathContext.DECIMAL128;

    private final CashFlowSchedule cashFlowSchedule;
    private final MarketDataProvider marketDataProvider;
    private final DayCountCalculator dayCountCalculator;
    public BondValuationEngine(
            CashFlowSchedule cashFlowSchedule,
            MarketDataProvider marketDataProvider) {

        if (cashFlowSchedule == null || marketDataProvider == null) {
            throw new IllegalArgumentException(
                    "Pricing dependencies are required");
        }

        this.cashFlowSchedule = cashFlowSchedule;
        this.marketDataProvider = marketDataProvider;
        this.dayCountCalculator = new DayCountCalculator();
    }
    public BigDecimal calculatePresentValue(BondInstrument bond) {

        if (bond == null) {
            throw new IllegalArgumentException("Bond is required");
        }

        BigDecimal marketYield =
                marketDataProvider.getMarketYield(
                        bond.getInstrumentId());

        int frequency = bond.getCouponPaymentsPerYear();

        BigDecimal periodicYield = marketYield.divide(
                BigDecimal.valueOf(frequency), MC);

        BigDecimal discountFactorBase =
                BigDecimal.ONE.add(periodicYield);

        List<CashFlow> cashFlows =
                cashFlowSchedule.generateSchedule(bond);

        BigDecimal presentValue = BigDecimal.ZERO;

        int period = 1;

        for (CashFlow cashFlow : cashFlows) {

            BigDecimal discountFactor =
                    discountFactorBase.pow(period, MC);

            BigDecimal discountedPayment =
                    cashFlow.getTotalAmount().divide(
                            discountFactor, MC);

            presentValue = presentValue.add(
                    discountedPayment, MC);

            period++;
        }

        return presentValue;
    }
    public BigDecimal calculatePresentValue(
            BondInstrument bond,
            String convention) {

        if (bond == null) {
            throw new IllegalArgumentException("Bond is required");
        }

        if (convention == null || convention.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Day-count convention is required");
        }

        BondConvention bondConvention = new BondConvention(
                convention,
                bond.getCouponPaymentsPerYear()
        );

        return calculatePresentValueWithConvention(
                bond,
                bondConvention
        );
    }
    public BigDecimal calculatePresentValueWithConvention(
            BondInstrument bond,
            BondConvention convention) {

        if (bond == null) {
            throw new IllegalArgumentException("Bond is required");
        }

        if (convention == null) {
            throw new IllegalArgumentException(
                    "Bond convention is required");
        }

        if (convention.getCouponPaymentsPerYear()
                != bond.getCouponPaymentsPerYear()) {

            throw new IllegalArgumentException(
                    "Coupon frequency does not match bond");
        }

        BigDecimal marketYield =
                marketDataProvider.getMarketYield(
                        bond.getInstrumentId());

        int frequency = convention.getCouponPaymentsPerYear();

        BigDecimal periodicYield = marketYield.divide(
                BigDecimal.valueOf(frequency), MC);

        BigDecimal discountFactorBase =
                BigDecimal.ONE.add(periodicYield);
        List<CashFlow> cashFlows =
                cashFlowSchedule.generateSchedule(
                        bond,
                        convention.getDayCountConvention()
                );

        BigDecimal presentValue = BigDecimal.ZERO;

        for (CashFlow cashFlow : cashFlows) {

            double yearFraction =
                    dayCountCalculator.calculateYearFraction(
                            bond.getIssueDate(),
                            cashFlow.getPaymentDate(),
                            convention.getDayCountConvention()
                    );

            double periods = yearFraction * frequency;

            double discountFactorValue = Math.pow(
                    discountFactorBase.doubleValue(),
                    periods
            );

            BigDecimal discountFactor =
                    BigDecimal.valueOf(discountFactorValue);

            BigDecimal discountedPayment =
                    cashFlow.getTotalAmount().divide(
                            discountFactor, MC);

            presentValue = presentValue.add(
                    discountedPayment, MC);
        }

        return presentValue;
    }
}


