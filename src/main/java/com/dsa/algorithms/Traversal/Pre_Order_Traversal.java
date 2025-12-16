package com.dsa.algorithms.Traversal;

import java.util.*;

/**
 * Pre-Order Tree Traversal (Root -> Left -> Right)
 * Time Complexity: O(n)
 * Space Complexity: O(h) where h is height
 * 
 * TODO: Implement pre-order traversal
 * See wiki/PreOrderTraversal.md for problem description and hints
 */
public class Pre_Order_Traversal {
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    /**
     * Performs pre-order traversal recursively
     * @param root the root of the tree
     * @return list of node values in pre-order
     */
    public List<Integer> preorderRecursive(TreeNode root) {
        // TODO: Implement recursive pre-order traversal
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Performs pre-order traversal iteratively
     * @param root the root of the tree
     * @return list of node values in pre-order
     */
    public List<Integer> preorderIterative(TreeNode root) {
        // TODO: Implement iterative pre-order traversal using a stack
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
