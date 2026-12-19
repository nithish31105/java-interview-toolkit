package com.nithish.toolkit.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalInt;

/** Common array algorithms with explicit input validation. */
public final class ArrayAlgorithms {
    private ArrayAlgorithms() {}

    /** Returns the second-largest distinct value, if one exists. */
    public static OptionalInt secondLargestDistinct(int[] values) {
        if (values == null) throw new NullPointerException("values");
        long largest = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int value : values) {
            if (value > largest) { second = largest; largest = value; }
            else if (value < largest && value > second) second = value;
        }
        return second == Long.MIN_VALUE ? OptionalInt.empty() : OptionalInt.of((int) second);
    }

    /** Moves zeroes to the end in-place while preserving non-zero order. */
    public static void moveZeroes(int[] values) {
        if (values == null) throw new NullPointerException("values");
        int write = 0;
        for (int value : values) if (value != 0) values[write++] = value;
        Arrays.fill(values, write, values.length, 0);
    }

    /** Returns indices of a pair summing to target, or an empty array. */
    public static int[] twoSum(int[] values, int target) {
        if (values == null) throw new NullPointerException("values");
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            long complement = (long) target - values[i];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE && seen.containsKey((int) complement))
                return new int[]{seen.get((int) complement), i};
            seen.put(values[i], i);
        }
        return new int[0];
    }

    /** Kadane's algorithm; rejects an empty array. */
    public static int maximumSubarraySum(int[] values) {
        if (values == null) throw new NullPointerException("values");
        if (values.length == 0) throw new IllegalArgumentException("values must not be empty");
        int best = values[0], current = values[0];
        for (int i = 1; i < values.length; i++) {
            current = Math.max(values[i], current + values[i]);
            best = Math.max(best, current);
        }
        return best;
    }
}