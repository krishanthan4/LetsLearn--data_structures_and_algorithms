package com.dsa.data_structures.Heap;

import java.util.*;

/**
 * Max Heap Implementation
 * Time Complexity: O(log n) for insert/delete, O(1) for peek
 * Space Complexity: O(n)
 * 
 * TODO: Implement a max heap
 * See wiki/MaxHeap.md for problem description and hints
 */
public class MaxHeap {
    private List<Integer> heap;
    
    public MaxHeap() {
        heap = new ArrayList<>();
    }
    
    /**
     * Inserts an element into the heap
     * @param val the value to insert
     */
    public void insert(int val) {
        // TODO: Implement insert with heapify up
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes and returns the maximum element
     * @return the maximum element
     */
    public int extractMax() {
        // TODO: Implement extractMax with heapify down
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the maximum element without removing it
     * @return the maximum element
     */
    public int peek() {
        // TODO: Implement peek
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the size of the heap
     * @return the number of elements
     */
    public int size() {
        return heap.size();
    }
    
    /**
     * Checks if the heap is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return heap.isEmpty();
    }
    
    private void heapifyUp(int index) {
        // TODO: Implement heapify up
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    private void heapifyDown(int index) {
        // TODO: Implement heapify down
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    private int parent(int index) {
        return (index - 1) / 2;
    }
    
    private int leftChild(int index) {
        return 2 * index + 1;
    }
    
    private int rightChild(int index) {
        return 2 * index + 2;
    }
}
