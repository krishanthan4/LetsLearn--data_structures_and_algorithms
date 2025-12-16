package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class StackTest {
    
    private Stack<Integer> stack;
    
    @BeforeEach
    void setUp() {
        // TODO: Uncomment when implementation is complete
        // stack = new Stack<>();
    }
    
    @Test
    void testPushAndPop() {
        // TODO: Uncomment when implementation is complete
        // stack.push(1);
        // stack.push(2);
        // stack.push(3);
        // assertEquals(3, stack.pop());
        // assertEquals(2, stack.pop());
        // assertEquals(1, stack.pop());
    }
    
    @Test
    void testPeek() {
        // TODO: Uncomment when implementation is complete
        // stack.push(1);
        // stack.push(2);
        // assertEquals(2, stack.peek());
        // assertEquals(2, stack.size());
    }
    
    @Test
    void testIsEmpty() {
        // TODO: Uncomment when implementation is complete
        // assertTrue(stack.isEmpty());
        // stack.push(1);
        // assertFalse(stack.isEmpty());
    }
    
    @Test
    void testSize() {
        // TODO: Uncomment when implementation is complete
        // assertEquals(0, stack.size());
        // stack.push(1);
        // stack.push(2);
        // assertEquals(2, stack.size());
        // stack.pop();
        // assertEquals(1, stack.size());
    }
    
    @Test
    void testPopEmptyStack() {
        // TODO: Uncomment when implementation is complete
        // assertThrows(java.util.EmptyStackException.class, () -> stack.pop());
    }
    
    @Test
    void testPeekEmptyStack() {
        // TODO: Uncomment when implementation is complete
        // assertThrows(java.util.EmptyStackException.class, () -> stack.peek());
    }
}
