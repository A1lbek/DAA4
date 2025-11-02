package org.example.graph.scc;

import org.example.graph.Graph;
import org.example.graph.Edge;
import java.util.*;

/**
 * Represents the condensation graph of SCCs - a DAG where each node is an SCC
 */
public class CondensationGraph extends Graph {
    private final List<List<Integer>> components;
    private final Map<Integer, Integer> nodeToComponent;
    private final Map<Integer, List<Integer>> componentToNodes;

    public CondensationGraph(List<List<Integer>> components,
                             Map<Integer, Integer> nodeToComponent,
                             List<Edge> edges) {
        super(components.size(), edges, 0, true, "edge");
        this.components = components;
        this.nodeToComponent = nodeToComponent;
        this.componentToNodes = new HashMap<>();

        // Build component to nodes mapping
        for (int compId = 0; compId < components.size(); compId++) {
            componentToNodes.put(compId, components.get(compId));
        }
    }

    /**
     * Get the original nodes that belong to a component
     */
    public List<Integer> getNodesInComponent(int componentId) {
        return componentToNodes.getOrDefault(componentId, new ArrayList<>());
    }

    /**
     * Get the component ID for a given original node
     */
    public int getComponentOfNode(int node) {
        return nodeToComponent.get(node);
    }

    /**
     * Get all components
     */
    public List<List<Integer>> getComponents() {
        return components;
    }

    /**
     * Get component mapping
     */
    public Map<Integer, Integer> getNodeToComponentMapping() {
        return nodeToComponent;
    }

    /**
     * Get the size of each component
     */
    public List<Integer> getComponentSizes() {
        List<Integer> sizes = new ArrayList<>();
        for (List<Integer> component : components) {
            sizes.add(component.size());
        }
        return sizes;
    }

    /**
     * Get the largest component
     */
    public List<Integer> getLargestComponent() {
        return components.stream()
                .max(Comparator.comparing(List::size))
                .orElse(new ArrayList<>());
    }

    /**
     * Check if two original nodes are in the same SCC
     */
    public boolean areInSameComponent(int node1, int node2) {
        return nodeToComponent.get(node1).equals(nodeToComponent.get(node2));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Condensation Graph (DAG):\n");
        sb.append("Components: ").append(components.size()).append("\n");
        for (int i = 0; i < components.size(); i++) {
            sb.append("  Component ").append(i).append(": ").append(components.get(i)).append("\n");
        }
        sb.append("Edges between components:\n");
        for (Edge edge : getEdges()) {
            sb.append("  ").append(edge.u).append(" -> ").append(edge.v)
                    .append(" (weight: ").append(edge.w).append(")\n");
        }
        return sb.toString();
    }
}