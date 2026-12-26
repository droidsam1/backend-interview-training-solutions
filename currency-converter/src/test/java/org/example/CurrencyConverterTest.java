package org.example;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CurrencyConverterTest {

    private final ExchangeRateMock exchangeRateService = buildExchangeRateMock();
    private final CurrencyConverter currencyConverter = new CurrencyConverter(exchangeRateService);

    @Test
    void theExchangeRateIsSuppliedAsDependency() {
        assertThrows(IllegalArgumentException.class, () -> new CurrencyConverter(null));
        assertDoesNotThrow(() -> new CurrencyConverter(exchangeRateService));
    }

    @Test
    void convertSupportsMoreThanTwoDecimals() {
        var amount = new BigDecimal("1.113");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("EUR");

        var convertedAmount = currencyConverter.convert(amount, from, to);

        assertTrue(amount.scale() >= 2);
        assertEquals(2, convertedAmount.scale());
    }

    @Test
    void aRateExpressHowManyCorrespondsToTheOriginalCurrency() {
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("USD");

        var rate = exchangeRateService.getRate(from, to);

        assertEquals(new BigDecimal("1.125"), rate);
    }

    @Test
    void rejectNegativeAMounts() {
        var amount = new BigDecimal("-1");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("EUR");

        assertThrows(IllegalArgumentException.class, () -> currencyConverter.convert(amount, from, to));
        assertThrows(IllegalArgumentException.class, () -> currencyConverter.convert(amount, from, Currency.getInstance("USD")));
    }

    @Test
    void zeroIsSupported() {
        var amount = new BigDecimal("0");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("USD");

        var convertedAmount = currencyConverter.convert(amount, from, to);

        assertEquals(new BigDecimal("0.00"), convertedAmount);
    }

    @Test
    void returnExactlyTwoDecimalPlaces() {
        var amount = new BigDecimal("1.222");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("USD");

        var convertedAmount = currencyConverter.convert(amount, from, to);

        assertEquals(2, convertedAmount.scale());
    }

    @Test
    void requestRateOnceForTheSameCurrency() {
        var amount = new BigDecimal("1");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("USD");

        var convertedAmount = currencyConverter.convert(amount, from, to);

        assertEquals(1, exchangeRateService.getCallsTo(new ExchangeRateKey(from, to)));
        assertEquals(new BigDecimal("1.12"), convertedAmount);
    }


    @Test
    void sameCurrencyConversionDoesNotCallProvider() {
        var amount = new BigDecimal("1");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("EUR");

        var convertedAmount = currencyConverter.convert(amount, from, to);

        assertEquals(0, exchangeRateService.getCallsTo(new ExchangeRateKey(from, to)));
        assertEquals(new BigDecimal("1.00"), convertedAmount);
    }

    @Test
    void aProviderExceptionIsPropagated() {
        var amount = new BigDecimal("1");
        var from = Currency.getInstance("EUR");
        var to = Currency.getInstance("JPY");

        assertThrows(UnsupportedOperationException.class, () -> currencyConverter.convert(amount, from, to));

        assertEquals(0, exchangeRateService.getCallsTo(new ExchangeRateKey(from, to)));
    }


    private ExchangeRateMock buildExchangeRateMock() {
        Map<ExchangeRateKey, BigDecimal> rates = new HashMap<>();
        rates.put(new ExchangeRateKey(Currency.getInstance("EUR"), Currency.getInstance("USD")), new BigDecimal("1.125"));
        return new ExchangeRateMock(rates);
    }

}