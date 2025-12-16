package com.dsa.data_structures;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class GraphTest {
    
    private Graph graph;
    
    @BeforeEach
    void setUp() {
        graph = new Graph(false); // undirected graph
    }
    
    @Test
    void testAddVertex() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // assertTrue(graph.getAllVertices().contains(1));
        // assertTrue(graph.getAllVertices().contains(2));
    }
    
    @Test
    void testAddEdge() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addEdge(1, 2);
        // assertTrue(graph.hasEdge(1, 2));
    }
    
    @Test
    void testAddWeightedEdge() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addEdge(1, 2, 5);
        // assertTrue(graph.hasEdge(1, 2));
    }
    
    @Test
    void testUndirectedGraph() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addEdge(1, 2);
        // assertTrue(graph.hasEdge(1, 2));
        // assertTrue(graph.hasEdge(2, 1)); // Should be bidirectional
    }
    
    @Test
    void testDirectedGraph() {
        // TODO: Uncomment when implementation is complete
        // Graph directedGraph = new Graph(true);
        // directedGraph.addVertex(1);
        // directedGraph.addVertex(2);
        // directedGraph.addEdge(1, 2);
        // assertTrue(directedGraph.hasEdge(1, 2));
        // assertFalse(directedGraph.hasEdge(2, 1)); // Should be one-way only
    }
    
    @Test
    void testRemoveEdge() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addEdge(1, 2);
        // assertTrue(graph.hasEdge(1, 2));
        // graph.removeEdge(1, 2);
        // assertFalse(graph.hasEdge(1, 2));
    }
    
    @Test
    void testGetNeighbors() {
        // TODO: Uncomment when implementation is complete
        // graph.addVertex(1);
        // graph.addVertex(2);
        // graph.addVertex(3);
        // graph.addEdge(1, 2);
        // graph.addEdge(1, 3);
        // var neighbors = graph.getNeighbors(1);
        // assertEquals(2, neighbors.size());
    }
}
