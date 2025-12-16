package com.dsa.algorithms.graph;

import com.dsa.data_structures.Graph;
import java.util.*;

/**
 * Dijkstra's Shortest Path Algorithm
 * Time Complexity: O((V + E) log V) with priority queue
 * Space Complexity: O(V)
 * 
 * TODO: Implement Dijkstra's algorithm
 * See wiki/Dijkstra.md for problem description and hints
 */
public class Dijkstra {
    
    /**
     * Finds the shortest path from source to all other vertices
     * @param graph the graph
     * @param source the source vertex
     * @return map of vertex to shortest distance from source
     */
    public Map<Integer, Integer> shortestPath(Graph graph, int source) {
        // TODO: Implement Dijkstra's algorithm using a priority queue
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Reconstructs the shortest path from source to destination
     * @param graph the graph
     * @param source the source vertex
     * @param destination the destination vertex
     * @return list representing the shortest path
     */
    public List<Integer> getPath(Graph graph, int source, int destination) {
        // TODO: Implement path reconstruction
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
