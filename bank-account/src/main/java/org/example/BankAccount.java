package org.example;

import java.util.Comparator;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;

public class BankAccount {

    private final UUID id = UUID.randomUUID();

    private Money balance;

    private final Lock lock = new ReentrantLock();

    public BankAccount(Money balance) {
        validatePositive(balance);
        this.balance = balance;
    }

    public BankAccount withDraw(int amount) {
        return this.withDraw(amount, () -> {
        });
    }


    public BankAccount withDraw(int amount, Runnable runnable) {
        lock.lock();
        var originalBalance = this.balance();
        try {
            validateGreaterThanZero(new Money(amount));
            var result = balance.subtract(amount);
            if (result.isNegative()) {
                throw new IllegalArgumentException("Overdraft is not allowed");
            }
            this.balance = result;
            runnable.run();
        } catch (Exception ex) {
            //log exception
            this.balance = originalBalance;
            throw ex;
        } finally {
            lock.unlock();
        }
        return this;
    }


    public BankAccount deposit(int amount) {
        return this.deposit(amount, () -> {
        });
    }

    BankAccount deposit(int amount, Runnable runnable) {
        lock.lock();
        var originalBalance = this.balance();
        try {
            validateGreaterThanZero(new Money(amount));
            this.balance = this.balance.sum(amount);
            runnable.run();
        } catch (Exception ex) {
            //log exception
            this.balance = originalBalance;
            throw ex;
        } finally {
            lock.unlock();
        }
        return this;
    }


    public Money balance() {
        lock.lock();
        try {
            return new Money(balance.cents());
        } finally {
            lock.unlock();
        }
    }

    public void transfer(int amount, BankAccount recipient) {

        var locks = Stream.of(this, recipient).sorted(Comparator.comparing(o -> o.id)).toList();
        locks.getFirst().lock.lock();
        locks.getLast().lock.lock();
        var recipientOriginalBalance = recipient.balance;
        var senderOriginalBalance = this.balance;

        try {
            validateGreaterThanZero(new Money(amount));
            validateEnoughFunds(amount);

            recipient.deposit(amount);
            this.withDraw(amount);
        } catch (Exception exception) {
            //log the exception
            this.balance = senderOriginalBalance;
            recipient.balance = recipientOriginalBalance;
            throw exception;
        } finally {
            locks.getLast().lock.unlock();
            locks.getFirst().lock.unlock();
        }
    }

    private static void validateGreaterThanZero(Money amount) {
        if (amount.isNegative() || amount.isZero()) {
            throw new IllegalArgumentException("Amount should be positive");
        }
    }

    private static void validatePositive(Money amount) {
        if (amount.isNegative()) {
            throw new IllegalArgumentException("Amount should be positive");
        }
    }

    private void validateEnoughFunds(int amount) {
        if (balance.subtract(amount).isNegative()) {
            throw new IllegalArgumentException("Not enough balance");
        }
    }


}
