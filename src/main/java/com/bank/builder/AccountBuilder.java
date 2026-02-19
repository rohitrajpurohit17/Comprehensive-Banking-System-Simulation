package com.bank.builder;

import com.bank.factory.AccountFactory;
import com.bank.model.Account;
import com.bank.model.AccountType;

//    Builder Pattern for creating Account objects.

//  Helps avoid long constructors and improves readability.

public class AccountBuilder {

    private String accountNumber;
    private String holderName;
    private double balance;
    private AccountType type;

    public AccountBuilder accountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
        return this;
    }

    public AccountBuilder holderName(String holderName) {
        this.holderName = holderName;
        return this;
    }

    public AccountBuilder balance(double balance) {
        this.balance = balance;
        return this;
    }

    public AccountBuilder type(AccountType type) {
        this.type = type;
        return this;
    }

//    Builds the final Account using Factory Pattern.

    public Account build() {

        return AccountFactory.createAccount(
                accountNumber,
                holderName,
                balance,
                type
        );
    }
}
