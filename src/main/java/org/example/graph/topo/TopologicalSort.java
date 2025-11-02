package org.example.graph.topo;

import java.util.*;

/**
 * Interface for topological sorting algorithms
 */
public interface TopologicalSort {
    List<Integer> sort();
    boolean isDAG();
}