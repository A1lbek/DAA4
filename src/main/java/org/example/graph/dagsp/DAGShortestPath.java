package org.example.graph.dagsp;

import org.example.graph.Graph;
import org.example.graph.Edge;
import org.example.graph.topo.TopologicalSort;
import org.example.graph.topo.KahnTopologicalSort;
import org.example.metrics.Metrics;
import java.util.*;

/**
 * Shortest path in Directed Acyclic Graph using topological ordering
 */
public class DAGShortestPath {
    private final Graph graph;
    private final Metrics metrics;

    public DAGShortestPath(Graph graph, Metrics metrics) {
        this.graph = graph;
        this.metrics = metrics;
    }

    public Map<Integer, Integer> findShortestPaths(int source) {
        metrics.startTimer();

        int n = graph.getN();
        int[] dist = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[source] = 0;

        // Get topological order
        TopologicalSort topo = new KahnTopologicalSort(graph, metrics);
        List<Integer> order = topo.sort();

        if (!topo.isDAG()) {
            throw new IllegalArgumentException("Graph is not a DAG");
        }

        // Process vertices in topological order
        for (int u : order) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (Edge edge : graph.getAdjacencyList().get(u)) {
                    metrics.getOperationCounter().incrementEdgeTraversals();
                    metrics.getOperationCounter().incrementRelaxOperations();

                    if (dist[edge.v] > dist[u] + edge.w) {
                        dist[edge.v] = dist[u] + edge.w;
                        prev[edge.v] = u;
                    }
                }
            }
        }

        metrics.stopTimer();
        return createResultMap(dist);
    }

    public List<Integer> reconstructPath(int[] prev, int target) {
        List<Integer> path = new ArrayList<>();
        for (int v = target; v != -1; v = prev[v]) {
            path.add(v);
        }
        Collections.reverse(path);
        return path;
    }

    private Map<Integer, Integer> createResultMap(int[] dist) {
        Map<Integer, Integer> result = new HashMap<>();
        for (int i = 0; i < dist.length; i++) {
            result.put(i, dist[i] == Integer.MAX_VALUE ? Integer.MAX_VALUE : dist[i]);
        }
        return result;
    }
}