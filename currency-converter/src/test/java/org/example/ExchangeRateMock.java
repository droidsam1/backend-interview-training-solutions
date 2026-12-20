package org.example;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;

public class ExchangeRateMock implements ExchangeRate {

    private final Map<ExchangeRateKey, BigDecimal> currencyExchangeRates;

    private final Map<ExchangeRateKey, Integer> callsCounter;

    public ExchangeRateMock(Map<ExchangeRateKey, BigDecimal> currencyExchangeRates) {
        this.currencyExchangeRates = currencyExchangeRates;
        callsCounter = new HashMap<>();
    }


    @Override
    public BigDecimal getRate(Currency from, Currency to) {
        if (from.equals(to)) {
            return BigDecimal.ONE;
        }

        var key = new ExchangeRateKey(from, to);
        var rate = currencyExchangeRates.get(key);
        if (rate == null) {
            throw new UnsupportedOperationException("Rate from " + from.getDisplayName() + " to " + to.getDisplayName() + " not supported");
        }
        countCall(key);
        return rate;
    }

    private void countCall(ExchangeRateKey key) {
        var counter = callsCounter.getOrDefault(key, 0) + 1;
        callsCounter.put(key, counter);
    }

    public int getCallsTo(ExchangeRateKey key) {
        return callsCounter.getOrDefault(key, 0);
    }
}
