package com.dsa.data_structures.Tree;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class TrieTest {
    
    private Trie trie;
    
    @BeforeEach
    void setUp() {
        trie = new Trie();
    }
    
    @Test
    void testInsertAndSearch() {
        // TODO: Uncomment when implementation is complete
        // trie.insert("apple");
        // assertTrue(trie.search("apple"));
        // assertFalse(trie.search("app"));
    }
    
    @Test
    void testStartsWith() {
        // TODO: Uncomment when implementation is complete
        // trie.insert("apple");
        // assertTrue(trie.startsWith("app"));
        // assertTrue(trie.startsWith("appl"));
        // assertFalse(trie.startsWith("b"));
    }
    
    @Test
    void testMultipleWords() {
        // TODO: Uncomment when implementation is complete
        // trie.insert("apple");
        // trie.insert("app");
        // trie.insert("application");
        // assertTrue(trie.search("app"));
        // assertTrue(trie.search("apple"));
        // assertTrue(trie.search("application"));
        // assertFalse(trie.search("appl"));
    }
    
    @Test
    void testDelete() {
        // TODO: Uncomment when implementation is complete
        // trie.insert("apple");
        // trie.insert("app");
        // trie.delete("apple");
        // assertFalse(trie.search("apple"));
        // assertTrue(trie.search("app"));
    }
    
    @Test
    void testWordsWithPrefix() {
        // TODO: Uncomment when implementation is complete
        // trie.insert("apple");
        // trie.insert("app");
        // trie.insert("application");
        // trie.insert("banana");
        // var words = trie.wordsWithPrefix("app");
        // assertEquals(3, words.size());
        // assertTrue(words.contains("apple"));
    }
}
