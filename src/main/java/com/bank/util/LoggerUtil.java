package com.bank.util;

import java.io.IOException;
import java.util.logging.*;

//    Utility class for application logging.

public class LoggerUtil {

    private static final Logger LOGGER =
            Logger.getLogger("BankingLogger");

    static {

        try {

            FileHandler fileHandler =
                    new FileHandler("logs/banking.log", true);

            fileHandler.setFormatter(new SimpleFormatter());

            LOGGER.addHandler(fileHandler);

            LOGGER.setUseParentHandlers(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Logger getLogger() {
        return LOGGER;
    }
}
