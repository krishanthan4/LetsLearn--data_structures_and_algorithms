package com.dsa.algorithms.sorting;

/**
 * Quick Sort Algorithm
 * Time Complexity: O(n log n) average case, O(n²) worst case
 * Space Complexity: O(log n)
 * 
 * TODO: Implement quick sort algorithm
 * See wiki/QuickSort.md for problem description and hints
 */
public class QuickSort {
    
    /**
     * Sorts an array using quick sort
     * @param arr the array to sort
     */
    public void sort(int[] arr) {
        // TODO: Implement quick sort
        if (arr == null || arr.length <= 1) return;
        quickSort(arr, 0, arr.length - 1);
    }
    
    private void quickSort(int[] arr, int low, int high) {
        // TODO: Implement the recursive quick sort method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    private int partition(int[] arr, int low, int high) {
        // TODO: Implement the partition method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
