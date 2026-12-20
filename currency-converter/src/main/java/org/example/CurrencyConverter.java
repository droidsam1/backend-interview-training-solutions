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

    public BigDecimal convert(BigDecimal amount, Currency from, Currency to) {
        if (from.equals(to)) {
            return amount.setScale(2, RoundingMode.HALF_EVEN);
        }
        if (!amount.abs().equals(amount)) {
            throw new IllegalArgumentException("Negative amounts are not supported");
        }

        var rate = exchangeRate.getRate(from, to);

        return amount.multiply(rate).setScale(2, RoundingMode.HALF_EVEN);
    }
}
