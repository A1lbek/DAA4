package org.example.graph.scc;

import org.example.graph.Graph;
import org.example.graph.Edge;
import org.example.metrics.Metrics;
import java.util.*;

/**
 * Kosaraju's algorithm for finding Strongly Connected Components
 */
public class KosarajuSCC implements SCC {
    private final Graph graph;
    private final Metrics metrics;
    private List<List<Integer>> components;
    private Map<Integer, Integer> componentMapping;
    private CondensationGraph condensationGraph;

    public KosarajuSCC(Graph graph, Metrics metrics) {
        this.graph = graph;
        this.metrics = metrics;
    }

    @Override
    public List<List<Integer>> findSCCs() {
        metrics.startTimer();
        components = new ArrayList<>();
        componentMapping = new HashMap<>();

        // Step 1: First DFS pass (on original graph)
        boolean[] visited = new boolean[graph.getN()];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < graph.getN(); i++) {
            if (!visited[i]) {
                firstDFS(i, graph.getAdjacencyList(), visited, stack);
            }
        }

        // Step 2: Second DFS pass (on reversed graph)
        Arrays.fill(visited, false);
        int componentId = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                List<Integer> component = new ArrayList<>();
                secondDFS(node, graph.getReverseAdjacencyList(), visited, component);
                components.add(component);

                // Map each node to its component
                for (int nodeInComponent : component) {
                    componentMapping.put(nodeInComponent, componentId);
                }
                componentId++;
            }
        }

        metrics.stopTimer();
        buildCondensationGraph();
        return components;
    }

    private void firstDFS(int u, List<List<Edge>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;
        metrics.getOperationCounter().incrementDFSVisits();

        for (Edge edge : adj.get(u)) {
            metrics.getOperationCounter().incrementEdgeTraversals();
            if (!visited[edge.v]) {
                firstDFS(edge.v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private void secondDFS(int u, List<List<Edge>> adj, boolean[] visited, List<Integer> component) {
        visited[u] = true;
        component.add(u);
        metrics.getOperationCounter().incrementDFSVisits();

        for (Edge edge : adj.get(u)) {
            metrics.getOperationCounter().incrementEdgeTraversals();
            if (!visited[edge.v]) {
                secondDFS(edge.v, adj, visited, component);
            }
        }
    }

    private void buildCondensationGraph() {
        Set<String> addedEdges = new HashSet<>();
        List<Edge> condensationEdges = new ArrayList<>();

        for (Edge edge : graph.getEdges()) {
            int compU = componentMapping.get(edge.u);
            int compV = componentMapping.get(edge.v);

            if (compU != compV) {
                String edgeKey = compU + "->" + compV;
                if (!addedEdges.contains(edgeKey)) {
                    condensationEdges.add(new Edge(compU, compV, edge.w));
                    addedEdges.add(edgeKey);
                }
            }
        }

        condensationGraph = new CondensationGraph(
                new ArrayList<>(components),
                new HashMap<>(componentMapping),
                condensationEdges
        );
    }

    @Override
    public Map<Integer, Integer> getComponentMapping() {
        return componentMapping;
    }

    @Override
    public CondensationGraph getCondensationGraph() {
        return condensationGraph;
    }

    @Override
    public List<Integer> getComponentSizes() {
        List<Integer> sizes = new ArrayList<>();
        for (List<Integer> component : components) {
            sizes.add(component.size());
        }
        return sizes;
    }
}