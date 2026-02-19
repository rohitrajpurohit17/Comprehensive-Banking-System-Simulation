package com.bank.observer;

import com.bank.model.Transaction;

//  Simple observer that prints transaction notifications.

public class ConsoleTransactionObserver implements TransactionObserver {

    @Override
    public void onTransaction(Transaction transaction) {

        System.out.println(
                "🔔 Transaction Alert -> "
                        + transaction.getType()
                        + " | Amount: "
                        + transaction.getAmount()
                        + " | Time: "
                        + transaction.getTimestamp()
        );
    }
}
