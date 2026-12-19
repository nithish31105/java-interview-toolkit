package com.nithish.toolkit.searching;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SearchAlgorithmsTest {
    @Test void binarySearch() {
        assertEquals(2, SearchAlgorithms.binarySearch(new int[]{1, 3, 5, 7}, 5));
        assertEquals(-1, SearchAlgorithms.binarySearch(new int[]{1, 3, 5}, 4));
    }
    @Test void mergeSort() {
        int[] input = {5, 1, 4, 2, 8};
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, SearchAlgorithms.mergeSort(input));
        assertArrayEquals(new int[]{5, 1, 4, 2, 8}, input);
    }
}