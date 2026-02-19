package com.bank.strategy;

//  Savings account interest calculation.

public class SavingsInterestStrategy implements InterestStrategy {

    private static final double RATE = 0.04;

    @Override
    public double calculate(double balance) {
        return balance * RATE;
    }
}
