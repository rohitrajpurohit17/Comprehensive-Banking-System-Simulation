package com.bank.strategy;


//  Current account interest calculation.

public class CurrentInterestStrategy implements InterestStrategy {

    private static final double RATE = 0.005;

    @Override
    public double calculate(double balance) {
        return balance * RATE;
    }
}
