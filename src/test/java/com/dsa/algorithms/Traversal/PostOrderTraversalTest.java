package com.dsa.algorithms.Traversal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class PostOrderTraversalTest {
    
    private Post_Order_Traversal traversal;
    
    @BeforeEach
    void setUp() {
        traversal = new Post_Order_Traversal();
    }
    
    private Post_Order_Traversal.TreeNode createSampleTree() {
        /*
                1
               / \
              2   3
             / \
            4   5
        */
        Post_Order_Traversal.TreeNode root = new Post_Order_Traversal.TreeNode(1);
        root.left = new Post_Order_Traversal.TreeNode(2);
        root.right = new Post_Order_Traversal.TreeNode(3);
        root.left.left = new Post_Order_Traversal.TreeNode(4);
        root.left.right = new Post_Order_Traversal.TreeNode(5);
        return root;
    }
    
    @Test
    void testPostorderRecursive() {
        Post_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.postorderRecursive(root);
        // assertEquals(Arrays.asList(4, 5, 2, 3, 1), result);
    }
    
    @Test
    void testPostorderIterative() {
        Post_Order_Traversal.TreeNode root = createSampleTree();
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.postorderIterative(root);
        // assertEquals(Arrays.asList(4, 5, 2, 3, 1), result);
    }
    
    @Test
    void testPostorderEmptyTree() {
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.postorderRecursive(null);
        // assertTrue(result.isEmpty());
    }
    
    @Test
    void testPostorderSingleNode() {
        Post_Order_Traversal.TreeNode root = new Post_Order_Traversal.TreeNode(1);
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = traversal.postorderRecursive(root);
        // assertEquals(Arrays.asList(1), result);
    }
}
