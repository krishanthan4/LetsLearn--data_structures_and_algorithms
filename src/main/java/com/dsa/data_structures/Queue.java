package com.dsa.data_structures;

import java.util.NoSuchElementException;

/**
 * Queue Implementation (FIFO - First In First Out)
 * Time Complexity: O(1) for enqueue/dequeue
 * Space Complexity: O(n)
 * 
 * TODO: Implement a queue using a circular array or linked list
 * See wiki/Queue.md for problem description and hints
 */
public class Queue<T> {
    private Object[] data;
    private int front;
    private int rear;
    private int size;
    private static final int DEFAULT_CAPACITY = 10;
    
    public Queue() {
        // TODO: Initialize the queue
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds an element to the rear of the queue
     * @param element the element to add
     */
    public void enqueue(T element) {
        // TODO: Implement enqueue method with circular array
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes and returns the front element
     * @return the front element
     * @throws NoSuchElementException if queue is empty
     */
    @SuppressWarnings("unchecked")
    public T dequeue() {
        // TODO: Implement dequeue method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the front element without removing it
     * @return the front element
     * @throws NoSuchElementException if queue is empty
     */
    @SuppressWarnings("unchecked")
    public T peek() {
        // TODO: Implement peek method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Checks if the queue is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Returns the size of the queue
     * @return the number of elements
     */
    public int size() {
        return size;
    }
}
