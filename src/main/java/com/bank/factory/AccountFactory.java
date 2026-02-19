package com.bank.factory;

import com.bank.model.*;


//  Factory class responsible for creating account objects.

//  Implements Factory Design Pattern.

public class AccountFactory {


//  Creates account based on account type.

    public static Account createAccount(String accountNumber,
                                        String holderName,
                                        double balance,
                                        AccountType type) {

        return switch (type) {

            case SAVINGS ->
                    new SavingsAccount(accountNumber, holderName, balance);

            case CURRENT ->
                    new CurrentAccount(accountNumber, holderName, balance);

            case FIXED_DEPOSIT ->
                    new FixedDepositAccount(accountNumber, holderName, balance);
        };
    }
}
