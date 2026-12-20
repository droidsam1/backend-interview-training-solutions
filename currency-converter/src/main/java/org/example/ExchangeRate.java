package org.example;

import java.math.BigDecimal;
import java.util.Currency;

public interface ExchangeRate {
    BigDecimal getRate(Currency from, Currency to);
}
