package org.example;

import java.util.Comparator;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;

public class BankAccount {

    private Money balance;

    private final Lock lock = new ReentrantLock();

    public BankAccount(Money balance) {
        validatePositive(balance.cents());
        this.balance = balance;
    }

    public BankAccount withDraw(int amount) {
        lock.lock();
        validatePositive(amount);
        var result = balance.subtract(amount);
        if (result.isNegative()) {
            throw new IllegalArgumentException("Overdraft is not allowed");
        }
        this.balance = result;
        lock.unlock();
        return this;
    }

    public BankAccount deposit(int amount) {
        lock.lock();
        validatePositive(amount);
        this.balance = this.balance.sum(amount);
        lock.unlock();
        return this;
    }


    public Money balance() {
        return new Money(balance.cents());
    }

    public void transfer(int amount, BankAccount destinatary) {

        var locks = Stream.of(this.lock, destinatary.lock).sorted(Comparator.comparingInt(Object::hashCode)).toList();
        try {
            locks.getFirst().lock();
            locks.getLast().lock();
            validatePositive(amount);
            validateEnoughFunds(amount);
            destinatary.deposit(amount);
            this.withDraw(amount);

        } catch (Exception exception) {
            //log the exception
            //leave intact each account by reverting any executed operation, we should implement a ledger to keep track of operations
            throw exception;
        } finally {
            locks.getLast().unlock();
            locks.getFirst().unlock();
        }

    }

    private static void validatePositive(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }
    }

    private void validateEnoughFunds(int amount) {
        if (balance.subtract(amount).isNegative()) {
            throw new IllegalArgumentException("Not enough balance");
        }
    }
}
