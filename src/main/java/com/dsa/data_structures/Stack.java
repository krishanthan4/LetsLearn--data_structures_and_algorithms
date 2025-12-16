package com.dsa.data_structures;

import java.util.EmptyStackException;

/**
 * Stack Implementation (LIFO - Last In First Out)
 * Time Complexity: O(1) for push/pop/peek
 * Space Complexity: O(n)
 * 
 * TODO: Implement a stack using an array or linked list
 * See wiki/Stack.md for problem description and hints
 */
public class Stack<T> {
    private Object[] data;
    private int top;
    private static final int DEFAULT_CAPACITY = 10;
    
    public Stack() {
        // TODO: Initialize the stack
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Pushes an element onto the stack
     * @param element the element to push
     */
    public void push(T element) {
        // TODO: Implement push method with dynamic resizing
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Pops and returns the top element
     * @return the top element
     * @throws EmptyStackException if stack is empty
     */
    @SuppressWarnings("unchecked")
    public T pop() {
        // TODO: Implement pop method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the top element without removing it
     * @return the top element
     * @throws EmptyStackException if stack is empty
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        // TODO: Implement peek method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Checks if the stack is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        // TODO: Implement isEmpty method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the size of the stack
     * @return the number of elements
     */
    public int size() {
        // TODO: Implement size method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
