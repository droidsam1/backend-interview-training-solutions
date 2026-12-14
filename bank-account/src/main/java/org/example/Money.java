package org.example;

import java.math.BigInteger;

public record Money(BigInteger cents) {

    public Money(int cents) {
        this(BigInteger.valueOf(cents));
    }

    public boolean isNegative() {
        return BigInteger.ZERO.compareTo(cents) > 0;
    }

    public Money subtract(int amount) {
        return new Money(cents.subtract(BigInteger.valueOf(amount)));
    }

    public Money sum(int amount) {
        return new Money(cents.add(BigInteger.valueOf(amount)));
    }

    public boolean isZero() {
        return BigInteger.ZERO.compareTo(cents) == 0;
    }
}
