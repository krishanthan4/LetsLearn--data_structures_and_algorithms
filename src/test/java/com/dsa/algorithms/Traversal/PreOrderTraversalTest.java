package com.dsa.algorithms.Traversal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PreOrderTraversalTest {
    
    private Pre_Order_Traversal traversal;
    
    @BeforeEach
    void setUp() {
        traversal = new Pre_Order_Traversal();
    }
    
    private Pre_Order_Traversal.TreeNode createSampleTree() {
        /*
                1
               / \
              2   3
             / \
            4   5
        */
        Pre_Order_Traversal.TreeNode root = new Pre_Order_Traversal.TreeNode(1);
        root.left = new Pre_Order_Traversal.TreeNode(2);
        root.right = new Pre_Order_Traversal.TreeNode(3);
        root.left.left = new Pre_Order_Traversal.TreeNode(4);
        root.left.right = new Pre_Order_Traversal.TreeNode(5);
        return root;
    }
    
    @Test
    void testPreorderRecursive() {
        Pre_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.preorderRecursive(root);
        // assertEquals(Arrays.asList(1, 2, 4, 5, 3), result);
    }
    
    @Test
    void testPreorderIterative() {
        Pre_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.preorderIterative(root);
        // assertEquals(Arrays.asList(1, 2, 4, 5, 3), result);
    }
    
    @Test
    void testPreorderEmptyTree() {
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.preorderRecursive(null);
        // assertTrue(result.isEmpty());
    }
    
    @Test
    void testPreorderSingleNode() {
        Pre_Order_Traversal.TreeNode root = new Pre_Order_Traversal.TreeNode(1);
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.preorderRecursive(root);
        // assertEquals(Arrays.asList(1), result);
    }
}
