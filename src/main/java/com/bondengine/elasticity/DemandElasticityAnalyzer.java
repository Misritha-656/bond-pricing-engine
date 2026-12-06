package com.bondengine.elasticity;

import java.math.BigDecimal;
import java.math.MathContext;

public class DemandElasticityAnalyzer {

    private static final MathContext MC = MathContext.DECIMAL128;

    public BigDecimal calculateElasticity(
            BigDecimal initialPrice,
            BigDecimal finalPrice,
            BigDecimal initialDemand,
            BigDecimal finalDemand) {
        if (initialPrice == null || finalPrice == null ||
                initialDemand == null || finalDemand == null) {
            throw new IllegalArgumentException("All inputs are required");
        }

        if (initialPrice.compareTo(BigDecimal.ZERO) <= 0 ||
                finalPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Prices must be positive");
        }

        if (initialDemand.compareTo(BigDecimal.ZERO) < 0 ||
                finalDemand.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Demand cannot be negative");
        }

        if (initialPrice.compareTo(finalPrice) == 0) {
            throw new IllegalArgumentException(
                    "Elasticity cannot be calculated when price is unchanged");
        }
        BigDecimal changeInDemand = finalDemand.subtract(initialDemand);

        BigDecimal averageDemand = initialDemand.add(finalDemand)
                .divide(BigDecimal.valueOf(2), MC);

        BigDecimal changeInPrice = finalPrice.subtract(initialPrice);

        BigDecimal averagePrice = initialPrice.add(finalPrice)
                .divide(BigDecimal.valueOf(2), MC);

        if (averageDemand.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException(
                    "Average demand must be greater than zero");
        }

        BigDecimal demandChangePercentage =
                changeInDemand.divide(averageDemand, MC);

        BigDecimal priceChangePercentage =
                changeInPrice.divide(averagePrice, MC);

        return demandChangePercentage.divide(
                priceChangePercentage, MC);
    }
}

