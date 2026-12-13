package org.example;

public class BankAccount {

    private Money balance;

    public BankAccount(Money balance) {
        assertPositive(balance);
        this.balance = balance;
    }

    private void assertPositive(Money balance) {
        if (balance.isNegative()) {
            throw new IllegalArgumentException("Opening Balance should be positive");
        }
    }

    public BankAccount withDraw(int amount) {
        validatePositive(amount);
        var result = balance.subtract(amount);
        if (result.isNegative()) {
            throw new IllegalArgumentException("Overdraft is not allowed");
        }
        this.balance = result;
        return this;
    }

    public BankAccount deposit(int amount) {
        validatePositive(amount);
        this.balance = this.balance.sum(amount);
        return this;
    }

    private static void validatePositive(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }
    }

    public Money balance() {
        return new Money(balance.cents());
    }

    public void transfer(int amount, BankAccount destinatary) {
        validatePositive(amount);
        validateEnoughFunds(amount);
        destinatary.deposit(amount);
        this.withDraw(amount);
    }

    private void validateEnoughFunds(int amount) {
        if (balance.subtract(amount).isNegative()) {
            throw new IllegalArgumentException("Not enough balance");
        }
    }
}
