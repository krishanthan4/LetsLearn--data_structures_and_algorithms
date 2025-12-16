package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {
    
    private LinkedList<Integer> list;
    
    @BeforeEach
    void setUp() {
        list = new LinkedList<>();
    }
    
    @Test
    void testAddFirst() {
        // TODO: Uncomment when implementation is complete
        // list.addFirst(1);
        // list.addFirst(2);
        // list.addFirst(3);
        // assertEquals(3, list.get(0));
        // assertEquals(3, list.size());
    }
    
    @Test
    void testAddLast() {
        // TODO: Uncomment when implementation is complete
        // list.addLast(1);
        // list.addLast(2);
        // list.addLast(3);
        // assertEquals(3, list.get(2));
        // assertEquals(3, list.size());
    }
    
    @Test
    void testRemoveFirst() {
        // TODO: Uncomment when implementation is complete
        // list.addLast(1);
        // list.addLast(2);
        // list.addLast(3);
        // assertEquals(1, list.removeFirst());
        // assertEquals(2, list.size());
    }
    
    @Test
    void testGet() {
        // TODO: Uncomment when implementation is complete
        // list.addLast(10);
        // list.addLast(20);
        // list.addLast(30);
        // assertEquals(20, list.get(1));
    }
    
    @Test
    void testReverse() {
        // TODO: Uncomment when implementation is complete
        // list.addLast(1);
        // list.addLast(2);
        // list.addLast(3);
        // list.reverse();
        // assertEquals(3, list.get(0));
        // assertEquals(1, list.get(2));
    }
    
    @Test
    void testIsEmpty() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(list.isEmpty());
        // list.addFirst(1);
        // assertFalse(list.isEmpty());
    }
}
