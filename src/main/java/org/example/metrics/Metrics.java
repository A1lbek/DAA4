package org.example.metrics;

/**
 * Metrics collection for algorithm performance analysis
 */
public class Metrics {
    private long startTime;
    private long endTime;
    private OperationCounter operationCounter;

    public Metrics() {
        this.operationCounter = new OperationCounter();
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        endTime = System.nanoTime();
    }

    public long getElapsedTime() {
        return endTime - startTime;
    }

    public OperationCounter getOperationCounter() {
        return operationCounter;
    }

    public void reset() {
        operationCounter.reset();
        startTime = 0;
        endTime = 0;
    }
}