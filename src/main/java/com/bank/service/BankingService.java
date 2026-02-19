package com.bank.service;

import com.bank.builder.AccountBuilder;
import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;
import com.bank.model.AccountType;
import com.bank.util.FileUtil;
import com.bank.util.PerformanceUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Central service layer of Banking System.
 * Implements Singleton Pattern.
 */
public class BankingService {

    private static BankingService instance;

    private final Map<String, Account> accounts = new HashMap<>();

    /**
     * Private constructor (Singleton).
     */
    private BankingService() {
    }

    /**
     * Returns single instance.
     */
    public static BankingService getInstance() {
        if (instance == null) {
            instance = new BankingService();
        }
        return instance;
    }

    /**
     * Clears all accounts (used for testing).
     */
    public void clearAccounts() {
        accounts.clear();
    }

    /**
     * Creates new account using Builder Pattern.
     */
    public void createAccount(String accountNumber,
                              String holderName,
                              double balance,
                              AccountType type) {

        Account account = new AccountBuilder()
                .accountNumber(accountNumber)
                .holderName(holderName)
                .balance(balance)
                .type(type)
                .build();

        accounts.put(accountNumber, account);
    }

    /**
     * Finds account safely using Optional.
     */
    public Optional<Account> findAccount(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }

    /**
     * Transfers money between accounts.
     */
    public void transfer(String fromAccount,
                         String toAccount,
                         double amount) {

        long start = PerformanceUtil.startTimer();

        Account sender = accounts.get(fromAccount);
        Account receiver = accounts.get(toAccount);

        if (sender == null) {
            throw new AccountNotFoundException(
                    "Sender account not found: " + fromAccount);
        }

        if (receiver == null) {
            throw new AccountNotFoundException(
                    "Receiver account not found: " + toAccount);
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        double time = PerformanceUtil.stopTimer(start);

        System.out.println("⚡ Transfer completed in "
                + time + " ms");
    }

    /**
     * Total account count.
     */
    public long getTotalAccountsCount() {
        return accounts.size();
    }

    /**
     * Total bank balance using Streams.
     */
    public double getTotalBankBalance() {
        return accounts.values()
                .stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }

    /**
     * Count accounts by type.
     */
    public long countAccountsByType(AccountType type) {
        return accounts.values()
                .stream()
                .filter(acc -> acc.getAccountType() == type)
                .count();
    }

    /**
     * Returns top accounts.
     */
    public java.util.List<Account> getTopAccounts(int limit) {
        return accounts.values()
                .stream()
                .sorted((a, b) ->
                        Double.compare(b.getBalance(), a.getBalance()))
                .limit(limit)
                .toList();
    }

    /**
     * Saves accounts to file.
     */
    public void saveAllAccounts() {
        FileUtil.saveAccounts(accounts.values());
    }
}
