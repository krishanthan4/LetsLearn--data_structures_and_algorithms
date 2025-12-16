package com.dsa.data_structures.Tree;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class TreeTest {
    
    private Tree bst;
    
    @BeforeEach
    void setUp() {
        bst = new Tree();
    }
    
    @Test
    void testInsertAndSearch() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.insert(1);
        // bst.insert(9);
        // assertTrue(bst.search(5));
        // assertTrue(bst.search(3));
        // assertTrue(bst.search(7));
        // assertFalse(bst.search(10));
    }
    
    @Test
    void testFindMin() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.insert(1);
        // assertEquals(1, bst.findMin());
    }
    
    @Test
    void testFindMax() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.insert(9);
        // assertEquals(9, bst.findMax());
    }
    
    @Test
    void testInorderTraversal() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.insert(1);
        // bst.insert(9);
        // List<Integer> result = bst.inorderTraversal();
        // assertEquals(Arrays.asList(1, 3, 5, 7, 9), result);
    }
    
    @Test
    void testDelete() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.insert(1);
        // bst.insert(9);
        // bst.delete(3);
        // assertFalse(bst.search(3));
        // assertTrue(bst.search(1));
        // assertTrue(bst.search(5));
    }
    
    @Test
    void testDeleteRoot() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(3);
        // bst.insert(7);
        // bst.delete(5);
        // assertFalse(bst.search(5));
        // assertTrue(bst.search(3));
        // assertTrue(bst.search(7));
    }
    
    @Test
    void testInsertDuplicates() {
        // TODO: Uncomment when implementation is complete
        // bst.insert(5);
        // bst.insert(5);
        // bst.insert(5);
        // Should handle duplicates appropriately
    }
}
