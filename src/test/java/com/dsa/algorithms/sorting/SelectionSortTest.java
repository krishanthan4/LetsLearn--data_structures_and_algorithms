package com.dsa.algorithms.sorting;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class SelectionSortTest {
    
    private SelectionSort selectionSort;
    
    @BeforeEach
    void setUp() {
        selectionSort = new SelectionSort();
    }
    
    @Test
    void testSortRandomArray() {
        int[] arr = {64, 25, 12, 22, 11};
        int[] expected = {11, 12, 22, 25, 64};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortReverseSorted() {
        int[] arr = {5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortWithDuplicates() {
        int[] arr = {3, 1, 4, 1, 5, 9, 2, 6};
        int[] expected = {1, 1, 2, 3, 4, 5, 6, 9};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortSingleElement() {
        int[] arr = {42};
        int[] expected = {42};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
    
    @Test
    void testSortEmptyArray() {
        int[] arr = {};
        int[] expected = {};
        // TODO: Uncomment when implementation is complete
        // selectionSort.sort(arr);
        // assertArrayEquals(expected, arr);
    }
}
