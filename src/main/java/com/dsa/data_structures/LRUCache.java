package com.dsa.data_structures;

import java.util.*;

/**
 * LRU Cache Implementation
 * Time Complexity: O(1) for get and put
 * Space Complexity: O(capacity)
 * 
 * TODO: Implement an LRU (Least Recently Used) Cache
 * See wiki/LRUCache.md for problem description and hints
 */
public class LRUCache {
    
    private class Node {
        int key;
        int value;
        Node prev;
        Node next;
        
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private Map<Integer, Node> cache;
    private int capacity;
    private Node head;  // Most recently used
    private Node tail;  // Least recently used
    
    public LRUCache(int capacity) {
        // TODO: Initialize the LRU cache
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Gets the value for a key
     * @param key the key
     * @return the value, or -1 if not found
     */
    public int get(int key) {
        // TODO: Implement get (move accessed node to front)
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Puts a key-value pair into the cache
     * @param key the key
     * @param value the value
     */
    public void put(int key, int value) {
        // TODO: Implement put (evict LRU if capacity exceeded)
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes a node from the doubly linked list
     * @param node the node to remove
     */
    private void removeNode(Node node) {
        // TODO: Implement removeNode
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds a node to the front of the list (most recently used)
     * @param node the node to add
     */
    private void addToFront(Node node) {
        // TODO: Implement addToFront
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Moves a node to the front of the list
     * @param node the node to move
     */
    private void moveToFront(Node node) {
        removeNode(node);
        addToFront(node);
    }
}
