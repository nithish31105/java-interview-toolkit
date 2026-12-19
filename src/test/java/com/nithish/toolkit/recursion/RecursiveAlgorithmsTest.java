package com.nithish.toolkit.recursion;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecursiveAlgorithmsTest {
    @Test void factorialAndFibonacci() {
        assertEquals(120, RecursiveAlgorithms.factorial(5));
        assertEquals(1, RecursiveAlgorithms.factorial(0));
        assertEquals(55, RecursiveAlgorithms.fibonacci(10));
    }
    @Test void invalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> RecursiveAlgorithms.factorial(-1));
        assertThrows(IllegalArgumentException.class, () -> RecursiveAlgorithms.fibonacci(-1));
    }
}