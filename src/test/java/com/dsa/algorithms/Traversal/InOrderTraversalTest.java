package com.dsa.algorithms.Traversal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class InOrderTraversalTest {
    
    private In_Order_Traversal traversal;
    
    @BeforeEach
    void setUp() {
        traversal = new In_Order_Traversal();
    }
    
    private In_Order_Traversal.TreeNode createSampleTree() {
        /*
                1
               / \
              2   3
             / \
            4   5
        */
        In_Order_Traversal.TreeNode root = new In_Order_Traversal.TreeNode(1);
        root.left = new In_Order_Traversal.TreeNode(2);
        root.right = new In_Order_Traversal.TreeNode(3);
        root.left.left = new In_Order_Traversal.TreeNode(4);
        root.left.right = new In_Order_Traversal.TreeNode(5);
        return root;
    }
    
    @Test
    void testInorderRecursive() {
        In_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.inorderRecursive(root);
        // assertEquals(Arrays.asList(4, 2, 5, 1, 3), result);
    }
    
    @Test
    void testInorderIterative() {
        In_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.inorderIterative(root);
        // assertEquals(Arrays.asList(4, 2, 5, 1, 3), result);
    }
    
    @Test
    void testInorderEmptyTree() {
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.inorderRecursive(null);
        // assertTrue(result.isEmpty());
    }
    
    @Test
    void testInorderSingleNode() {
        In_Order_Traversal.TreeNode root = new In_Order_Traversal.TreeNode(1);
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.inorderRecursive(root);
        // assertEquals(Arrays.asList(1), result);
    }
}
