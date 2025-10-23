package lab2.task1;
import java.util.*;

public class Graph {
    private final boolean directed;
    private final Map<Vertex, List<Vertex>> adjacencyList;

    public Graph(final boolean directed) {
        this.directed = directed;
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(final Vertex vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(final Vertex from, final Vertex to) {
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            throw new IllegalArgumentException("Both vertices must exist in the graph before adding an edge.");
        }

        final List<Vertex> fromList = adjacencyList.get(from);
        if (!fromList.contains(to)) {
            fromList.add(to);
        }

        if (!directed) {
            final List<Vertex> toList = adjacencyList.get(to);
            if (!toList.contains(from)) {
                toList.add(from);
            }
        }
    }


    public boolean isDirected() {
        return directed;
    }

    public Set<Vertex> getVertices() {
        return adjacencyList.keySet();
    }

    public List<Vertex> getAdjacentVertices(final Vertex vertex) {
        return adjacencyList.getOrDefault(vertex, Collections.emptyList());
    }
}

