package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {

    private final ExchangeRate exchangeRate;
    private final Map<ExchangeRateKey, BigDecimal> cachedRates;

    public CurrencyConverter(final ExchangeRate exchangeRateService) {
        if (exchangeRateService == null) {
            throw new IllegalArgumentException("Missing exchange rate service");
        }
        this.exchangeRate = exchangeRateService;
        this.cachedRates = new HashMap<>();
    }

    public BigDecimal convert(BigDecimal amount, Currency from, Currency to) {
        if (from.equals(to)) {
            return amount.setScale(2, RoundingMode.HALF_EVEN);
        }
        if (!amount.abs().equals(amount)) {
            throw new IllegalArgumentException("Negative amounts are not supported");
        }

        var rate = getRate(from, to);

        return amount.multiply(rate).setScale(2, RoundingMode.HALF_EVEN);
    }

    private BigDecimal getRate(Currency from, Currency to) {
        var key = new ExchangeRateKey(from, to);
        if (this.cachedRates.get(key) == null) {
            cachedRates.put(key, exchangeRate.getRate(from, to));
        }
        return cachedRates.get(key);
    }
}
