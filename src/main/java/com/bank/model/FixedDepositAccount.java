package com.bank.model;
import com.bank.strategy.FixedDepositInterestStrategy;


//Fixed Deposit Account and have higher interest and usally locked funds
public class FixedDepositAccount extends Account {

    private static final double INTEREST_RATE = 0.065;

    public FixedDepositAccount(String accountNumber,
                               String accountHolder,
                               double balance) {

        super(accountNumber, accountHolder, balance, AccountType.FIXED_DEPOSIT);
        this.interestStrategy = new FixedDepositInterestStrategy();

    }


}