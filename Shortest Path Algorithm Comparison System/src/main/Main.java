package main;

import analysis.AlgorithmComparator;
import core.Graph;
import java.util.Arrays;
import java.util.List;
import logistics.DeliveryNetwork;
import logistics.RoutePlanner;
import utils.Printer;

/**
 * Main entry point for SmartRouteX system
 * Demonstrates shortest path algorithms in logistics routing.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("\n====================================");
        System.out.println(" SMARTROUTEX: LOGISTICS ROUTING SYSTEM");
        System.out.println("====================================\n");

        /**
         * OPTION 1: Load predefined logistics network
         */
        DeliveryNetwork network = DeliveryNetwork.createSampleNetwork();
        Graph graph = network.getGraph();

        /**
         * OPTION 2 (alternative): Generate random graph
         *
         * Graph graph = GraphGenerator.generateLogisticsGraph();
         */

        /**
         * OPTION 3 (file input):
         *
         * Graph graph = InputLoader.loadGraph("data/logistics_network.txt", true);
         */

        // Print graph structure
        Printer.printGraph(graph);

        // Create Route Planner
        RoutePlanner planner = new RoutePlanner(graph);

        int source = 0;      // Warehouse A
        int destination = 5; // Customer node

        System.out.println("Source: " + source);
        System.out.println("Destination: " + destination + "\n");

        // ---------------- ROUTE PLANNING ----------------

        System.out.println("===== ROUTE PLANNING (AUTO MODE) =====");
        List<Integer> route = planner.findRoute(source, destination, RoutePlanner.Strategy.AUTO);
        planner.printRoute(route);

        // ---------------- COMPARISON ----------------

        AlgorithmComparator comparator = new AlgorithmComparator(graph);

        comparator.compare(source, destination);

        // ---------------- MULTI-TEST BENCHMARK ----------------

        System.out.println("\n===== MULTI TEST BENCHMARK =====");

        List<int[]> testCases = Arrays.asList(
                new int[]{0, 4},
                new int[]{1, 5},
                new int[]{0, 3}
        );

        comparator.runMultipleTests(testCases);

        System.out.println("\n====================================");
        System.out.println(" SYSTEM EXECUTION COMPLETED");
        System.out.println("====================================\n");
    }
}