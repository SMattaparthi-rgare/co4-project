package core;

/**
 * Represents a node (vertex) in the graph.
 * Useful for routing, logistics hubs, or city representation.
 */
public class Node {

    private final int id;
    private String name;

    /**
     * Constructor with only ID
     * (useful for simple graph algorithms)
     */
    public Node(int id) {
        this.id = id;
        this.name = "Node-" + id;
    }

    /**
     * Constructor with ID and name
     * (useful for logistics / real-world mapping)
     */
    public Node(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Get node ID
     */
    public int getId() {
        return id;
    }

    /**
     * Get node name
     */
    public String getName() {
        return name;
    }

    /**
     * Set/Update node name
     */
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Node)) return false;
        Node other = (Node) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}