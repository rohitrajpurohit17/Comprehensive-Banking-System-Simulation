package com.bank.exception;

//Thrown when requested account does not exist in the system.

public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
