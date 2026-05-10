package core;

/**
 * Represents a weighted edge in a graph.
 * Used in adjacency list representation.
 */
public class Edge {

    private final int source;
    private final int destination;
    private final int weight;

    /**
     * Constructor to create an edge
     *
     * @param source      starting node
     * @param destination ending node
     * @param weight      edge weight (distance, cost, time, etc.)
     */
    public Edge(int source, int destination, int weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    /**
     * Get source node
     */
    public int getSource() {
        return source;
    }

    /**
     * Get destination node
     */
    public int getDestination() {
        return destination;
    }

    /**
     * Get edge weight
     */
    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return source + " -> " + destination + " (weight: " + weight + ")";
    }
}