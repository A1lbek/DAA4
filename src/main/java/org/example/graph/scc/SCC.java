package org.example.graph.scc;

import java.util.*;

/**
 * Interface for Strongly Connected Components algorithms
 */
public interface SCC {
    List<List<Integer>> findSCCs();
    Map<Integer, Integer> getComponentMapping();
    CondensationGraph getCondensationGraph();
    List<Integer> getComponentSizes();
}