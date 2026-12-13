package org.example;

public record Money(Integer cents) {
    private static final Integer ZERO = 0;

    public boolean isNegative() {
        return cents < ZERO;
    }

    public Money subtract(int amount) {
        return new Money(Integer.sum(cents, -amount));
    }

    public Money sum(int amount) {
        return new Money(Integer.sum(cents, amount));
    }
}
