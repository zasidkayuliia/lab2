package lab2.task1;
import java.util.*;

public class GraphPrinter {
    public static void printGraph(final Graph graph) {
        System.out.println(graph.isDirected() ? "Directed Graph:" : "Undirected Graph:");
        for (final Vertex vertex : graph.getVertices()) {
            System.out.print(vertex + " -> ");
            final List<Vertex> adjacent = graph.getAdjacentVertices(vertex);
            if (adjacent.isEmpty()) {
                System.out.println("No connections");
            } else {
                for (final Vertex v : adjacent) {
                    System.out.print(v + " ");
                }
                System.out.println();
            }
        }
    }
}

