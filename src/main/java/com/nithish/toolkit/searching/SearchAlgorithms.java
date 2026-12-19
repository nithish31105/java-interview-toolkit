package com.nithish.toolkit.searching;

/** Searching and sorting algorithms. */
public final class SearchAlgorithms {
    private SearchAlgorithms() {}

    /** Binary search on a sorted array. Returns -1 when the target is absent. */
    public static int binarySearch(int[] sorted, int target) {
        if (sorted == null) throw new NullPointerException("sorted");
        int low = 0, high = sorted.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) return mid;
            if (sorted[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    /** Returns a sorted copy using merge sort; the input is not modified. */
    public static int[] mergeSort(int[] values) {
        if (values == null) throw new NullPointerException("values");
        int[] copy = values.clone();
        int[] temp = new int[copy.length];
        sort(copy, temp, 0, copy.length - 1);
        return copy;
    }

    private static void sort(int[] a, int[] temp, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        sort(a, temp, left, mid);
        sort(a, temp, mid + 1, right);
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) temp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) temp[k++] = a[i++];
        while (j <= right) temp[k++] = a[j++];
        System.arraycopy(temp, left, a, left, right - left + 1);
    }
}