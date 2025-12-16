package com.dsa.algorithms.sorting;

/**
 * Merge Sort Algorithm
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 * 
 * TODO: Implement merge sort algorithm
 * See wiki/MergeSort.md for problem description and hints
 */
public class MergeSort {
    
    /**
     * Sorts an array using merge sort
     * @param arr the array to sort
     */
    public void sort(int[] arr) {
        // TODO: Implement merge sort
        if (arr == null || arr.length <= 1) return;
        mergeSort(arr, 0, arr.length - 1);
    }
    
    private void mergeSort(int[] arr, int left, int right) {
        // TODO: Implement the recursive merge sort method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    private void merge(int[] arr, int left, int mid, int right) {
        // TODO: Implement the merge method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
