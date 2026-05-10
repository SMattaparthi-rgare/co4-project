package analysis;

import java.util.ArrayList;
import java.util.List;

/**
 * PerformanceMetrics stores execution details of algorithms
 * for comparison and reporting purposes.
 */
public class PerformanceMetrics {

    /**
     * Stores a single measurement record
     */
    public static class MetricRecord {
        public String algorithmName;
        public long executionTimeNs;
        public int source;
        public int destination;
        public boolean hasNegativeCycle;

        public MetricRecord(String algorithmName, long executionTimeNs,
                            int source, int destination, boolean hasNegativeCycle) {
            this.algorithmName = algorithmName;
            this.executionTimeNs = executionTimeNs;
            this.source = source;
            this.destination = destination;
            this.hasNegativeCycle = hasNegativeCycle;
        }

        @Override
        public String toString() {
            return algorithmName +
                    " | Time: " + executionTimeNs + " ns" +
                    " | Source: " + source +
                    " | Destination: " + destination +
                    " | NegativeCycle: " + hasNegativeCycle;
        }
    }

    private final List<MetricRecord> records;

    public PerformanceMetrics() {
        this.records = new ArrayList<>();
    }

    /**
     * Add a performance record
     */
    public void addRecord(MetricRecord record) {
        records.add(record);
    }

    /**
     * Get all records
     */
    public List<MetricRecord> getRecords() {
        return records;
    }

    /**
     * Print full performance report
     */
    public void printReport() {

        System.out.println("\n========== PERFORMANCE METRICS REPORT ==========\n");

        for (MetricRecord record : records) {
            System.out.println(record);
        }

        System.out.println("\n===============================================\n");
    }

    /**
     * Get fastest algorithm from records
     */
    public String getFastestAlgorithm() {

        if (records.isEmpty()) return "No data";

        MetricRecord best = records.get(0);

        for (MetricRecord r : records) {
            if (r.executionTimeNs < best.executionTimeNs) {
                best = r;
            }
        }

        return best.algorithmName;
    }

    /**
     * Calculate average execution time for an algorithm
     */
    public double getAverageTime(String algorithmName) {

        long sum = 0;
        int count = 0;

        for (MetricRecord r : records) {
            if (r.algorithmName.equalsIgnoreCase(algorithmName)) {
                sum += r.executionTimeNs;
                count++;
            }
        }

        return count == 0 ? 0 : (double) sum / count;
    }

    /**
     * Print summary statistics
     */
    public void printSummary() {

        System.out.println("\n========== SUMMARY ==========");

        System.out.println("Total Records: " + records.size());
        System.out.println("Fastest Algorithm: " + getFastestAlgorithm());

        System.out.println("\nAverage Execution Times:");

        System.out.println("Dijkstra       : " + getAverageTime("Dijkstra") + " ns");
        System.out.println("Bellman-Ford   : " + getAverageTime("Bellman-Ford") + " ns");
        System.out.println("Floyd-Warshall : " + getAverageTime("Floyd-Warshall") + " ns");

        System.out.println("=============================\n");
    }
}