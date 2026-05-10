package algorithms;

import core.Edge;
import core.Graph;

import java.util.*;

/**
 * Bellman-Ford Algorithm for Single Source Shortest Path.
 * Handles negative weights and detects negative cycles.
 */
public class BellmanFordAlgorithm {

    private final Graph graph;

    public BellmanFordAlgorithm(Graph graph) {
        this.graph = graph;
    }

    /**
     * Result container for Bellman-Ford output
     */
    public static class Result {
        public Map<Integer, Integer> distance;
        public Map<Integer, Integer> parent;
        public boolean hasNegativeCycle;

        public Result(Map<Integer, Integer> distance, Map<Integer, Integer> parent, boolean hasNegativeCycle) {
            this.distance = distance;
            this.parent = parent;
            this.hasNegativeCycle = hasNegativeCycle;
        }
    }

    /**
     * Runs Bellman-Ford from a source node
     */
    public Result shortestPath(int source) {

        int V = graph.getVertices();

        Map<Integer, Integer> distance = new HashMap<>();
        Map<Integer, Integer> parent = new HashMap<>();

        // Step 1: Initialize distances
        for (int i = 0; i < V; i++) {
            distance.put(i, Integer.MAX_VALUE);
            parent.put(i, -1);
        }

        distance.put(source, 0);

        // Step 2: Relax edges (V - 1) times
        for (int i = 1; i < V; i++) {

            boolean updated = false;

            for (int u = 0; u < V; u++) {
                for (Edge edge : graph.getNeighbors(u)) {

                    int v = edge.getDestination();
                    int weight = edge.getWeight();

                    if (distance.get(u) != Integer.MAX_VALUE &&
                            distance.get(u) + weight < distance.get(v)) {

                        distance.put(v, distance.get(u) + weight);
                        parent.put(v, u);
                        updated = true;
                    }
                }
            }

            // Optimization: stop if no update
            if (!updated) break;
        }

        // Step 3: Check for negative cycle
        boolean hasNegativeCycle = false;

        for (int u = 0; u < V; u++) {
            for (Edge edge : graph.getNeighbors(u)) {

                int v = edge.getDestination();
                int weight = edge.getWeight();

                if (distance.get(u) != Integer.MAX_VALUE &&
                        distance.get(u) + weight < distance.get(v)) {
                    hasNegativeCycle = true;
                    break;
                }
            }
            if (hasNegativeCycle) break;
        }

        return new Result(distance, parent, hasNegativeCycle);
    }

    /**
     * Reconstruct path from source to destination
     */
    public List<Integer> getPath(int source, int destination, Map<Integer, Integer> parent) {

        List<Integer> path = new ArrayList<>();
        Integer current = destination;

        while (current != -1) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        // If path doesn't start from source, it's invalid
        if (path.isEmpty() || path.get(0) != source) {
            return new ArrayList<>();
        }

        return path;
    }
}