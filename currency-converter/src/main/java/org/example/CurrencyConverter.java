package org.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;

public class CurrencyConverter {

    private final ExchangeRate exchangeRate;

    public CurrencyConverter(final ExchangeRate exchangeRateService) {
        if (exchangeRateService == null) {
            throw new IllegalArgumentException("Missing exchange rate service");
        }
        this.exchangeRate = exchangeRateService;
    }


    // Time complexity = O(1) (excluding the latency of the provider) because the conversion is mostly a call to a provider (and in the mock provider is a search in a hashmap)
    // Space complexity = O(1) assuming bounded amounts, because we basically only need a place to store the result

    public BigDecimal convert(BigDecimal amount, Currency from, Currency to) {
        if (amount.signum() == -1) {
            throw new IllegalArgumentException("Negative amounts are not supported");
        }

        if (from.equals(to)) {
            return amount.setScale(2, RoundingMode.HALF_EVEN);
        }

        var rate = exchangeRate.getRate(from, to);

        return amount.multiply(rate).setScale(2, RoundingMode.HALF_EVEN);
    }
}
