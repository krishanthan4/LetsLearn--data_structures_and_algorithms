package com.dsa.algorithms.dynamic_programming;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class FibonacciTest {
    
    private Fibonacci fibonacci;
    
    @BeforeEach
    void setUp() {
        fibonacci = new Fibonacci();
    }
    
    @Test
    void testFibonacciMemoization() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, fibonacci.fibonacciMemoization(0));
        // assertEquals(1, fibonacci.fibonacciMemoization(1));
        // assertEquals(1, fibonacci.fibonacciMemoization(2));
        // assertEquals(2, fibonacci.fibonacciMemoization(3));
        // assertEquals(5, fibonacci.fibonacciMemoization(5));
        // assertEquals(55, fibonacci.fibonacciMemoization(10));
    }
    
    @Test
    void testFibonacciTabulation() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, fibonacci.fibonacciTabulation(0));
        // assertEquals(1, fibonacci.fibonacciTabulation(1));
        // assertEquals(1, fibonacci.fibonacciTabulation(2));
        // assertEquals(2, fibonacci.fibonacciTabulation(3));
        // assertEquals(5, fibonacci.fibonacciTabulation(5));
        // assertEquals(55, fibonacci.fibonacciTabulation(10));
    }
    
    @Test
    void testFibonacciOptimized() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, fibonacci.fibonacciOptimized(0));
        // assertEquals(1, fibonacci.fibonacciOptimized(1));
        // assertEquals(1, fibonacci.fibonacciOptimized(2));
        // assertEquals(2, fibonacci.fibonacciOptimized(3));
        // assertEquals(5, fibonacci.fibonacciOptimized(5));
        // assertEquals(55, fibonacci.fibonacciOptimized(10));
    }
    
    @Test
    void testLargeFibonacci() {
        // TODO: Uncomment when implementation is complete
        // Test that optimized version can handle larger inputs efficiently
        // assertDoesNotThrow(() -> fibonacci.fibonacciOptimized(50));
    }
}
