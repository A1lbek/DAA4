package org.example.graph.dagsp;

import org.example.graph.Graph;
import org.example.graph.Edge;
import org.example.graph.topo.TopologicalSort;
import org.example.graph.topo.KahnTopologicalSort;
import org.example.metrics.Metrics;
import java.util.*;

/**
 * Longest path in DAG (Critical Path) using topological ordering
 */
public class DAGLongestPath {
    private final Graph graph;
    private final Metrics metrics;

    public DAGLongestPath(Graph graph, Metrics metrics) {
        this.graph = graph;
        this.metrics = metrics;
    }

    public CriticalPathResult findLongestPath(int source) {
        metrics.startTimer();

        int n = graph.getN();
        int[] dist = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dist, Integer.MIN_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        // Get topological order
        TopologicalSort topo = new KahnTopologicalSort(graph, metrics);
        List<Integer> order = topo.sort();

        if (!topo.isDAG()) {
            throw new IllegalArgumentException("Graph is not a DAG");
        }

        // Process vertices in topological order for longest path
        for (int u : order) {
            if (dist[u] != Integer.MIN_VALUE) {
                for (Edge edge : graph.getAdjacencyList().get(u)) {
                    metrics.getOperationCounter().incrementEdgeTraversals();
                    metrics.getOperationCounter().incrementRelaxOperations();

                    if (dist[edge.v] < dist[u] + edge.w) {
                        dist[edge.v] = dist[u] + edge.w;
                        prev[edge.v] = u;
                    }
                }
            }
        }

        // Find the target with maximum distance
        int maxDist = Integer.MIN_VALUE;
        int target = -1;
        for (int i = 0; i < n; i++) {
            if (dist[i] > maxDist && dist[i] != Integer.MIN_VALUE) {
                maxDist = dist[i];
                target = i;
            }
        }

        metrics.stopTimer();

        if (target == -1) {
            return new CriticalPathResult(0, new ArrayList<>());
        }

        List<Integer> path = reconstructPath(prev, target);
        return new CriticalPathResult(maxDist, path);
    }

    private List<Integer> reconstructPath(int[] prev, int target) {
        List<Integer> path = new ArrayList<>();
        for (int v = target; v != -1; v = prev[v]) {
            path.add(v);
        }
        Collections.reverse(path);
        return path;
    }
}