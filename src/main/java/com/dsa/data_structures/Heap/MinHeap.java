package com.dsa.data_structures.Heap;

import java.util.*;

/**
 * Min Heap Implementation
 * Time Complexity: O(log n) for insert/delete, O(1) for peek
 * Space Complexity: O(n)
 * 
 * TODO: Implement a min heap
 * See wiki/MinHeap.md for problem description and hints
 */
public class MinHeap {
    private List<Integer> heap;
    
    public MinHeap() {
        heap = new ArrayList<>();
    }
    
    /**
     * Inserts an element into the heap
     * @param val the value to insert
     */
    public void insert(int val) {
        // TODO: Implement insert with heapify up
        
    }
    
    /**
     * Removes and returns the minimum element
     * @return the minimum element
     */
    public int extractMin() {
        // TODO: Implement extractMin with heapify down
        
    }
    
    /**
     * Returns the minimum element without removing it
     * @return the minimum element
     */
    public int peek() {
        // TODO: Implement peek
        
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
        
    }
    
    private void heapifyDown(int index) {
        // TODO: Implement heapify down
        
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
