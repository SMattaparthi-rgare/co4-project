# SmartRouteX: Shortest Path Algorithm Comparison System

## 1. Project Overview

SmartRouteX is a Java-based graph analytics and logistics routing system designed to compare and analyze three fundamental shortest path algorithms:

- Dijkstra’s Algorithm
- Bellman-Ford Algorithm
- Floyd-Warshall Algorithm

The system simulates real-world logistics networks involving warehouses, hubs, distribution centers, and customer locations. It evaluates algorithm correctness, performance, and applicability under different graph conditions.

---

## 2. Objectives

- Implement and compare major shortest path algorithms
- Analyze performance under different graph types:
  - Weighted graphs
  - Directed / Undirected graphs
  - Graphs with negative edges
- Simulate real-world logistics routing scenarios
- Measure execution time and correctness
- Identify best algorithm for specific use cases

---

## 3. System Architecture

### Core Modules
core/
Graph.java
Edge.java
Node.java

algorithms/
DijkstraAlgorithm.java
BellmanFordAlgorithm.java
FloydWarshallAlgorithm.java

logistics/
DeliveryNetwork.java
RoutePlanner.java

analysis/
AlgorithmComparator.java
PerformanceMetrics.java

utils/
InputLoader.java
GraphGenerator.java
Printer.java

main/
Main.java



---

## 4. Workflow

### Step 1: Graph Creation
Graphs are created using:
- File input (`InputLoader`)
- Random generation (`GraphGenerator`)
- Predefined logistics network (`DeliveryNetwork`)

---

### Step 2: Algorithm Execution

- Dijkstra → Fast shortest path (no negative weights)
- Bellman-Ford → Handles negative weights + cycle detection
- Floyd-Warshall → All-pairs shortest path computation

---

### Step 3: Route Planning

RoutePlanner selects the best algorithm dynamically based on:
- Graph size
- Presence of negative edges
- Network density

---

### Step 4: Performance Analysis

AlgorithmComparator measures:
- Execution time (nanoseconds)
- Path correctness
- Scalability across graph sizes

---

## 5. Input Format

Graph input files follow this format:

V E
u v w
u v w
...


Where:
- V = number of vertices
- E = number of edges
- u = source node
- v = destination node
- w = weight (distance/cost/time)

---

## 6. Output Files

The system generates:

- dijkstra_results.txt
- bellman_ford_results.txt
- floyd_warshall_results.txt
- comparison_report.txt

---

## 7. Algorithm Analysis

| Algorithm        | Type            | Complexity   | Negative Weights | Best Use Case |
|------------------|----------------|--------------|------------------|---------------|
| Dijkstra         | Single-source   | O(E log V)   | No               | Real-time routing |
| Bellman-Ford     | Single-source   | O(VE)        | Yes              | Cost-sensitive routing |
| Floyd-Warshall   | All-pairs       | O(V³)        | Yes              | Full network analysis |

---

## 8. Logistics Case Study

The system models a supply chain network:

- Warehouses → Distribution hubs → Customer zones
- Edge weights represent:
  - Distance (km)
  - Cost (₹)
  - Time (minutes)

Use cases:
- Delivery optimization
- Route cost minimization
- Supply chain planning

---

## 9. Key Features

- Modular Java architecture
- Multiple graph input methods
- Algorithm benchmarking system
- Negative cycle detection
- Route reconstruction
- Performance comparison engine

---

## 10. Limitations

- Floyd-Warshall is not scalable for large graphs
- Bellman-Ford is slower for real-time systems
- Dijkstra cannot handle negative weights

---

## 11. Future Enhancements

- GUI-based route visualization
- Real-time traffic simulation
- Geo-coordinates integration
- Cloud-based logistics optimization
- Machine learning-based route prediction

---

## 12. Conclusion

SmartRouteX demonstrates how classical graph algorithms can be applied to real-world logistics systems. The project highlights trade-offs between speed, correctness, and scalability, helping determine the most suitable algorithm based on system requirements.

---