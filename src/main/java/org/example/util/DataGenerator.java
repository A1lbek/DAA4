package org.example.util;

import org.example.graph.Graph;
import org.example.graph.Edge;
import java.util.*;
import java.io.IOException;

/**
 * Generates test datasets according to assignment requirements
 */
public class DataGenerator {
    private static final Random random = new Random(42);

    public static void generateAllDatasets() throws IOException {
        // Small datasets (6-10 nodes)
        generateSmallDAG("data/small_dag.json");
        generateSmallCyclic("data/small_cyclic.json");
        generateSmallMixed("data/small_mixed.json");

        // Medium datasets (10-20 nodes)
        generateMediumDAG("data/medium_dag.json");
        generateMediumCyclic("data/medium_cyclic.json");
        generateMediumMixed("data/medium_mixed.json");

        // Large datasets (20-50 nodes)
        generateLargeDAG("data/large_dag.json");
        generateLargeCyclic("data/large_cyclic.json");
        generateLargeMixed("data/large_mixed.json");
    }

    private static void generateSmallDAG(String filename) throws IOException {
        int n = 8;
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1, 2), new Edge(0, 2, 3), new Edge(1, 3, 1),
                new Edge(2, 3, 4), new Edge(2, 4, 5), new Edge(3, 5, 2),
                new Edge(4, 5, 3), new Edge(5, 6, 1), new Edge(6, 7, 2)
        );
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateSmallCyclic(String filename) throws IOException {
        int n = 8;
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1, 1), new Edge(1, 2, 2), new Edge(2, 0, 3),
                new Edge(3, 4, 1), new Edge(4, 5, 2), new Edge(5, 3, 3),
                new Edge(6, 7, 1), new Edge(7, 6, 2)
        );
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateSmallMixed(String filename) throws IOException {
        int n = 10;
        List<Edge> edges = Arrays.asList(
                new Edge(0, 1, 2), new Edge(1, 2, 1), new Edge(2, 0, 3),
                new Edge(3, 4, 2), new Edge(4, 5, 3),
                new Edge(6, 7, 1), new Edge(7, 8, 2), new Edge(8, 6, 1),
                new Edge(9, 3, 2), new Edge(5, 9, 1)
        );
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateMediumDAG(String filename) throws IOException {
        int n = 15;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < Math.min(i+4, n); j++) {
                if (random.nextDouble() < 0.4) {
                    edges.add(new Edge(i, j, random.nextInt(5) + 1));
                }
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateMediumCyclic(String filename) throws IOException {
        int n = 15;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i += 3) {
            if (i + 2 < n) {
                edges.add(new Edge(i, i+1, 1));
                edges.add(new Edge(i+1, i+2, 2));
                edges.add(new Edge(i+2, i, 3));
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateMediumMixed(String filename) throws IOException {
        int n = 18;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i += 4) {
            if (i + 2 < n) {
                edges.add(new Edge(i, i+1, 1));
                edges.add(new Edge(i+1, i+2, 2));
                edges.add(new Edge(i+2, i, 3));
            }
        }
        for (int i = 0; i < n-1; i++) {
            if (random.nextDouble() < 0.3) {
                int j = i + random.nextInt(3) + 1;
                if (j < n) {
                    edges.add(new Edge(i, j, random.nextInt(5) + 1));
                }
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateLargeDAG(String filename) throws IOException {
        int n = 35;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n-1; i++) {
            for (int j = i+1; j < Math.min(i+6, n); j++) {
                if (random.nextDouble() < 0.3) {
                    edges.add(new Edge(i, j, random.nextInt(10) + 1));
                }
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateLargeCyclic(String filename) throws IOException {
        int n = 40;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i += 4) {
            if (i + 3 < n) {
                edges.add(new Edge(i, i+1, 1));
                edges.add(new Edge(i+1, i+2, 2));
                edges.add(new Edge(i+2, i+3, 3));
                edges.add(new Edge(i+3, i, 4));
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }

    private static void generateLargeMixed(String filename) throws IOException {
        int n = 45;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < n; i += 5) {
            if (i + 3 < n) {
                edges.add(new Edge(i, i+1, 1));
                edges.add(new Edge(i+1, i+2, 2));
                edges.add(new Edge(i+2, i, 3));
            }
        }
        for (int i = 0; i < n-1; i++) {
            if (random.nextDouble() < 0.25) {
                int j = i + random.nextInt(8) + 1;
                if (j < n) {
                    edges.add(new Edge(i, j, random.nextInt(8) + 1));
                }
            }
        }
        Graph graph = new Graph(n, edges, 0, true, "edge");
        GraphLoader.saveToJson(graph, filename);
    }
}