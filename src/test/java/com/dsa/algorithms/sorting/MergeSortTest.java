package com.dsa.algorithms.sorting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class MergeSortTest {
    
    private MergeSort mergeSort;
    
    @BeforeEach
    void setUp() {
        mergeSort = new MergeSort();
    }
    
    @Test
    void testSortRandomArray() {
        int[] arr = {38, 27, 43, 3, 9, 82, 10};
        int[] expected = {3, 9, 10, 27, 38, 43, 82};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortReverseSorted() {
        int[] arr = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortWithDuplicates() {
        int[] arr = {5, 2, 3, 5, 1, 2};
        int[] expected = {1, 2, 2, 3, 5, 5};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortTwoElements() {
        int[] arr = {2, 1};
        int[] expected = {1, 2};
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortLargeArray() {
        int[] arr = new int[1000];
        for (int i = 0; i < 1000; i++) {
            arr[i] = 1000 - i;
        }
        // TODO: Uncomment when implementation is complete
        // mergeSort.sort(arr);
        // for (int i = 0; i < 999; i++) {
        //     assertTrue(arr[i] <= arr[i + 1]);
        // }
    }
}
