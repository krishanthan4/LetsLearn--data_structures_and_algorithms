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
        
    }
    
    /**
     * Gets the value for a key
     * @param key the key
     * @return the value, or -1 if not found
     */
    public int get(int key) {
        // TODO: Implement get (move accessed node to front)
        
    }
    
    /**
     * Puts a key-value pair into the cache
     * @param key the key
     * @param value the value
     */
    public void put(int key, int value) {
        // TODO: Implement put (evict LRU if capacity exceeded)
        
    }
    
    /**
     * Removes a node from the doubly linked list
     * @param node the node to remove
     */
    private void removeNode(Node node) {
        // TODO: Implement removeNode
        
    }
    
    /**
     * Adds a node to the front of the list (most recently used)
     * @param node the node to add
     */
    private void addToFront(Node node) {
        // TODO: Implement addToFront
        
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
