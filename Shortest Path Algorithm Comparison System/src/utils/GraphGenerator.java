package utils;

import core.Graph;

import java.util.Random;

/**
 * GraphGenerator creates random graphs for testing
 * shortest path algorithms under different conditions.
 */
public class GraphGenerator {

    private static final Random random = new Random();

    /**
     * Generates a random weighted graph
     *
     * @param vertices number of nodes
     * @param edges number of edges
     * @param directed true for directed graph
     * @param allowNegativeWeights true if negative edges are allowed
     * @return generated Graph
     */
    public static Graph generateRandomGraph(int vertices, int edges,
                                            boolean directed,
                                            boolean allowNegativeWeights) {

        Graph graph = new Graph(vertices, directed);

        for (int i = 0; i < edges; i++) {

            int u = random.nextInt(vertices);
            int v = random.nextInt(vertices);

            // avoid self-loop mostly
            if (u == v) {
                continue;
            }

            int weight = generateWeight(allowNegativeWeights);

            graph.addEdge(u, v, weight);
        }

        return graph;
    }

    /**
     * Generates a sparse graph (good for Dijkstra testing)
     */
    public static Graph generateSparseGraph(int vertices, boolean directed) {

        int edges = vertices * 2; // low density
        return generateRandomGraph(vertices, edges, directed, false);
    }

    /**
     * Generates a dense graph (good for Floyd-Warshall)
     */
    public static Graph generateDenseGraph(int vertices, boolean directed) {

        int edges = vertices * (vertices - 1) / 2;
        return generateRandomGraph(vertices, edges, directed, false);
    }

    /**
     * Generates a graph with negative weights (for Bellman-Ford)
     */
    public static Graph generateGraphWithNegativeEdges(int vertices, int edges, boolean directed) {

        return generateRandomGraph(vertices, edges, directed, true);
    }

    /**
     * Generates a controlled logistics-style graph
     * (warehouse → hub → customer pattern)
     */
    public static Graph generateLogisticsGraph() {

        int vertices = 8;
        Graph graph = new Graph(vertices, true);

        // Warehouses (0,1)
        graph.addEdge(0, 2, 5);
        graph.addEdge(1, 3, 6);

        // Hubs (2,3,4)
        graph.addEdge(2, 4, 2);
        graph.addEdge(3, 4, 3);
        graph.addEdge(2, 5, 4);

        // Hub connections
        graph.addEdge(4, 6, 7);
        graph.addEdge(5, 6, 3);

        // Customers
        graph.addEdge(6, 7, 1);

        return graph;
    }

    /**
     * Helper method to generate weights
     */
    private static int generateWeight(boolean allowNegative) {

        if (allowNegative) {
            return random.nextInt(20) - 5; // -5 to 14
        } else {
            return random.nextInt(20) + 1; // 1 to 20
        }
    }
}