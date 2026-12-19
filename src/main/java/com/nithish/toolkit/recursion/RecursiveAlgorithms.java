package com.nithish.toolkit.recursion;

/** Introductory recursive algorithms with safe input bounds. */
public final class RecursiveAlgorithms {
    private RecursiveAlgorithms() {}

    public static long factorial(int n) {
        if (n < 0 || n > 20) throw new IllegalArgumentException("n must be between 0 and 20");
        return n <= 1 ? 1 : n * factorial(n - 1);
    }

    public static long fibonacci(int n) {
        if (n < 0 || n > 92) throw new IllegalArgumentException("n must be between 0 and 92");
        if (n < 2) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }
}