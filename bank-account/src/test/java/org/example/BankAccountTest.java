package org.example;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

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
    void shouldDepositTransferAndWithdrawBeGreaterThanZero() {
        var openingBalance = new Money(1000);
        var account = new BankAccount(openingBalance);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.withDraw(0));
        assertThrows(IllegalArgumentException.class, () -> account.transfer(0, new BankAccount(new Money(0))));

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

        var submittedTasks = new ArrayList<>();
        for (int i = 0; i < 500; i++) {
            submittedTasks.add(CompletableFuture.runAsync((() -> jane.transfer(1, john))));
            submittedTasks.add(CompletableFuture.runAsync((() -> john.transfer(1, jane))));
        }
        assertDoesNotThrow(() -> CompletableFuture.allOf(submittedTasks.toArray(CompletableFuture[]::new)).get(3, TimeUnit.SECONDS));

        assertEquals(new Money(1000), jane.balance());
        assertEquals(new Money(1000), john.balance());
    }

    @Test
    void shouldFailedTransactionLeaveIntactTheBalanceAnReleaseLock() {
        var openingBalance = new Money(100);
        var account = new BankAccount(openingBalance);

        assertThrows(IllegalArgumentException.class, () -> account.withDraw(101));
        assertDoesNotThrow(() -> CompletableFuture.runAsync((() -> account.deposit(500))).get(3, TimeUnit.SECONDS));

        assertEquals(new Money(600), account.balance());
    }

    @Test
    void shouldNotEnoughFundsTransferLeaveIntactBothAccounts() {
        var originalAmount = new Money(100);
        var john = new BankAccount(originalAmount);
        var jane = new BankAccount(originalAmount);

        assertThrows(IllegalArgumentException.class, () -> john.transfer(1000, jane));
        assertThrows(IllegalArgumentException.class, () -> john.transfer(101, jane));

        assertEquals(john.balance(), originalAmount);
        assertEquals(jane.balance(), originalAmount);
        assertEquals(john.balance(), jane.balance());

        assertDoesNotThrow(() -> CompletableFuture.runAsync((() -> john.transfer(5, jane))).get(3, TimeUnit.SECONDS));

        assertEquals(john.balance(), new Money(95));
        assertEquals(jane.balance(), new Money(105));
    }

}