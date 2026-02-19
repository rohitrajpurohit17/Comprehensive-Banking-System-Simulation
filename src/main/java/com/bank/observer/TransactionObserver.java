package com.bank.observer;

import com.bank.model.Transaction;

//  Observer interface for transaction events.

public interface TransactionObserver {

    void onTransaction(Transaction transaction);

}
