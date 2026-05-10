package logistics;

import algorithms.BellmanFordAlgorithm;
import algorithms.DijkstraAlgorithm;
import algorithms.FloydWarshallAlgorithm;
import core.Graph;

import java.util.*;

/**
 * RoutePlanner simulates real-world logistics routing.
 * It selects the best shortest-path algorithm based on graph conditions.
 */
public class RoutePlanner {

    private final Graph graph;

    private final DijkstraAlgorithm dijkstra;
    private final BellmanFordAlgorithm bellmanFord;
    private final FloydWarshallAlgorithm floydWarshall;

    public RoutePlanner(Graph graph) {
        this.graph = graph;
        this.dijkstra = new DijkstraAlgorithm(graph);
        this.bellmanFord = new BellmanFordAlgorithm(graph);
        this.floydWarshall = new FloydWarshallAlgorithm(graph);

        // Precompute Floyd-Warshall (for all-pairs use cases)
        this.floydWarshall.computeShortestPaths();
    }

    /**
     * Route strategy types
     */
    public enum Strategy {
        DIJKSTRA,
        BELLMAN_FORD,
        FLOYD_WARSHALL,
        AUTO
    }

    /**
     * Main routing method for logistics system
     */
    public List<Integer> findRoute(int source, int destination, Strategy strategy) {

        switch (strategy) {

            case DIJKSTRA:
                return dijkstra.getPath(source, destination);

            case BELLMAN_FORD:
                BellmanFordAlgorithm.Result result = bellmanFord.shortestPath(source);
                if (result.hasNegativeCycle) {
                    throw new RuntimeException("Negative cycle detected! Route invalid.");
                }
                return bellmanFord.getPath(source, destination, result.parent);

            case FLOYD_WARSHALL:
                return floydWarshall.getPath(source, destination);

            case AUTO:
            default:
                return autoSelect(source, destination);
        }
    }

    /**
     * Automatically selects best algorithm based on graph properties
     */
    private List<Integer> autoSelect(int source, int destination) {

        boolean hasNegativeEdges = checkNegativeEdges();
        int vertices = graph.getVertices();

        // Heuristic decision logic

        // Case 1: Negative edges exist → Bellman-Ford
        if (hasNegativeEdges) {
            BellmanFordAlgorithm.Result result = bellmanFord.shortestPath(source);
            if (result.hasNegativeCycle) {
                throw new RuntimeException("Negative cycle detected in logistics network!");
            }
            return bellmanFord.getPath(source, destination, result.parent);
        }

        // Case 2: Small dense graph → Floyd-Warshall
        if (vertices <= 50) {
            return floydWarshall.getPath(source, destination);
        }

        // Case 3: Default → Dijkstra (best performance)
        return dijkstra.getPath(source, destination);
    }

    /**
     * Checks if graph contains negative edge weights
     */
    private boolean checkNegativeEdges() {

        for (int u = 0; u < graph.getVertices(); u++) {
            for (var edge : graph.getNeighbors(u)) {
                if (edge.getWeight() < 0) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Utility method for logistics display
     */
    public void printRoute(List<Integer> path) {

        if (path == null || path.isEmpty()) {
            System.out.println("No route found.");
            return;
        }

        System.out.print("Route: ");
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i < path.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}