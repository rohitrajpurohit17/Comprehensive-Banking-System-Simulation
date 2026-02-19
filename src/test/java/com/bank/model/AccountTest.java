package com.bank.model;

import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    void depositShouldIncreaseBalance() {

        SavingsAccount account =
                new SavingsAccount("ACC1","Rohit",1000);

        account.deposit(500);

        assertEquals(1500, account.getBalance());
    }

    @Test
    void depositNegativeShouldThrowException() {

        SavingsAccount account =
                new SavingsAccount("ACC1","Rohit",1000);

        assertThrows(InvalidAmountException.class,
                () -> account.deposit(-100));
    }

    @Test
    void withdrawMoreThanBalanceShouldThrowException() {

        SavingsAccount account =
                new SavingsAccount("ACC1","Rohit",1000);

        assertThrows(InsufficientBalanceException.class,
                () -> account.withdraw(2000));
    }

    @Test
    void withdrawShouldDecreaseBalance() {

        SavingsAccount account =
                new SavingsAccount("ACC1","Rohit",1000);

        account.withdraw(300);

        assertEquals(700, account.getBalance());
    }
}
