# CurrencyConverter

**Timebox:** 60 min. 


## Candidate brief
Convert a nonnegative amount using a positive rate from a provider. Return scale 2 HALF_EVEN for this exercise. Same currency must not call provider. Reject negative amounts with IllegalArgumentException.

## First increment — clarified contract

Build an in-memory Java component that converts an amount from one currency to another. The exchange rate is supplied by a dependency that you can replace in tests. No real exchange-rate service is needed.

- Use `BigDecimal` for amounts, rates and results. An input amount may have more than two decimal places.
- A rate from EUR to USD expresses how many USD correspond to one EUR. For example, a rate of `1.125` converts EUR `10` to USD `11.25`.
- Reject a negative amount with `IllegalArgumentException`, including when the currencies are identical. Zero is valid.
- Return every successful result with exactly two decimal places, using `RoundingMode.HALF_EVEN`. Round the conversion result; do not round the input amount or the rate first.
- When source and target currencies are identical, return the amount rounded to two decimal places without calling the provider.
- Otherwise request the rate once, with the source and target in that order. This also applies to a zero amount in this first increment.
- Explicit training assumptions: constructor dependency, amount, currency strings and returned rates are non-null. Currency codes are valid, uppercase identifiers; compare them by value. The provider returns a strictly positive rate for every requested pair. Validation outside these assumptions is not part of this increment.
- If the provider throws a runtime exception, let it propagate. No fallback or retry is required in this increment.

The two-decimal policy is a rule of this exercise, not a claim that every real currency uses two decimal places.