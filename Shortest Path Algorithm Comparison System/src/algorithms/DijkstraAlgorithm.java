package algorithms;

import core.Edge;
import core.Graph;

import java.util.*;

/**
 * Dijkstra's Algorithm for Single Source Shortest Path
 * Works only with non-negative edge weights.
 */
public class DijkstraAlgorithm {

    private final Graph graph;

    public DijkstraAlgorithm(Graph graph) {
        this.graph = graph;
    }

    /**
     * Computes shortest paths from source to all nodes
     *
     * @param source starting node
     * @return map of node -> shortest distance
     */
    public Map<Integer, Integer> shortestPath(int source) {

        // Distance map
        Map<Integer, Integer> distance = new HashMap<>();

        // Parent map (for path reconstruction)
        Map<Integer, Integer> parent = new HashMap<>();

        // Priority queue: (distance, node)
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        // Initialize distances
        for (int i = 0; i < graph.getVertices(); i++) {
            distance.put(i, Integer.MAX_VALUE);
        }

        distance.put(source, 0);
        pq.add(new int[]{0, source});
        parent.put(source, -1);

        while (!pq.isEmpty()) {

            int[] current = pq.poll();
            int currentDist = current[0];
            int currentNode = current[1];

            // Skip outdated entries
            if (currentDist > distance.get(currentNode)) {
                continue;
            }

            // Explore neighbors
            for (Edge edge : graph.getNeighbors(currentNode)) {

                int neighbor = edge.getDestination();
                int newDist = distance.get(currentNode) + edge.getWeight();

                if (newDist < distance.get(neighbor)) {
                    distance.put(neighbor, newDist);
                    parent.put(neighbor, currentNode);
                    pq.add(new int[]{newDist, neighbor});
                }
            }
        }

        return distance;
    }

    /**
     * Reconstruct shortest path from source to destination
     */
    public List<Integer> getPath(int source, int destination) {

        Map<Integer, Integer> distance = new HashMap<>();
        Map<Integer, Integer> parent = new HashMap<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        for (int i = 0; i < graph.getVertices(); i++) {
            distance.put(i, Integer.MAX_VALUE);
        }

        distance.put(source, 0);
        pq.add(new int[]{0, source});
        parent.put(source, -1);

        while (!pq.isEmpty()) {

            int[] current = pq.poll();
            int currentDist = current[0];
            int currentNode = current[1];

            if (currentDist > distance.get(currentNode)) continue;

            for (Edge edge : graph.getNeighbors(currentNode)) {

                int neighbor = edge.getDestination();
                int newDist = distance.get(currentNode) + edge.getWeight();

                if (newDist < distance.get(neighbor)) {
                    distance.put(neighbor, newDist);
                    parent.put(neighbor, currentNode);
                    pq.add(new int[]{newDist, neighbor});
                }
            }
        }

        // Reconstruct path
        List<Integer> path = new ArrayList<>();
        Integer current = destination;

        if (!parent.containsKey(destination)) {
            return path; // no path exists
        }

        while (current != -1) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);
        return path;
    }
}