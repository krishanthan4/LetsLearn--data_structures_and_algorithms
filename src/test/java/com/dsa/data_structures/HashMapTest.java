package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class HashMapTest {
    
    private HashMap<String, Integer> map;
    
    @BeforeEach
    void setUp() {
        // TODO: Uncomment when implementation is complete
        // map = new HashMap<>();
    }
    
    @Test
    void testPutAndGet() {
        // TODO: Uncomment when implementation is complete
        // map.put("one", 1);
        // map.put("two", 2);
        // map.put("three", 3);
        // assertEquals(1, map.get("one"));
        // assertEquals(2, map.get("two"));
        // assertEquals(3, map.get("three"));
    }
    
    @Test
    void testUpdateValue() {
        // TODO: Uncomment when implementation is complete
        // map.put("key", 1);
        // assertEquals(1, map.get("key"));
        // map.put("key", 10);
        // assertEquals(10, map.get("key"));
    }
    
    @Test
    void testContainsKey() {
        // TODO: Uncomment when implementation is complete
        // map.put("key", 1);
        // assertTrue(map.containsKey("key"));
        // assertFalse(map.containsKey("nonexistent"));
    }
    
    @Test
    void testRemove() {
        // TODO: Uncomment when implementation is complete
        // map.put("key", 1);
        // assertTrue(map.containsKey("key"));
        // assertEquals(1, map.remove("key"));
        // assertFalse(map.containsKey("key"));
        // assertNull(map.get("key"));
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, map.size());
        // map.put("one", 1);
        // assertEquals(1, map.size());
        // map.put("two", 2);
        // assertEquals(2, map.size());
        // map.remove("one");
        // assertEquals(1, map.size());
    }
    
    @Test
    void testCollisionHandling() {
        // TODO: Uncomment when implementation is complete
        // Test with many entries to ensure collision handling works
        // for (int i = 0; i < 100; i++) {
        //     map.put("key" + i, i);
        // }
        // for (int i = 0; i < 100; i++) {
        //     assertEquals(i, map.get("key" + i));
        // }
    }
    
    @Test
    void testGetNonexistentKey() {
        // TODO: Uncomment when implementation is complete
        // assertNull(map.get("nonexistent"));
    }
}
