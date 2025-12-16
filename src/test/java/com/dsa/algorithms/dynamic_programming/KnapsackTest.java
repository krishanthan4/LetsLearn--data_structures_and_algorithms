package com.dsa.algorithms.dynamic_programming;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class KnapsackTest {
    
    private Knapsack knapsack;
    
    @BeforeEach
    void setUp() {
        knapsack = new Knapsack();
    }
    
    @Test
    void testBasicKnapsack() {
        // TODO: Uncomment when implementation is complete
        // int[] weights = {2, 3, 4, 5};
        // int[] values = {3, 4, 5, 6};
        // int capacity = 5;
        // assertEquals(7, knapsack.knapsack(weights, values, capacity));
    }
    
    @Test
    void testKnapsackAllItems() {
        // TODO: Uncomment when implementation is complete
        // int[] weights = {1, 2, 3};
        // int[] values = {10, 15, 40};
        // int capacity = 6;
        // assertEquals(65, knapsack.knapsack(weights, values, capacity));
    }
    
    @Test
    void testKnapsackZeroCapacity() {
        // TODO: Uncomment when implementation is complete
        // int[] weights = {1, 2, 3};
        // int[] values = {10, 15, 40};
        // int capacity = 0;
        // assertEquals(0, knapsack.knapsack(weights, values, capacity));
    }
    
    @Test
    void testKnapsackWithItems() {
        // TODO: Uncomment when implementation is complete
        // int[] weights = {2, 3, 4, 5};
        // int[] values = {3, 4, 5, 6};
        // int capacity = 5;
        // int[] items = knapsack.knapsackWithItems(weights, values, capacity);
        // assertNotNull(items);
        // // Verify selected items give maximum value
    }
}
