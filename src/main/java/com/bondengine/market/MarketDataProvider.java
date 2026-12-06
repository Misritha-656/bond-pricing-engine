package com.bondengine.market;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class MarketDataProvider {
    private final Map<String, BigDecimal> marketYields = new HashMap<>();
    public void updateMarketYield(String instrumentId, BigDecimal marketYield) {

        if (instrumentId == null || instrumentId.isBlank()) {
            throw new IllegalArgumentException("Instrument ID is required");
        }

        if (marketYield == null ||
                marketYield.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Market yield cannot be negative");
        }

        marketYields.put(instrumentId, marketYield);
    }
    public BigDecimal getMarketYield(String instrumentId) {

        BigDecimal yield = marketYields.get(instrumentId);

        if (yield == null) {
            throw new IllegalArgumentException(
                    "Market yield not available for: " + instrumentId);
        }

        return yield;
    }
    public boolean containsMarketData(String instrumentId) {
        return marketYields.containsKey(instrumentId);
    }
}
