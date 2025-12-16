package com.dsa.algorithms.searching;

import java.util.*;

/**
 * Depth First Search Algorithm
 * Time Complexity: O(V + E) where V is vertices and E is edges
 * Space Complexity: O(V)
 * 
 * TODO: Implement DFS for graph traversal
 * See wiki/DepthFirstSearch.md for problem description and hints
 */
public class Depth_First_Search {
    
    /**
     * Performs DFS traversal starting from a given node
     * @param graph adjacency list representation of the graph
     * @param start starting node
     * @return list of nodes in DFS order
     */
    public List<Integer> dfs(Map<Integer, List<Integer>> graph, int start) {
        // TODO: Implement iterative DFS using a stack
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    /**
     * Performs DFS traversal recursively
     * @param graph adjacency list representation of the graph
     * @param start starting node
     * @return list of nodes in DFS order
     */
    public List<Integer> dfsRecursive(Map<Integer, List<Integer>> graph, int start) {
        // TODO: Implement recursive DFS
        List<Integer> result = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsRecursiveHelper(graph, start, visited, result);
        return result;
    }
    
    private void dfsRecursiveHelper(Map<Integer, List<Integer>> graph, int node, 
                                      Set<Integer> visited, List<Integer> result) {
        // TODO: Implement the recursive helper method
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
