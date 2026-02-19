package com.bank.model;

import java.time.LocalDateTime;

public class Transaction {

    private final double amount;
    private final String type;
    private LocalDateTime timestamp;


//    Constructor to craete a transaction, amount for the transaction amount and TYPE for transaction (DEPOSIT, WITHDRAW, Transfer)

    public Transaction(double amount, String type) {
        this.amount = amount;
        this.type = type;
        this.timestamp = LocalDateTime.now();
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

}
