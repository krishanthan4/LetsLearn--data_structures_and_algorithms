package com.dsa.data_structures.Tree;

import java.util.*;

/**
 * Trie (Prefix Tree) Implementation
 * Time Complexity: O(m) where m is key length
 * Space Complexity: O(ALPHABET_SIZE * N * M)
 * 
 * TODO: Implement a trie data structure
 * See wiki/Trie.md for problem description and hints
 */
public class Trie {
    
    private class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;
        
        TrieNode() {
            children = new HashMap<>();
            isEndOfWord = false;
        }
    }
    
    private TrieNode root;
    
    public Trie() {
        root = new TrieNode();
    }
    
    /**
     * Inserts a word into the trie
     * @param word the word to insert
     */
    public void insert(String word) {
        // TODO: Implement insert method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Searches for a word in the trie
     * @param word the word to search for
     * @return true if the word exists, false otherwise
     */
    public boolean search(String word) {
        // TODO: Implement search method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Checks if there is any word in the trie that starts with the given prefix
     * @param prefix the prefix to search for
     * @return true if prefix exists, false otherwise
     */
    public boolean startsWith(String prefix) {
        // TODO: Implement startsWith method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Deletes a word from the trie
     * @param word the word to delete
     */
    public void delete(String word) {
        // TODO: Implement delete method
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns all words in the trie that start with the given prefix
     * @param prefix the prefix
     * @return list of words with the prefix
     */
    public List<String> wordsWithPrefix(String prefix) {
        // TODO: Implement wordsWithPrefix method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
