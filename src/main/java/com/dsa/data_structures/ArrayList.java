package com.dsa.data_structures;

/**
 * Dynamic Array (ArrayList) Implementation
 * Time Complexity: O(1) for add/get, O(n) for insert/remove at index
 * Space Complexity: O(n)
 * 
 * TODO: Implement a dynamic array
 * See wiki/ArrayList.md for problem description and hints
 */
public class ArrayList<T> {
    private Object[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;
    
    public ArrayList() {
        // TODO: Initialize the array list
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds an element to the end of the list
     * @param element the element to add
     */
    public void add(T element) {
        // TODO: Implement add method with dynamic resizing
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Gets an element at a specific index
     * @param index the index
     * @return the element at that index
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        // TODO: Implement get method with bounds checking
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes an element at a specific index
     * @param index the index
     * @return the removed element
     */
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        // TODO: Implement remove method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the size of the list
     * @return the number of elements
     */
    public int size() {
        return size;
    }
    
    /**
     * Checks if the list is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    private void resize() {
        // TODO: Implement resize method to double capacity
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
