package org.example.metrics;

/**
 * Counts various operations for algorithm analysis
 */
public class OperationCounter {
    private int dfsVisits;
    private int edgeTraversals;
    private int queueOperations;
    private int relaxOperations;

    public void incrementDFSVisits() { dfsVisits++; }
    public void incrementEdgeTraversals() { edgeTraversals++; }
    public void incrementQueueOperations() { queueOperations++; }
    public void incrementRelaxOperations() { relaxOperations++; }

    public void reset() {
        dfsVisits = 0;
        edgeTraversals = 0;
        queueOperations = 0;
        relaxOperations = 0;
    }

    // Getters
    public int getDfsVisits() { return dfsVisits; }
    public int getEdgeTraversals() { return edgeTraversals; }
    public int getQueueOperations() { return queueOperations; }
    public int getRelaxOperations() { return relaxOperations; }
}