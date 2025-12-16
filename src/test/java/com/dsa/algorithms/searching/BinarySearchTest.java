package com.dsa.algorithms.searching;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {
    
    private BinarySearch binarySearch;
    
    @BeforeEach
    void setUp() {
        binarySearch = new BinarySearch();
    }
    
    @Test
    void testIterativeSearchFound() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        // TODO: Uncomment when implementation is complete
        // assertEquals(4, binarySearch.searchIterative(arr, 9));
    }
    
    @Test
    void testIterativeSearchNotFound() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        // TODO: Uncomment when implementation is complete
        // assertEquals(-1, binarySearch.searchIterative(arr, 6));
    }
    
    @Test
    void testRecursiveSearchFound() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        // TODO: Uncomment when implementation is complete
        // assertEquals(4, binarySearch.searchRecursive(arr, 9));
    }
    
    @Test
    void testRecursiveSearchNotFound() {
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        // TODO: Uncomment when implementation is complete
        // assertEquals(-1, binarySearch.searchRecursive(arr, 6));
    }
    
    @Test
    void testSearchFirstElement() {
        int[] arr = {1, 3, 5, 7, 9};
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, binarySearch.searchIterative(arr, 1));
    }
    
    @Test
    void testSearchLastElement() {
        int[] arr = {1, 3, 5, 7, 9};
        // TODO: Uncomment when implementation is complete
        // assertEquals(4, binarySearch.searchIterative(arr, 9));
    }
    
    @Test
    void testSearchEmptyArray() {
        int[] arr = {};
        // TODO: Uncomment when implementation is complete
        // assertEquals(-1, binarySearch.searchIterative(arr, 5));
    }
    
    @Test
    void testSearchSingleElement() {
        int[] arr = {5};
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, binarySearch.searchIterative(arr, 5));
        // assertEquals(-1, binarySearch.searchIterative(arr, 3));
    }
}
