package com.dsa.algorithms.Traversal;

import java.util.*;

/**
 * In-Order Tree Traversal (Left -> Root -> Right)
 * Time Complexity: O(n)
 * Space Complexity: O(h) where h is height
 * 
 * TODO: Implement in-order traversal
 * See wiki/InOrderTraversal.md for problem description and hints
 */
public class In_Order_Traversal {
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    /**
     * Performs in-order traversal recursively
     * @param root the root of the tree
     * @return list of node values in in-order
     */
    public List<Integer> inorderRecursive(TreeNode root) {
        // TODO: Implement recursive in-order traversal
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Performs in-order traversal iteratively
     * @param root the root of the tree
     * @return list of node values in in-order
     */
    public List<Integer> inorderIterative(TreeNode root) {
        // TODO: Implement iterative in-order traversal using a stack
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
