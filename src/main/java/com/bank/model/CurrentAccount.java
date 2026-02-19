package com.bank.model;
import com.bank.strategy.CurrentInterestStrategy;


//Current account implementation it use genrally for business with low interest
public class CurrentAccount extends Account {

    private static final double INTEREST_RATE = 0.005;

    public CurrentAccount(String accountNumber,
                          String accountHolder,
                          double balance) {

        super(accountNumber, accountHolder, balance, AccountType.CURRENT);
        this.interestStrategy = new CurrentInterestStrategy();

    }


}
