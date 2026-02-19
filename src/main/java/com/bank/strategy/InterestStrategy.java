package com.bank.strategy;


//  Strategy interface for interest calculation.

//  Different account types implement different strategies.

public interface InterestStrategy {

    double calculate(double balance);

}
