package com.dsa.algorithms.searching;

/**
 * Binary Search Algorithm
 * Time Complexity: O(log n)
 * Space Complexity: O(1) for iterative, O(log n) for recursive
 * 
 * TODO: Implement the binary search algorithm
 * See wiki/BinarySearch.md for problem description and hints
 */
public class BinarySearch {
    
    /**
     * Iterative binary search implementation
     * @param arr sorted array to search in
     * @param target value to search for
     * @return index of target if found, -1 otherwise
     */
    public int searchIterative(int[] arr, int target) {
        // TODO: Implement iterative binary search
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Recursive binary search implementation
     * @param arr sorted array to search in
     * @param target value to search for
     * @return index of target if found, -1 otherwise
     */
    public int searchRecursive(int[] arr, int target) {
        // TODO: Implement recursive binary search
        return searchRecursive(arr, target, 0, arr.length - 1);
    }
    
    private int searchRecursive(int[] arr, int target, int left, int right) {
        // TODO: Implement the recursive helper method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
