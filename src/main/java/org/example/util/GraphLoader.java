package org.example.util;

import org.example.graph.Graph;
import org.example.graph.Edge;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class GraphLoader {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static Graph loadFromJson(String filename) throws IOException {
        Map<?, ?> data = mapper.readValue(new File(filename), Map.class);

        int n = ((Number) data.get("n")).intValue();
        boolean directed = (Boolean) data.get("directed");
        int source = ((Number) data.get("source")).intValue();
        String weightModel = (String) data.get("weight_model");

        List<Edge> edges = new ArrayList<>();
        List<Map<String, Number>> edgesData = (List<Map<String, Number>>) data.get("edges");

        for (Map<String, Number> edgeData : edgesData) {
            int u = edgeData.get("u").intValue();
            int v = edgeData.get("v").intValue();
            int w = edgeData.get("w").intValue();
            edges.add(new Edge(u, v, w));
        }

        return new Graph(n, edges, source, directed, weightModel);
    }

    public static void saveToJson(Graph graph, String filename) throws IOException {
        Map<String, Object> data = new HashMap<>();
        data.put("n", graph.getN());
        data.put("directed", graph.isDirected());
        data.put("source", graph.getSource());
        data.put("weight_model", graph.getWeightModel());

        List<Map<String, Object>> edgesData = new ArrayList<>();
        for (Edge edge : graph.getEdges()) {
            Map<String, Object> edgeData = new HashMap<>();
            edgeData.put("u", edge.u);
            edgeData.put("v", edge.v);
            edgeData.put("w", edge.w);
            edgesData.add(edgeData);
        }
        data.put("edges", edgesData);

        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filename), data);
    }
}