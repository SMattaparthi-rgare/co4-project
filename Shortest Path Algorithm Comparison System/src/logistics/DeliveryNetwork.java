package logistics;

import core.Graph;

/**
 * DeliveryNetwork simulates a real-world logistics system
 * with warehouses, hubs, and customer delivery points.
 */
public class DeliveryNetwork {

    private Graph graph;

    /**
     * Constructor initializes an empty delivery network
     */
    public DeliveryNetwork(int numberOfLocations, boolean directed) {
        this.graph = new Graph(numberOfLocations, directed);
    }

    /**
     * Get underlying graph
     */
    public Graph getGraph() {
        return graph;
    }

    /**
     * Add a road/route between two locations
     * @param from source location
     * @param to destination location
     * @param distance cost/time/distance weight
     */
    public void addRoute(int from, int to, int distance) {
        graph.addEdge(from, to, distance);
    }

    /**
     * Builds a sample logistics network for testing
     * Example: warehouses → hubs → customers
     */
    public static DeliveryNetwork createSampleNetwork() {

        /*
         * Example structure:
         *
         * 0 = Warehouse A
         * 1 = Warehouse B
         * 2 = Hub 1
         * 3 = Hub 2
         * 4 = Customer 1
         * 5 = Customer 2
         */

        DeliveryNetwork network = new DeliveryNetwork(6, true);

        // Warehouse routes
        network.addRoute(0, 2, 4);
        network.addRoute(0, 3, 2);

        network.addRoute(1, 2, 5);
        network.addRoute(1, 3, 3);

        // Hub connections
        network.addRoute(2, 3, 1);

        // Hub to customers
        network.addRoute(2, 4, 7);
        network.addRoute(2, 5, 3);

        network.addRoute(3, 4, 4);
        network.addRoute(3, 5, 6);

        // Customer return routes (optional reverse logistics)
        network.addRoute(4, 1, 8);
        network.addRoute(5, 1, 2);

        return network;
    }

    /**
     * Print network structure (for debugging)
     */
    public void printNetwork() {
        graph.printGraph();
    }
}