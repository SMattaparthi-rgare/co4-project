package core;

import java.util.*;

/**
 * Graph representation using adjacency list.
 * Supports directed/undirected weighted graphs.
 */
public class Graph {

    private final int vertices;
    private final boolean directed;

    // adjacency list: node -> list of edges
    private final Map<Integer, List<Edge>> adjList;

    /**
     * Constructor
     * @param vertices number of vertices in graph
     * @param directed true if directed graph, false if undirected
     */
    public Graph(int vertices, boolean directed) {
        this.vertices = vertices;
        this.directed = directed;
        this.adjList = new HashMap<>();

        for (int i = 0; i < vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }
    }

    /**
     * Add edge to graph
     * @param source source node
     * @param destination destination node
     * @param weight edge weight
     */
    public void addEdge(int source, int destination, int weight) {
        Edge edge = new Edge(source, destination, weight);
        adjList.get(source).add(edge);

        // If undirected, add reverse edge too
        if (!directed) {
            Edge reverseEdge = new Edge(destination, source, weight);
            adjList.get(destination).add(reverseEdge);
        }
    }

    /**
     * Get neighbors of a node
     */
    public List<Edge> getNeighbors(int node) {
        return adjList.get(node);
    }

    /**
     * Get all adjacency list
     */
    public Map<Integer, List<Edge>> getAdjList() {
        return adjList;
    }

    /**
     * Number of vertices
     */
    public int getVertices() {
        return vertices;
    }

    /**
     * Check if graph is directed
     */
    public boolean isDirected() {
        return directed;
    }

    /**
     * Print graph (for debugging)
     */
    public void printGraph() {
        for (int node : adjList.keySet()) {
            System.out.print(node + " -> ");
            for (Edge edge : adjList.get(node)) {
                System.out.print("(" + edge.getDestination() + ", w=" + edge.getWeight() + ") ");
            }
            System.out.println();
        }
    }
}