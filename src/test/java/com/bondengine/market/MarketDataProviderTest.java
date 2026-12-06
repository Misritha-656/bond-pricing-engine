package com.bondengine.market;

import java.math.BigDecimal;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class MarketDataProviderTest {

    @Test
    public void testUpdateAndRetrieveMarketYield() {

        MarketDataProvider provider = new MarketDataProvider();

        provider.updateMarketYield(
                "BOND001",
                new BigDecimal("0.10")
        );

        assertEquals(
                new BigDecimal("0.10"),
                provider.getMarketYield("BOND001")
        );

        assertTrue(provider.containsMarketData("BOND001"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNegativeMarketYield() {

        MarketDataProvider provider = new MarketDataProvider();

        provider.updateMarketYield(
                "BOND001",
                new BigDecimal("-0.05")
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testMissingMarketYield() {

        MarketDataProvider provider = new MarketDataProvider();

        provider.getMarketYield("BOND999");
    }
}
