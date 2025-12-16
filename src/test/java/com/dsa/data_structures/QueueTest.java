package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class QueueTest {
    
    private Queue<Integer> queue;
    
    @BeforeEach
    void setUp() {
        // TODO: Uncomment when implementation is complete
        // queue = new Queue<>();
    }
    
    @Test
    void testEnqueueAndDequeue() {
        // TODO: Uncomment when implementation is complete
        // queue.enqueue(1);
        // queue.enqueue(2);
        // queue.enqueue(3);
        // assertEquals(1, queue.dequeue());
        // assertEquals(2, queue.dequeue());
        // assertEquals(3, queue.dequeue());
    }
    
    @Test
    void testPeek() {
        // TODO: Uncomment when implementation is complete
        // queue.enqueue(1);
        // queue.enqueue(2);
        // assertEquals(1, queue.peek());
        // assertEquals(2, queue.size());
    }
    
    @Test
    void testIsEmpty() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(queue.isEmpty());
        // queue.enqueue(1);
        // assertFalse(queue.isEmpty());
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, queue.size());
        // queue.enqueue(1);
        // queue.enqueue(2);
        // assertEquals(2, queue.size());
        // queue.dequeue();
        // assertEquals(1, queue.size());
    }
    
    @Test
    void testDequeueEmptyQueue() {
        // TODO: Uncomment when implementation is complete
        // assertThrows(java.util.NoSuchElementException.class, () -> queue.dequeue());
    }
    
    @Test
    void testPeekEmptyQueue() {
        // TODO: Uncomment when implementation is complete
        // assertThrows(java.util.NoSuchElementException.class, () -> queue.peek());
    }
    
    @Test
    void testCircularBehavior() {
        // TODO: Uncomment when implementation is complete
        // Test wrapping around when using circular array
        // for (int i = 0; i < 20; i++) {
        //     queue.enqueue(i);
        // }
        // for (int i = 0; i < 10; i++) {
        //     queue.dequeue();
        // }
        // for (int i = 20; i < 30; i++) {
        //     queue.enqueue(i);
        // }
        // assertEquals(20, queue.size());
    }
}
