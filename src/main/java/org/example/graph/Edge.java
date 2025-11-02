package org.example.graph;

/**
 * Represents a directed edge with weight
 */
public class Edge {
    public final int u, v, w;

    public Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public String toString() {
        return u + "->" + v + "(" + w + ")";
    }
}