package com.dsa.data_structures.Heap;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class MinHeapTest {
    
    private MinHeap heap;
    
    @BeforeEach
    void setUp() {
        heap = new MinHeap();
    }
    
    @Test
    void testInsertAndPeek() {
        // TODO: Uncomment when implementation is complete
        // heap.insert(5);
        // heap.insert(3);
        // heap.insert(7);
        // heap.insert(1);
        // assertEquals(1, heap.peek());
    }
    
    @Test
    void testExtractMin() {
        // TODO: Uncomment when implementation is complete
        // heap.insert(5);
        // heap.insert(3);
        // heap.insert(7);
        // heap.insert(1);
        // assertEquals(1, heap.extractMin());
        // assertEquals(3, heap.extractMin());
        // assertEquals(5, heap.extractMin());
        // assertEquals(7, heap.extractMin());
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(heap.isEmpty());
        // heap.insert(1);
        // heap.insert(2);
        // assertEquals(2, heap.size());
        // heap.extractMin();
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
        // // Min should always be at the top
        // assertTrue(heap.peek() <= 2);
    }
}
