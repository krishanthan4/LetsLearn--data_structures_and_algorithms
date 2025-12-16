package com.dsa.data_structures;

/**
 * HashMap Implementation using Separate Chaining
 * Time Complexity: O(1) average case, O(n) worst case
 * Space Complexity: O(n)
 * 
 * TODO: Implement a hash map
 * See wiki/HashMap.md for problem description and hints
 */
public class HashMap<K, V> {
    
    private class Entry {
        K key;
        V value;
        Entry next;
        
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
    
    private Entry[] buckets;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;
    
    @SuppressWarnings("unchecked")
    public HashMap() {
        // TODO: Initialize the hash map
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Puts a key-value pair into the map
     * @param key the key
     * @param value the value
     */
    public void put(K key, V value) {
        // TODO: Implement put with collision handling
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Gets the value for a key
     * @param key the key
     * @return the value, or null if not found
     */
    public V get(K key) {
        // TODO: Implement get
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Removes a key-value pair from the map
     * @param key the key
     * @return the removed value, or null if not found
     */
    public V remove(K key) {
        // TODO: Implement remove
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Checks if the map contains a key
     * @param key the key
     * @return true if key exists, false otherwise
     */
    public boolean containsKey(K key) {
        // TODO: Implement containsKey
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns the size of the map
     * @return the number of key-value pairs
     */
    public int size() {
        return size;
    }
    
    /**
     * Checks if the map is empty
     * @return true if empty, false otherwise
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Computes the hash for a key
     * @param key the key
     * @return the bucket index
     */
    private int hash(K key) {
        // TODO: Implement hash function
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Resizes the hash map when load factor is exceeded
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        // TODO: Implement resize with rehashing
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
