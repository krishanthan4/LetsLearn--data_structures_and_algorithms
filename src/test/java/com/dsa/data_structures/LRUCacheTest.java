package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class LRUCacheTest {
    
    @Test
    void testBasicOperations() {
        // TODO: Uncomment when implementation is complete
        // LRUCache cache = new LRUCache(2);
        // cache.put(1, 1);
        // cache.put(2, 2);
        // assertEquals(1, cache.get(1));
        // cache.put(3, 3);  // Evicts key 2
        // assertEquals(-1, cache.get(2));
        // cache.put(4, 4);  // Evicts key 1
        // assertEquals(-1, cache.get(1));
        // assertEquals(3, cache.get(3));
        // assertEquals(4, cache.get(4));
    }
    
    @Test
    void testUpdateExisting() {
        // TODO: Uncomment when implementation is complete
        // LRUCache cache = new LRUCache(2);
        // cache.put(1, 1);
        // cache.put(2, 2);
        // cache.put(1, 10);  // Update key 1
        // assertEquals(10, cache.get(1));
    }
    
    @Test
    void testAccessOrder() {
        // TODO: Uncomment when implementation is complete
        // LRUCache cache = new LRUCache(2);
        // cache.put(1, 1);
        // cache.put(2, 2);
        // cache.get(1);     // Make 1 recently used
        // cache.put(3, 3);  // Should evict 2, not 1
        // assertEquals(1, cache.get(1));
        // assertEquals(-1, cache.get(2));
    }
}
