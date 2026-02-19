package com.bank.exception;

//This will throw amount invalid when Negative deposit and zero amount

public class InvalidAmountException extends RuntimeException{

    public InvalidAmountException(String message) {
        super(message);
    }
}
