package com.dsa.algorithms.searching;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

class LinearSearchTest {
    
    private LinearSearch linearSearch;
    
    @BeforeEach
    void setUp() {
        linearSearch = new LinearSearch();
    }
    
    @Test
    void testSearchFound() {
        int[] arr = {5, 2, 8, 12, 1, 6};
        // TODO: Uncomment when implementation is complete
        // assertEquals(3, linearSearch.search(arr, 12));
    }
    
    @Test
    void testSearchNotFound() {
        int[] arr = {5, 2, 8, 12, 1, 6};
        // TODO: Uncomment when implementation is complete
        // assertEquals(-1, linearSearch.search(arr, 10));
    }
    
    @Test
    void testSearchEmptyArray() {
        int[] arr = {};
        // TODO: Uncomment when implementation is complete
        // assertEquals(-1, linearSearch.search(arr, 5));
    }
    
    @Test
    void testSearchFirstElement() {
        int[] arr = {5, 2, 8, 12, 1, 6};
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, linearSearch.search(arr, 5));
    }
    
    @Test
    void testSearchLastElement() {
        int[] arr = {5, 2, 8, 12, 1, 6};
        // TODO: Uncomment when implementation is complete
        // assertEquals(5, linearSearch.search(arr, 6));
    }
    
    @Test
    void testSearchStrings() {
        String[] arr = {"apple", "banana", "cherry", "date"};
        // TODO: Uncomment when implementation is complete
        // assertEquals(2, linearSearch.search(arr, "cherry"));
        // assertEquals(-1, linearSearch.search(arr, "grape"));
    }
}
