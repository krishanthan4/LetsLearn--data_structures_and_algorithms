package com.dsa.data_structures.Heap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class MaxHeapTest {
    
    private MaxHeap heap;
    
    @BeforeEach
    void setUp() {
        heap = new MaxHeap();
    }
    
    @Test
    void testInsertAndPeek() {
        // TODO: Uncomment when implementation is complete
        // heap.insert(5);
        // heap.insert(3);
        // heap.insert(7);
        // heap.insert(1);
        // assertEquals(7, heap.peek());
    }
    
    @Test
    void testExtractMax() {
        // TODO: Uncomment when implementation is complete
        // heap.insert(5);
        // heap.insert(3);
        // heap.insert(7);
        // heap.insert(1);
        // assertEquals(7, heap.extractMax());
        // assertEquals(5, heap.extractMax());
        // assertEquals(3, heap.extractMax());
        // assertEquals(1, heap.extractMax());
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(heap.isEmpty());
        // heap.insert(1);
        // heap.insert(2);
        // assertEquals(2, heap.size());
        // heap.extractMax();
        // assertEquals(1, heap.size());
    }
    
    @Test
    void testHeapProperty() {
        // TODO: Uncomment when implementation is complete
        // heap.insert(10);
        // heap.insert(5);
        // heap.insert(15);
        // heap.insert(2);
        // heap.insert(7);
        // // Max should always be at the top
        // assertTrue(heap.peek() >= 15);
    }
    
    @Test
    void testExtractFromEmptyHeap() {
        // TODO: Uncomment when implementation is complete
        // assertThrows(NoSuchElementException.class, () -> heap.extractMax());
    }
}
