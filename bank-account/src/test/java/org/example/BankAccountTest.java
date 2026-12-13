package org.example;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    void shouldOpeningBalanceBeNonNegative() {
        var openingBalance = new Money(100);
        assertDoesNotThrow(() -> new BankAccount(openingBalance));
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(new Money(-1)));
    }

    @Test
    void shouldAllowToWithdrawMoney() {
        var openingBalance = new Money(100);
        var account = new BankAccount(openingBalance);
        assertEquals(new Money(50), account.withDraw(50).balance());
    }

    @Test
    void shouldWithdrawBePositiveAmount() {
        var openingBalance = new Money(1000);
        var account = new BankAccount(openingBalance);
        assertThrows(IllegalArgumentException.class, () -> account.withDraw(-100));
        assertThrows(IllegalArgumentException.class, () -> account.transfer(-1001, new BankAccount(new Money(0))));
    }

    @Test
    void shouldRejectOverdraft() {
        var openingBalance = new Money(100);
        var account = new BankAccount(openingBalance);
        assertThrows(IllegalArgumentException.class, () -> account.withDraw(101));
    }

    @Test
    void shouldAllowToDepositMoney() {
        var openingBalance = new Money(100);
        var account = new BankAccount(openingBalance);
        assertEquals(new Money(150), account.deposit(50).balance());
    }

    @Test
    void shouldDepositBePositive() {
        var openingBalance = new Money(1000);
        var account = new BankAccount(openingBalance);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
    }

    @Test
    void shouldTransfer() {
        var john = new BankAccount(new Money(1000));
        var jane = new BankAccount(new Money(1000));

        jane.transfer(500, john);

        assertEquals(new Money(500), jane.balance());
        assertEquals(new Money(1500), john.balance());
    }

    @RepeatedTest(100)
    void shouldTransferBeTransactional() {
        var john = new BankAccount(new Money(1000));
        var jane = new BankAccount(new Money(1000));


        try (var executor = Executors.newCachedThreadPool()) {
            for (int i = 0; i < 500; i++) {
                executor.submit(() -> jane.transfer(1, john));
                executor.submit(() -> john.transfer(1, jane));
            }
        }
        Thread.yield();

        assertEquals(new Money(1000), jane.balance());
        assertEquals(new Money(1000), john.balance());
    }

}