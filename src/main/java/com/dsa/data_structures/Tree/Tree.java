package com.dsa.data_structures.Tree;

import java.util.*;

/**
 * Binary Search Tree (BST) Implementation
 * Time Complexity: O(log n) average, O(n) worst case
 * Space Complexity: O(n)
 * 
 * TODO: Implement a binary search tree
 * See wiki/BinarySearchTree.md for problem description and hints
 */
public class Tree {
    
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int val) {
            this.val = val;
        }
    }
    
    private TreeNode root;
    
    public Tree() {
        this.root = null;
    }
    
    /**
     * Inserts a value into the BST
     * @param val the value to insert
     */
    public void insert(int val) {
        // TODO: Implement insert method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Searches for a value in the BST
     * @param val the value to search for
     * @return true if found, false otherwise
     */
    public boolean search(int val) {
        // TODO: Implement search method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Deletes a value from the BST
     * @param val the value to delete
     */
    public void delete(int val) {
        // TODO: Implement delete method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the minimum value in the BST
     * @return the minimum value
     */
    public int findMin() {
        // TODO: Implement findMin method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the maximum value in the BST
     * @return the maximum value
     */
    public int findMax() {
        // TODO: Implement findMax method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns in-order traversal of the tree
     * @return list of values in sorted order
     */
    public List<Integer> inorderTraversal() {
        // TODO: Implement inorder traversal
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public TreeNode getRoot() {
        return root;
    }
}
