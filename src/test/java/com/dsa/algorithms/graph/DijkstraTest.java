package com.dsa.algorithms.graph;

import com.dsa.data_structures.Graph;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

class DijkstraTest {
    
    private Dijkstra dijkstra;
    
    @BeforeEach
    void setUp() {
        dijkstra = new Dijkstra();
    }
    
    @Test
    void testShortestPathSimpleGraph() {
        // TODO: Uncomment when implementation is complete
        // Graph graph = new Graph(false);
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addVertex(3);
        // graph.addVertex(4);
        // graph.addEdge(1, 2, 1);
        // graph.addEdge(1, 3, 4);
        // graph.addEdge(2, 3, 2);
        // graph.addEdge(2, 4, 5);
        // graph.addEdge(3, 4, 1);
        // 
        // Map<Integer, Integer> distances = dijkstra.shortestPath(graph, 1);
        // assertEquals(0, distances.get(1));
        // assertEquals(1, distances.get(2));
        // assertEquals(3, distances.get(3));
        // assertEquals(4, distances.get(4));
    }
    
    @Test
    void testGetPath() {
        // TODO: Uncomment when implementation is complete
        // Graph graph = new Graph(false);
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addVertex(3);
        // graph.addEdge(1, 2, 1);
        // graph.addEdge(2, 3, 1);
        // 
        // List<Integer> path = dijkstra.getPath(graph, 1, 3);
        // assertEquals(Arrays.asList(1, 2, 3), path);
    }
    
    @Test
    void testUnreachableVertex() {
        // TODO: Uncomment when implementation is complete
        // Graph graph = new Graph(false);
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addVertex(3);
        // graph.addEdge(1, 2, 1);
        // // 3 is isolated
        // 
        // Map<Integer, Integer> distances = dijkstra.shortestPath(graph, 1);
        // assertEquals(Integer.MAX_VALUE, distances.getOrDefault(3, Integer.MAX_VALUE));
    }
}
