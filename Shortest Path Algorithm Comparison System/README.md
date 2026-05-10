# 🚀 SmartRouteX: Shortest Path Algorithm Comparison System

A Java-based graph analytics and logistics routing system that implements and compares three fundamental shortest path algorithms:

- Dijkstra’s Algorithm  
- Bellman-Ford Algorithm  
- Floyd-Warshall Algorithm  

The project simulates real-world logistics networks and evaluates algorithm performance, correctness, and applicability.

---

## 📦 Project Overview

SmartRouteX models a **logistics delivery system** with:

- Warehouses  
- Distribution hubs  
- Customer locations  
- Weighted routes (distance / cost / time)

It helps analyze how different algorithms perform under varying graph conditions such as:
- Weighted graphs  
- Directed graphs  
- Negative edge graphs  

---

## 🧠 Key Features

- ✔ Implementation of 3 shortest path algorithms  
- ✔ Route planning system (logistics simulation)  
- ✔ Graph generator (random + logistics-based)  
- ✔ File-based graph input system  
- ✔ Performance benchmarking system  
- ✔ Negative cycle detection  
- ✔ All-pairs + single-source routing support  

---

## 🏗️ Project Structure
SmartRouteX/
│
├── src/
│ ├── core/
│ ├── algorithms/
│ ├── logistics/
│ ├── analysis/
│ ├── utils/
│ └── main/
│
├── data/
│ ├── graph_small.txt
│ ├── graph_medium.txt
│ ├── graph_large.txt
│ ├── negative_edges_graph.txt
│ └── logistics_network.txt
│
├── output/
│ ├── dijkstra_results.txt
│ ├── bellman_ford_results.txt
│ ├── floyd_warshall_results.txt
│ └── comparison_report.txt
│
├── docs/
│ ├── PROJECT_SPEC.md
│ ├── CASE_STUDY_LOGISTICS.md
│ ├── COMPLEXITY_ANALYSIS.md
│
└── README.md


---

## ⚙️ How It Works

### Step 1: Graph Creation
Graphs are created using:
- Input files (`InputLoader`)
- Random generator (`GraphGenerator`)
- Predefined logistics network (`DeliveryNetwork`)

---

### Step 2: Algorithm Execution

- **Dijkstra** → Fast shortest path (no negative edges)
- **Bellman-Ford** → Handles negative weights + cycle detection
- **Floyd-Warshall** → All-pairs shortest path computation

---

### Step 3: Route Planning

`RoutePlanner` selects the best algorithm based on:
- Graph size
- Presence of negative weights
- Network density

---

### Step 4: Performance Comparison

`AlgorithmComparator` measures:
- Execution time
- Path correctness
- Algorithm efficiency

---

## 📊 Complexity Summary

| Algorithm        | Time Complexity | Best Use Case |
|------------------|----------------|---------------|
| Dijkstra         | O(E log V)     | Real-time routing |
| Bellman-Ford     | O(V × E)       | Negative weight graphs |
| Floyd-Warshall   | O(V³)          | Full network analysis |

---

## 🚚 Logistics Use Case

The system models real-world supply chain operations:

- Warehouse → Hub → Customer routing
- Cost optimization
- Delivery time reduction
- Alternate route selection

---

## 🧪 Sample Input Format
V E
u v w
u v w
...


Example:

6 8
0 1 4
0 2 2
1 3 10
2 4 3
...


---

## ▶️ How to Run

### Compile
```bash
javac main/Main.java

Run

java main.Main


Output Files Generated
Dijkstra results
Bellman-Ford results
Floyd-Warshall results
Comparison report
Performance metrics


Sample Outputs/Inputs

====================================
 SMARTROUTEX: LOGISTICS ROUTING SYSTEM
====================================

Graph loaded successfully!
Vertices: 12
Edges: 18
Directed: true


===== GRAPH STRUCTURE =====

0 -> (2, w=4) (3, w=2) 
1 -> (2, w=5) (3, w=3) 
2 -> (3, w=1) (4, w=7) (5, w=3) 
3 -> (4, w=4) (5, w=6) 
4 -> (1, w=8) 
5 -> (1, w=2) 

===========================

Source: 0
Destination: 5

===== ROUTE PLANNING (AUTO MODE) =====
Route: 0 -> 2 -> 5

===== SHORTEST PATH ALGORITHM COMPARISON =====

Dijkstra Path: [0, 2, 5]
Dijkstra Time (ns): 9890000

Bellman-Ford Path: [0, 2, 5]
Negative Cycle: false
Bellman-Ford Time (ns): 890900

Floyd-Warshall Path: [0, 2, 5]
Floyd-Warshall Time (ns): 100900

========== PERFORMANCE SUMMARY ==========
Dijkstra       : 9890000 ns
Bellman-Ford   : 890900 ns
Floyd-Warshall : 100900 ns

Fastest Algorithm: Floyd-Warshall
========================================


===== MULTI TEST BENCHMARK =====

######## Test Case 1 ########

===== SHORTEST PATH ALGORITHM COMPARISON =====

Dijkstra Path: [0, 3, 4]
Dijkstra Time (ns): 142600

Bellman-Ford Path: [0, 3, 4]
Negative Cycle: false
Bellman-Ford Time (ns): 137700

Floyd-Warshall Path: [0, 3, 4]
Floyd-Warshall Time (ns): 62600

========== PERFORMANCE SUMMARY ==========
Dijkstra       : 142600 ns
Bellman-Ford   : 137700 ns
Floyd-Warshall : 62600 ns

Fastest Algorithm: Floyd-Warshall
========================================


######## Test Case 2 ########

===== SHORTEST PATH ALGORITHM COMPARISON =====

Dijkstra Path: [1, 2, 5]
Dijkstra Time (ns): 110800

Bellman-Ford Path: [1, 2, 5]
Negative Cycle: false
Bellman-Ford Time (ns): 57100

Floyd-Warshall Path: [1, 2, 5]
Floyd-Warshall Time (ns): 54000

========== PERFORMANCE SUMMARY ==========
Dijkstra       : 110800 ns
Bellman-Ford   : 57100 ns
Floyd-Warshall : 54000 ns

Fastest Algorithm: Floyd-Warshall
========================================


######## Test Case 3 ########

===== SHORTEST PATH ALGORITHM COMPARISON =====

Dijkstra Path: [0, 3]
Dijkstra Time (ns): 216000

Bellman-Ford Path: [0, 3]
Negative Cycle: false
Bellman-Ford Time (ns): 178700

Floyd-Warshall Path: [0, 3]
Floyd-Warshall Time (ns): 33500

========== PERFORMANCE SUMMARY ==========
Dijkstra       : 216000 ns
Bellman-Ford   : 178700 ns
Floyd-Warshall : 33500 ns

Fastest Algorithm: Floyd-Warshall
========================================


====================================
 SYSTEM EXECUTION COMPLETED
====================================




Applications
GPS navigation systems
Delivery optimization (Amazon/Swiggy-like systems)
Supply chain logistics
Network routing systems
Cost optimization models

Future Enhancements
GUI-based route visualization
Real-time traffic simulation
Geo-coordinates integration
Machine learning-based route prediction
Cloud-based distributed routing system

Conclusion

SmartRouteX demonstrates how classical graph algorithms can be applied to modern logistics systems. It highlights trade-offs between speed, accuracy, and scalability, helping choose the right algorithm for different real-world scenarios.