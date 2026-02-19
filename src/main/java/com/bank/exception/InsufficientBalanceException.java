package com.bank.exception;

//Throw This exception when amount of withdrawal exceed the amount of balance

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}
