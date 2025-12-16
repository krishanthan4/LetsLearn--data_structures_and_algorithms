package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class ArrayListTest {
    
    private ArrayList<Integer> list;
    
    @BeforeEach
    void setUp() {
        // TODO: Uncomment when implementation is complete
        // list = new ArrayList<>();
    }
    
    @Test
    void testAddAndGet() {
        // TODO: Uncomment when implementation is complete
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // assertEquals(1, list.get(0));
        // assertEquals(2, list.get(1));
        // assertEquals(3, list.get(2));
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, list.size());
        // list.add(1);
        // assertEquals(1, list.size());
        // list.add(2);
        // assertEquals(2, list.size());
    }
    
    @Test
    void testRemove() {
        // TODO: Uncomment when implementation is complete
        // list.add(1);
        // list.add(2);
        // list.add(3);
        // assertEquals(2, list.remove(1));
        // assertEquals(2, list.size());
        // assertEquals(3, list.get(1));
    }
    
    @Test
    void testIsEmpty() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(list.isEmpty());
        // list.add(1);
        // assertFalse(list.isEmpty());
    }
    
    @Test
    void testDynamicResizing() {
        // TODO: Uncomment when implementation is complete
        // for (int i = 0; i < 100; i++) {
        //     list.add(i);
        // }
        // assertEquals(100, list.size());
        // assertEquals(99, list.get(99));
    }
    
    @Test
    void testGetOutOfBounds() {
        // TODO: Uncomment when implementation is complete
        // list.add(1);
        // assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
    }
    
    @Test
    void testRemoveOutOfBounds() {
        // TODO: Uncomment when implementation is complete
        // list.add(1);
        // assertThrows(IndexOutOfBoundsException.class, () -> list.remove(5));
    }
}
