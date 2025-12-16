package com.dsa.algorithms.searching;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class BreadthFirstSearchTest {
    
    private Breadth_First_Search bfs;
    
    @BeforeEach
    void setUp() {
        bfs = new Breadth_First_Search();
    }
    
    @Test
    void testBFSSimpleGraph() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4));
        graph.put(3, Arrays.asList(5));
        graph.put(4, Arrays.asList());
        graph.put(5, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = bfs.bfs(graph, 1);
        // assertEquals(5, result.size());
        // assertEquals(1, result.get(0)); // Should start with 1
    }
    
    @Test
    void testBFSSingleNode() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> result = bfs.bfs(graph, 1);
        // assertEquals(1, result.size());
        // assertEquals(1, result.get(0));
    }
    
    @Test
    void testShortestPathExists() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4));
        graph.put(3, Arrays.asList(4));
        graph.put(4, Arrays.asList(5));
        graph.put(5, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> path = bfs.shortestPath(graph, 1, 5);
        // assertFalse(path.isEmpty());
        // assertEquals(1, path.get(0));
        // assertEquals(5, path.get(path.size() - 1));
    }
    
    @Test
    void testShortestPathNoPath() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2));
        graph.put(2, Arrays.asList());
        graph.put(3, Arrays.asList(4));
        graph.put(4, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> path = bfs.shortestPath(graph, 1, 4);
        // assertTrue(path.isEmpty());
    }
    
    @Test
    void testShortestPathSameNode() {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList());
        graph.put(3, Arrays.asList());
        
        // TODO: Uncomment when implementation is complete
        // List<Integer> path = bfs.shortestPath(graph, 1, 1);
        // assertEquals(1, path.size());
        // assertEquals(1, path.get(0));
    }
}
