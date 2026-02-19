package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.model.AccountType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankingServiceTest {

    private BankingService bank;

    @BeforeEach
    void setup() {
        bank = BankingService.getInstance();
        bank.clearAccounts();
    }

    @Test
    void transferShouldMoveMoneyBetweenAccounts() {

        bank.createAccount("A1","Rohit",10000, AccountType.SAVINGS);
        bank.createAccount("A2","Amit",5000, AccountType.CURRENT);

        bank.transfer("A1","A2",2000);

        double balanceA1 =
                bank.findAccount("A1").get().getBalance();

        double balanceA2 =
                bank.findAccount("A2").get().getBalance();

        assertEquals(8000, balanceA1);
        assertEquals(7000, balanceA2);
    }

    @Test
    void transferShouldThrowIfAccountNotFound() {

        bank.createAccount("A1","Rohit",10000, AccountType.SAVINGS);

        assertThrows(AccountNotFoundException.class, () ->
                bank.transfer("A1","A9",1000)
        );
    }
}
