package com.dsa.algorithms.Traversal;

import java.util.*;

/**
 * Post-Order Tree Traversal (Left -> Right -> Root)
 * Time Complexity: O(n)
 * Space Complexity: O(h) where h is height
 * 
 * TODO: Implement post-order traversal
 * See wiki/PostOrderTraversal.md for problem description and hints
 */
public class Post_Order_Traversal {
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    /**
     * Performs post-order traversal recursively
     * @param root the root of the tree
     * @return list of node values in post-order
     */
    public List<Integer> postorderRecursive(TreeNode root) {
        // TODO: Implement recursive post-order traversal
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Performs post-order traversal iteratively
     * @param root the root of the tree
     * @return list of node values in post-order
     */
    public List<Integer> postorderIterative(TreeNode root) {
        // TODO: Implement iterative post-order traversal using a stack
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
