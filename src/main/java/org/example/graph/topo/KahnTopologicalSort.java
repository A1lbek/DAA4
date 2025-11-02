package org.example.graph.topo;

import org.example.graph.Graph;
import org.example.graph.Edge;
import org.example.metrics.Metrics;
import java.util.*;

/**
 * Kahn's algorithm for topological sorting
 */
public class KahnTopologicalSort implements TopologicalSort {
    private final Graph graph;
    private final Metrics metrics;
    private List<Integer> topologicalOrder;
    private boolean isDAG;

    public KahnTopologicalSort(Graph graph, Metrics metrics) {
        this.graph = graph;
        this.metrics = metrics;
    }

    @Override
    public List<Integer> sort() {
        metrics.startTimer();
        topologicalOrder = new ArrayList<>();

        int n = graph.getN();
        int[] indegree = new int[n];

        // Calculate indegrees
        for (int u = 0; u < n; u++) {
            for (Edge edge : graph.getAdjacencyList().get(u)) {
                indegree[edge.v]++;
                metrics.getOperationCounter().incrementEdgeTraversals();
            }
        }

        // Initialize queue with nodes having 0 indegree
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
                metrics.getOperationCounter().incrementQueueOperations();
            }
        }

        // Process nodes
        int count = 0;
        while (!queue.isEmpty()) {
            int u = queue.poll();
            topologicalOrder.add(u);
            count++;
            metrics.getOperationCounter().incrementQueueOperations();

            for (Edge edge : graph.getAdjacencyList().get(u)) {
                indegree[edge.v]--;
                metrics.getOperationCounter().incrementEdgeTraversals();
                if (indegree[edge.v] == 0) {
                    queue.add(edge.v);
                    metrics.getOperationCounter().incrementQueueOperations();
                }
            }
        }

        isDAG = (count == n);
        metrics.stopTimer();
        return topologicalOrder;
    }

    @Override
    public boolean isDAG() {
        return isDAG;
    }
}