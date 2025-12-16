package com.dsa.algorithms.searching;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class DepthFirstSearchTest {
    
    private Depth_First_Search dfs;
    
    @BeforeEach
    void setUp() {
        dfs = new Depth_First_Search();
    }
    
    @Test
    void testDFSSimpleGraph() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4));
        graph.put(3, Arrays.asList(5));
        graph.put(4, Arrays.asList());
        graph.put(5, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = dfs.dfs(graph, 1);
        // assertEquals(5, result.size());
        // assertTrue(result.contains(1));
        // assertTrue(result.contains(2));
        // assertTrue(result.contains(3));
        // assertTrue(result.contains(4));
        // assertTrue(result.contains(5));
    }
    
    @Test
    void testDFSRecursiveSimpleGraph() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4));
        graph.put(3, Arrays.asList(5));
        graph.put(4, Arrays.asList());
        graph.put(5, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = dfs.dfsRecursive(graph, 1);
        // assertEquals(5, result.size());
    }
    
    @Test
    void testDFSSingleNode() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = dfs.dfs(graph, 1);
        // assertEquals(1, result.size());
        // assertEquals(1, result.get(0));
    }
    
    @Test
    void testDFSDisconnectedGraph() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2));
        graph.put(2, Arrays.asList());
        graph.put(3, Arrays.asList(4));
        graph.put(4, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = dfs.dfs(graph, 1);
        // assertEquals(2, result.size());
        // Should only visit nodes reachable from 1
    }
    
    @Test
    void testDFSCyclicGraph() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2));
        graph.put(2, Arrays.asList(3));
        graph.put(3, Arrays.asList(1, 4));
        graph.put(4, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = dfs.dfs(graph, 1);
        // assertEquals(4, result.size());
        // Should visit each node exactly once despite cycle
    }
}
