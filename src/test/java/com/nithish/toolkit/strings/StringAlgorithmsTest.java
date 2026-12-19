package com.nithish.toolkit.strings;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringAlgorithmsTest {
    @Test void reverseAndPalindrome() {
        assertEquals("cba", StringAlgorithms.reverse("abc"));
        assertTrue(StringAlgorithms.isPalindrome("A man, a plan, a canal: Panama"));
        assertFalse(StringAlgorithms.isPalindrome("hello"));
    }
    @Test void frequenciesAndAnagrams() {
        assertEquals(2, StringAlgorithms.characterFrequency("hello").get('l'));
        assertTrue(StringAlgorithms.areAnagrams("Dormitory", "Dirty room"));
        assertFalse(StringAlgorithms.areAnagrams("abc", "abd"));
    }
    @Test void firstUnique() {
        assertEquals('w', StringAlgorithms.firstNonRepeatingCharacter("swiss").orElseThrow());
        assertTrue(StringAlgorithms.firstNonRepeatingCharacter("aabb").isEmpty());
    }
}