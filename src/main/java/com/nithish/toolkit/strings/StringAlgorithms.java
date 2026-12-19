package com.nithish.toolkit.strings;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Common string algorithms. Methods operate on Java UTF-16 characters. */
public final class StringAlgorithms {
    private StringAlgorithms() {}

    /** Returns the input reversed; null is rejected. */
    public static String reverse(String value) {
        Objects.requireNonNull(value, "value");
        return new StringBuilder(value).reverse().toString();
    }

    /** Checks a palindrome while ignoring case and non-letter/digit characters. */
    public static boolean isPalindrome(String value) {
        Objects.requireNonNull(value, "value");
        int left = 0, right = value.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(value.charAt(left))) left++;
            while (left < right && !Character.isLetterOrDigit(value.charAt(right))) right--;
            if (Character.toLowerCase(value.charAt(left++)) != Character.toLowerCase(value.charAt(right--))) return false;
        }
        return true;
    }

    /** Counts each character in insertion order. */
    public static Map<Character, Integer> characterFrequency(String value) {
        Objects.requireNonNull(value, "value");
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (char ch : value.toCharArray()) counts.merge(ch, 1, Integer::sum);
        return counts;
    }

    /** Checks whether two strings contain the same characters, ignoring whitespace and case. */
    public static boolean areAnagrams(String first, String second) {
        Objects.requireNonNull(first, "first");
        Objects.requireNonNull(second, "second");
        char[] firstChars = normalized(first).toCharArray();
        char[] secondChars = normalized(second).toCharArray();
        Arrays.sort(firstChars);
        Arrays.sort(secondChars);
        return Arrays.equals(firstChars, secondChars);
    }

    /** Returns the first character that occurs exactly once, or an empty result. */
    public static java.util.Optional<Character> firstNonRepeatingCharacter(String value) {
        Objects.requireNonNull(value, "value");
        Map<Character, Integer> counts = characterFrequency(value);
        return value.chars().mapToObj(c -> (char) c).filter(c -> counts.get(c) == 1).findFirst();
    }

    private static String normalized(String value) {
        return value.replaceAll("\\s+", "").toLowerCase(java.util.Locale.ROOT);
    }
}