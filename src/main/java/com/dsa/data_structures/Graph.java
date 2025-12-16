package com.dsa.data_structures;

import java.util.*;

/**
 * Graph Implementation (Adjacency List)
 * Time Complexity: O(V + E) for most operations
 * Space Complexity: O(V + E)
 * 
 * TODO: Implement a graph data structure
 * See wiki/Graph.md for problem description and hints
 */
public class Graph {
    private Map<Integer, List<Edge>> adjacencyList;
    private boolean isDirected;
    
    public static class Edge {
        int destination;
        int weight;
        
        public Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
        
        public Edge(int destination) {
            this(destination, 1);
        }
    }
    
    public Graph(boolean isDirected) {
        this.adjacencyList = new HashMap<>();
        this.isDirected = isDirected;
    }
    
    /**
     * Adds a vertex to the graph
     * @param vertex the vertex to add
     */
    public void addVertex(int vertex) {
        // TODO: Implement addVertex
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds an edge between two vertices
     * @param source the source vertex
     * @param destination the destination vertex
     * @param weight the edge weight
     */
    public void addEdge(int source, int destination, int weight) {
        // TODO: Implement addEdge (consider directed/undirected)
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Adds an unweighted edge
     * @param source the source vertex
     * @param destination the destination vertex
     */
    public void addEdge(int source, int destination) {
        addEdge(source, destination, 1);
    }
    
    /**
     * Removes an edge between two vertices
     * @param source the source vertex
     * @param destination the destination vertex
     */
    public void removeEdge(int source, int destination) {
        // TODO: Implement removeEdge
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Gets all neighbors of a vertex
     * @param vertex the vertex
     * @return list of edges from this vertex
     */
    public List<Edge> getNeighbors(int vertex) {
        // TODO: Implement getNeighbors
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Checks if there's an edge between two vertices
     * @param source the source vertex
     * @param destination the destination vertex
     * @return true if edge exists, false otherwise
     */
    public boolean hasEdge(int source, int destination) {
        // TODO: Implement hasEdge
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Returns all vertices in the graph
     * @return set of all vertices
     */
    public Set<Integer> getAllVertices() {
        return adjacencyList.keySet();
    }
    
    /**
     * Returns the adjacency list representation
     * @return the adjacency list
     */
    public Map<Integer, List<Integer>> getAdjacencyList() {
        Map<Integer, List<Integer>> result = new HashMap<>();
        for (Map.Entry<Integer, List<Edge>> entry : adjacencyList.entrySet()) {
            List<Integer> neighbors = new ArrayList<>();
            for (Edge edge : entry.getValue()) {
                neighbors.add(edge.destination);
            }
            result.put(entry.getKey(), neighbors);
        }
        return result;
    }
}
