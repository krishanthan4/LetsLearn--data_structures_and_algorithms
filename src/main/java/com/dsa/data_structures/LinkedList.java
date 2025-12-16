package com.dsa.data_structures;

/**
 * Singly Linked List Implementation
 * Time Complexity: O(1) for add at head, O(n) for add at tail/middle
 * Space Complexity: O(n)
 * 
 * TODO: Implement a singly linked list
 * See wiki/LinkedList.md for problem description and hints
 */
public class LinkedList<T> {
    
    private class Node {
        T data;
        Node next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;
    private int size;
    
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * Adds an element to the head of the list
     * @param data the data to add
     */
    public void addFirst(T data) {
        // TODO: Implement addFirst method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds an element to the tail of the list
     * @param data the data to add
     */
    public void addLast(T data) {
        // TODO: Implement addLast method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes and returns the first element
     * @return the first element
     */
    public T removeFirst() {
        // TODO: Implement removeFirst method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Gets an element at a specific index
     * @param index the index
     * @return the element at that index
     */
    public T get(int index) {
        // TODO: Implement get method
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
    
    /**
     * Reverses the linked list
     */
    public void reverse() {
        // TODO: Implement reverse method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
