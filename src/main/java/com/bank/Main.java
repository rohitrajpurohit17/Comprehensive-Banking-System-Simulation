package com.bank;

import com.bank.model.AccountType;
import com.bank.service.BankingService;
import com.bank.util.PerformanceUtil;


public class Main {

    public static void main(String[] args) {

        BankingService bank =
                BankingService.getInstance();


        bank.createAccount("A1","Rohit",120000,AccountType.SAVINGS);
        bank.createAccount("A2","Amit",50000,AccountType.CURRENT);
        bank.createAccount("A3","Priya",200000,AccountType.FIXED_DEPOSIT);
        bank.createAccount("A4","Raj",150000,AccountType.SAVINGS);

        System.out.println("🏦 JAVA BANKING SYSTEM SIMULATION");
        System.out.println("==================================");

        System.out.println("\n📊 SYSTEM OVERVIEW:");
        System.out.println("Total Accounts: "
                + bank.getTotalAccountsCount());

        System.out.println("Total Balance: ₹"
                + bank.getTotalBankBalance());

        System.out.println("\n👥 ACCOUNT TYPES:");
        System.out.println("Savings: "
                + bank.countAccountsByType(AccountType.SAVINGS));

        System.out.println("Current: "
                + bank.countAccountsByType(AccountType.CURRENT));

        System.out.println("Fixed Deposit: "
                + bank.countAccountsByType(AccountType.FIXED_DEPOSIT));

        System.out.println("\n💰 TOP HIGH VALUE ACCOUNTS:");

        bank.getTopAccounts(3)
                .forEach(acc ->
                        System.out.println(
                                acc.getAccountNumber()
                                        + " → ₹" + acc.getBalance()
                        ));

        System.out.println("\n⚡ PERFORMANCE METRICS:");
        System.out.println("Memory Usage: "
                + PerformanceUtil.getUsedMemoryMB() + " MB");

    }
}
