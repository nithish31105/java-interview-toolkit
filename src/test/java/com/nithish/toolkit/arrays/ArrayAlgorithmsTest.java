package com.nithish.toolkit.arrays;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrayAlgorithmsTest {
    @Test void secondLargest() {
        assertEquals(4, ArrayAlgorithms.secondLargestDistinct(new int[]{5, 5, 4, 2}).orElseThrow());
        assertTrue(ArrayAlgorithms.secondLargestDistinct(new int[]{7, 7}).isEmpty());
    }
    @Test void moveZeroesAndTwoSum() {
        int[] values = {0, 1, 0, 3, 12};
        ArrayAlgorithms.moveZeroes(values);
        assertArrayEquals(new int[]{1, 3, 12, 0, 0}, values);
        assertArrayEquals(new int[]{0, 1}, ArrayAlgorithms.twoSum(new int[]{2, 7, 11}, 9));
    }
    @Test void maxSubarray() {
        assertEquals(6, ArrayAlgorithms.maximumSubarraySum(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        assertEquals(-2, ArrayAlgorithms.maximumSubarraySum(new int[]{-2, -3}));
    }
}