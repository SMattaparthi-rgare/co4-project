package analysis;

import algorithms.BellmanFordAlgorithm;
import algorithms.DijkstraAlgorithm;
import algorithms.FloydWarshallAlgorithm;
import core.Graph;

import java.util.*;

/**
 * AlgorithmComparator benchmarks Dijkstra, Bellman-Ford,
 * and Floyd-Warshall on the same graph.
 */
public class AlgorithmComparator {

    private final Graph graph;

    public AlgorithmComparator(Graph graph) {
        this.graph = graph;
    }

    /**
     * Runs full comparison for a given source node
     */
    public void compare(int source, int destination) {

        System.out.println("\n===== SHORTEST PATH ALGORITHM COMPARISON =====\n");

        // ---------------- Dijkstra ----------------
        long start = System.nanoTime();

        DijkstraAlgorithm dijkstra = new DijkstraAlgorithm(graph);
        List<Integer> dijkstraPath = dijkstra.getPath(source, destination);

        long end = System.nanoTime();
        long dijkstraTime = end - start;

        System.out.println("Dijkstra Path: " + dijkstraPath);
        System.out.println("Dijkstra Time (ns): " + dijkstraTime);

        // ---------------- Bellman-Ford ----------------
        start = System.nanoTime();

        BellmanFordAlgorithm bf = new BellmanFordAlgorithm(graph);
        BellmanFordAlgorithm.Result result = bf.shortestPath(source);

        List<Integer> bfPath = bf.getPath(source, destination, result.parent);

        end = System.nanoTime();
        long bfTime = end - start;

        System.out.println("\nBellman-Ford Path: " + bfPath);
        System.out.println("Negative Cycle: " + result.hasNegativeCycle);
        System.out.println("Bellman-Ford Time (ns): " + bfTime);

        // ---------------- Floyd-Warshall ----------------
        start = System.nanoTime();

        FloydWarshallAlgorithm fw = new FloydWarshallAlgorithm(graph);
        fw.computeShortestPaths();

        List<Integer> fwPath = fw.getPath(source, destination);

        end = System.nanoTime();
        long fwTime = end - start;

        System.out.println("\nFloyd-Warshall Path: " + fwPath);
        System.out.println("Floyd-Warshall Time (ns): " + fwTime);

        // ---------------- Summary ----------------
        System.out.println("\n========== PERFORMANCE SUMMARY ==========");
        System.out.println("Dijkstra       : " + dijkstraTime + " ns");
        System.out.println("Bellman-Ford   : " + bfTime + " ns");
        System.out.println("Floyd-Warshall : " + fwTime + " ns");

        System.out.println("\nFastest Algorithm: " + getFastest(dijkstraTime, bfTime, fwTime));
        System.out.println("========================================\n");
    }

    /**
     * Determines fastest algorithm
     */
    private String getFastest(long d, long b, long f) {

        if (d <= b && d <= f) return "Dijkstra";
        if (b <= d && b <= f) return "Bellman-Ford";
        return "Floyd-Warshall";
    }

    /**
     * Runs multiple test cases for benchmarking
     */
    public void runMultipleTests(List<int[]> testCases) {

        for (int i = 0; i < testCases.size(); i++) {

            int[] test = testCases.get(i);

            System.out.println("\n######## Test Case " + (i + 1) + " ########");
            compare(test[0], test[1]);
        }
    }
}