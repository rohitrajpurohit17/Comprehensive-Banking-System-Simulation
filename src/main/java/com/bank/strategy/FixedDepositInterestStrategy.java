package com.bank.strategy;

//  Fixed Deposit interest calculation.

public class FixedDepositInterestStrategy implements InterestStrategy {

    private static final double RATE = 0.065;

    @Override
    public double calculate(double balance) {
        return balance * RATE;
    }
}
