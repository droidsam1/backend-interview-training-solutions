package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void shouldOpeningBalanceBeNonNegative(){
        var openingBalance = new Money(100);
        assertDoesNotThrow(()-> new Account(openingBalance));
    }

}