package com.dsa.algorithms.sorting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class InsertionSortTest {
    
    private InsertionSort insertionSort;
    
    @BeforeEach
    void setUp() {
        insertionSort = new InsertionSort();
    }
    
    @Test
    void testSortRandomArray() {
        int[] arr = {12, 11, 13, 5, 6};
        int[] expected = {5, 6, 11, 12, 13};
        // TODO: Uncomment when implementation is complete
        // insertionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        // TODO: Uncomment when implementation is complete
        // insertionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        // TODO: Uncomment when implementation is complete
        // insertionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortWithDuplicates() {
        int[] arr = {4, 2, 4, 1, 3, 1};
        int[] expected = {1, 1, 2, 3, 4, 4};
        // TODO: Uncomment when implementation is complete
        // insertionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};
        // TODO: Uncomment when implementation is complete
        // insertionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
}
