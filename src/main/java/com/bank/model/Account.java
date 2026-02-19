package com.bank.model;

import com.bank.observer.TransactionObserver;
import com.bank.strategy.InterestStrategy;
import com.bank.exception.InvalidAmountException;
import com.bank.exception.InsufficientBalanceException;
import java.util.ArrayList;
import java.util.List;
import com.bank.util.LoggerUtil;
import java.util.logging.Logger;



/**
 * Abstract base class representing a bank account.
 *
 * Implements:
 * - Observer Pattern
 * - Strategy Pattern (interest calculation)
 */

public  abstract class Account {
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;
    protected AccountType accountType;
    protected InterestStrategy interestStrategy;

    private static final Logger logger =
            LoggerUtil.getLogger();


    private final java.util.List<TransactionObserver> observers
            = new java.util.ArrayList<>();


//     Registers transaction observer.

    public void addObserver(TransactionObserver observer) {
        observers.add(observer);
    }

//    Notifies all observers about transaction.
    private void notifyObservers(Transaction transaction) {

        for (TransactionObserver observer : observers) {
            observer.onTransaction(transaction);
        }
    }




    protected List<Transaction> transactions = new ArrayList<>();


//    Constructor for the Account.

    public Account(String accountNumber,
                   String accountHolder,
                   double balance,
                   AccountType accountType) {
         this.accountNumber = accountNumber;
         this.accountHolder = accountHolder;
         this.balance = balance;
         this.accountType = accountType;
    }

//    initialize list
//    this.transactions = new ArrayList<>();


    //    Deposite money in account
    public void deposit(double amount) {

        if(amount <= 0){
            throw new InvalidAmountException("Deposit amount must be greater than Zero");
        }
        balance += amount;
        Transaction transaction =
                new Transaction(amount, "DEPOSIT");

        transactions.add(transaction);
        notifyObservers(transaction);

        logger.info("Deposit: " + amount +
                " | Account: " + accountNumber);


    }

//    Withdraw the money from the account
    public void withdraw(double amount) {
        if(amount <= 0){
            throw new InvalidAmountException("Withdraw amount must be greater than Zero");
        }

        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance");
        }
        balance -= amount;
        Transaction transaction =
                new Transaction(amount, "WITHDRAW");

        transactions.add(transaction);
        notifyObservers(transaction);

        logger.info("Withdraw: " + amount +
                " | Account: " + accountNumber);


    }

//    Each account type will implement its own interest calculation
//    Calculates interest using strategy pattern.
    public double calculateInterest() {
        return interestStrategy.calculate(balance);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public AccountType getAccountType() { return accountType; }


}
