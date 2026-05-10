package algorithms;

import core.Graph;

import java.util.*;

/**
 * Floyd-Warshall Algorithm for All-Pairs Shortest Paths
 * Suitable for dense graphs and full network optimization.
 */
public class FloydWarshallAlgorithm {

    private final Graph graph;

    private int[][] dist;
    private int[][] next;

    private static final int INF = 1_000_000_000;

    public FloydWarshallAlgorithm(Graph graph) {
        this.graph = graph;
    }

    /**
     * Runs Floyd-Warshall algorithm
     */
    public void computeShortestPaths() {

        int V = graph.getVertices();

        dist = new int[V][V];
        next = new int[V][V];

        // Step 1: Initialize matrices
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (i == j) {
                    dist[i][j] = 0;
                } else {
                    dist[i][j] = INF;
                }

                next[i][j] = -1;
            }
        }

        // Step 2: Fill graph edges
        for (int u = 0; u < V; u++) {
            for (var edge : graph.getNeighbors(u)) {

                int v = edge.getDestination();
                int w = edge.getWeight();

                dist[u][v] = w;
                next[u][v] = v;
            }
        }

        // Step 3: Main Floyd-Warshall logic
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    if (dist[i][k] == INF || dist[k][j] == INF) continue;

                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
    }

    /**
     * Check if negative cycle exists
     */
    public boolean hasNegativeCycle() {

        int V = graph.getVertices();

        for (int i = 0; i < V; i++) {
            if (dist[i][i] < 0) {
                return true;
            }
        }

        return false;
    }

    /**
     * Get shortest distance between two nodes
     */
    public int getDistance(int source, int destination) {
        return dist[source][destination];
    }

    /**
     * Reconstruct shortest path from source to destination
     */
    public List<Integer> getPath(int source, int destination) {

        List<Integer> path = new ArrayList<>();

        if (next[source][destination] == -1) {
            return path; // no path exists
        }

        int current = source;
        path.add(current);

        while (current != destination) {
            current = next[current][destination];

            if (current == -1) {
                return new ArrayList<>();
            }

            path.add(current);
        }

        return path;
    }

    /**
     * Print distance matrix (for debugging / analysis)
     */
    public void printDistanceMatrix() {

        int V = graph.getVertices();

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (dist[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(dist[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}