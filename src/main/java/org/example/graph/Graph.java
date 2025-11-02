package org.example.graph;

import java.util.*;

/**
 * Represents a directed graph with weighted edges
 */
public class Graph {
    private final int n;
    private final List<Edge> edges;
    private final int source;
    private final boolean directed;
    private final String weightModel;

    // Adjacency list representation
    private List<List<Edge>> adjacencyList;
    private List<List<Edge>> reverseAdjacencyList;

    public Graph(int n, List<Edge> edges, int source, boolean directed, String weightModel) {
        this.n = n;
        this.edges = edges;
        this.source = source;
        this.directed = directed;
        this.weightModel = weightModel;
        buildAdjacencyLists();
    }

    private void buildAdjacencyLists() {
        adjacencyList = new ArrayList<>();
        reverseAdjacencyList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
            reverseAdjacencyList.add(new ArrayList<>());
        }

        for (Edge edge : edges) {
            adjacencyList.get(edge.u).add(edge);
            reverseAdjacencyList.get(edge.v).add(new Edge(edge.v, edge.u, edge.w));

            if (!directed) {
                adjacencyList.get(edge.v).add(new Edge(edge.v, edge.u, edge.w));
            }
        }
    }

    public List<List<Edge>> getAdjacencyList() { return adjacencyList; }
    public List<List<Edge>> getReverseAdjacencyList() { return reverseAdjacencyList; }
    public int getN() { return n; }
    public List<Edge> getEdges() { return edges; }
    public int getSource() { return source; }
    public boolean isDirected() { return directed; }
    public String getWeightModel() { return weightModel; }

    @Override
    public String toString() {
        return "Graph{n=" + n + ", edges=" + edges.size() + ", directed=" + directed + "}";
    }
}