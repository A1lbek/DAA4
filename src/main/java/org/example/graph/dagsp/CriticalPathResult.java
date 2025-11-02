package org.example.graph.dagsp;

import java.util.*;

/**
 * Result of critical path (longest path) computation
 */
public class CriticalPathResult {
    private final int length;
    private final List<Integer> path;

    public CriticalPathResult(int length, List<Integer> path) {
        this.length = length;
        this.path = path;
    }

    public int getLength() { return length; }
    public List<Integer> getPath() { return path; }

    @Override
    public String toString() {
        return "CriticalPath{length=" + length + ", path=" + path + "}";
    }
}