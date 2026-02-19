package com.bank.util;

import com.bank.model.Account;

import java.io.*;
import java.util.Collection;


//  Utility class for saving account data to file.

public class FileUtil {

    private static final String FILE_PATH =
            "data/accounts.txt";


//      Saves all accounts to file.

    public static void saveAccounts(Collection<Account> accounts) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_PATH))) {

            for (Account acc : accounts) {

                writer.write(
                        acc.getAccountNumber() + "," +
                                acc.getAccountType() + "," +
                                acc.getBalance()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
