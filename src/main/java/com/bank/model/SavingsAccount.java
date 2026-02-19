package com.bank.model;
import com.bank.strategy.SavingsInterestStrategy;


//Saving account implements interest rate of 4% per year

public class SavingsAccount extends Account{
    public static final double INTEREST_RATE = 0.04;

    public SavingsAccount(String accountNumber,
                          String accountHolder,
                          double balance) {


        super(accountNumber,accountHolder,balance,AccountType.SAVINGS);
        this.interestStrategy = new SavingsInterestStrategy();
    }



}
