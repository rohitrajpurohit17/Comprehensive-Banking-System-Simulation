package com.bank.util;

/**
 * Utility class for monitoring performance.
 */
public class PerformanceUtil {

    /**
     * Returns currently used memory in MB.
     */
    public static long getUsedMemoryMB() {

        Runtime runtime = Runtime.getRuntime();

        long memory =
                (runtime.totalMemory() - runtime.freeMemory());

        return memory / (1024 * 1024);
    }

    /**
     * Measures execution time in milliseconds.
     */
    public static long startTimer() {
        return System.nanoTime();
    }

    public static double stopTimer(long start) {

        long end = System.nanoTime();

        return (end - start) / 1_000_000.0;
    }
}
