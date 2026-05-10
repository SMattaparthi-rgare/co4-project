package utils;

import core.Edge;
import core.Graph;

import java.util.List;
import java.util.Map;

/**
 * Printer utility for displaying graphs,
 * paths, and algorithm results in a clean format.
 */
public class Printer {

    /**
     * Prints the graph in adjacency list format
     */
    public static void printGraph(Graph graph) {

        System.out.println("\n===== GRAPH STRUCTURE =====\n");

        Map<Integer, List<Edge>> adjList = graph.getAdjList();

        for (int node : adjList.keySet()) {

            System.out.print(node + " -> ");

            for (Edge edge : adjList.get(node)) {
                System.out.print("(" + edge.getDestination() +
                        ", w=" + edge.getWeight() + ") ");
            }

            System.out.println();
        }

        System.out.println("\n===========================\n");
    }

    /**
     * Prints a path in readable format
     */
    public static void printPath(List<Integer> path) {

        if (path == null || path.isEmpty()) {
            System.out.println("No path found.");
            return;
        }

        System.out.print("Path: ");

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));

            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();
    }

    /**
     * Prints distance map (used for Dijkstra / Bellman-Ford)
     */
    public static void printDistanceMap(Map<Integer, Integer> distance) {

        System.out.println("\n===== DISTANCES =====\n");

        for (Map.Entry<Integer, Integer> entry : distance.entrySet()) {

            int value = entry.getValue();

            if (value == Integer.MAX_VALUE) {
                System.out.println("Node " + entry.getKey() + " : INF");
            } else {
                System.out.println("Node " + entry.getKey() + " : " + value);
            }
        }

        System.out.println("\n======================\n");
    }

    /**
     * Prints algorithm result summary
     */
    public static void printResult(String algorithm, long timeNs) {

        System.out.println("\n===== " + algorithm.toUpperCase() + " RESULT =====");
        System.out.println("Execution Time: " + timeNs + " ns");
        System.out.println("====================================\n");
    }

    /**
     * Prints comparison summary
     */
    public static void printComparison(long dijkstra, long bellmanFord, long floydWarshall) {

        System.out.println("\n===== ALGORITHM COMPARISON =====\n");

        System.out.println("Dijkstra       : " + dijkstra + " ns");
        System.out.println("Bellman-Ford   : " + bellmanFord + " ns");
        System.out.println("Floyd-Warshall : " + floydWarshall + " ns");

        System.out.println("\nFastest: " + getFastest(dijkstra, bellmanFord, floydWarshall));

        System.out.println("\n===============================\n");
    }

    /**
     * Finds fastest algorithm
     */
    private static String getFastest(long d, long b, long f) {

        if (d <= b && d <= f) return "Dijkstra";
        if (b <= d && b <= f) return "Bellman-Ford";
        return "Floyd-Warshall";
    }
}