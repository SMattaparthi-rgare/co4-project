package utils;

import core.Graph;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * InputLoader reads graph data from text files
 * and constructs Graph objects for algorithm testing.
 */
public class InputLoader {

    /**
     * Loads a graph from file
     *
     * File format:
     * First line: V E (vertices edges)
     * Next lines: u v w (edge from u to v with weight w)
     *
     * @param filePath path of input file
     * @param directed true if graph is directed
     * @return Graph object
     */
    public static Graph loadGraph(String filePath, boolean directed) {

        Graph graph = null;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line = br.readLine();
            if (line == null) {
                throw new RuntimeException("Empty input file");
            }

            String[] firstLine = line.trim().split("\\s+");

            int vertices = Integer.parseInt(firstLine[0]);
            int edges = Integer.parseInt(firstLine[1]);

            graph = new Graph(vertices, directed);

            int edgeCount = 0;

            while ((line = br.readLine()) != null && edgeCount < edges) {

                if (line.trim().isEmpty() || line.startsWith("#")) {
                    continue; // skip comments
                }

                String[] parts = line.trim().split("\\s+");

                int u = Integer.parseInt(parts[0]);
                int v = Integer.parseInt(parts[1]);
                int w = Integer.parseInt(parts[2]);

                graph.addEdge(u, v, w);

                edgeCount++;
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return graph;
    }

    /**
     * Loads graph with default assumption (undirected)
     */
    public static Graph loadGraph(String filePath) {
        return loadGraph(filePath, false);
    }
}