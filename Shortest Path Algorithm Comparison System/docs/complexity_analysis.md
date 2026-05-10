# Complexity Analysis of Shortest Path Algorithms

## 1. Introduction

This document analyzes the time and space complexity of three fundamental shortest path algorithms implemented in the SmartRouteX system:

- Dijkstra’s Algorithm
- Bellman-Ford Algorithm
- Floyd-Warshall Algorithm

The analysis is performed in the context of logistics and routing systems.

---

## 2. Dijkstra’s Algorithm

### 2.1 Time Complexity

- Using adjacency list + priority queue:
O(E log V)


Where:
- V = number of vertices
- E = number of edges

### 2.2 Space Complexity


O(V)


### 2.3 Characteristics

- Efficient for sparse graphs
- Suitable for real-time systems (GPS, delivery routing)
- Fails with negative edge weights

### 2.4 Logistics Interpretation

- Best for fast delivery route calculation
- Used in live navigation systems
- Ideal when network is stable and non-negative

---

## 3. Bellman-Ford Algorithm

### 3.1 Time Complexity


O(V × E)


### 3.2 Space Complexity


O(V)


### 3.3 Characteristics

- Handles negative weights
- Detects negative cycles
- Slower than Dijkstra

### 3.4 Logistics Interpretation

- Suitable for cost-based systems with discounts
- Used when dynamic pricing or penalties exist
- Ensures correctness even in complex financial routing

---

## 4. Floyd-Warshall Algorithm

### 4.1 Time Complexity


O(V³)


### 4.2 Space Complexity


O(V²)


### 4.3 Characteristics

- Computes all-pairs shortest paths
- High memory and computation cost
- Simple implementation using matrix DP

### 4.4 Logistics Interpretation

- Ideal for precomputed routing tables
- Used in centralized logistics systems
- Not suitable for real-time updates

---

## 5. Comparative Summary

| Algorithm        | Time Complexity | Space Complexity | Negative Weights | Best Use Case |
|------------------|----------------|------------------|------------------|---------------|
| Dijkstra         | O(E log V)     | O(V)             | No               | Real-time routing |
| Bellman-Ford     | O(V × E)       | O(V)             | Yes              | Cost-sensitive routing |
| Floyd-Warshall   | O(V³)          | O(V²)            | Yes              | Full network analysis |

---

## 6. Practical Observations

### Small Graphs
- All algorithms perform efficiently
- Floyd-Warshall acceptable

### Medium Graphs
- Dijkstra significantly faster
- Bellman-Ford noticeably slower

### Large Graphs
- Dijkstra is optimal choice
- Floyd-Warshall becomes impractical
- Bellman-Ford used only when necessary

---

## 7. Real-World Implications

### Logistics Systems

- Delivery speed optimization → Dijkstra
- Cost adjustment systems → Bellman-Ford
- Global route planning → Floyd-Warshall

### Key Insight

There is no universal best algorithm. Selection depends on:
- Graph size
- Edge properties
- System constraints

---

## 8. Conclusion

The complexity analysis shows clear trade-offs:

- Dijkstra → Fast but limited
- Bellman-Ford → Flexible but slow
- Floyd-Warshall → Comprehensive but expensive

Efficient logistics systems often combine these algorithms based on scenario requirements.

---