package lab2.task1;

public class GraphApp {
    public static void main(final String[] args) {

        final Vertex a = new Vertex("A", 1);
        final Vertex b = new Vertex("B", 2);
        final Vertex c = new Vertex("C", 3);
        final Vertex d = new Vertex("D", 4);

        final Graph undirectedGraph = new Graph(false);
        undirectedGraph.addVertex(a);
        undirectedGraph.addVertex(b);
        undirectedGraph.addVertex(c);
        undirectedGraph.addVertex(d);

        undirectedGraph.addEdge(a, b);
        undirectedGraph.addEdge(a, c);
        undirectedGraph.addEdge(b, d);

        GraphPrinter.printGraph(undirectedGraph);

        System.out.println();

        final Graph directedGraph = new Graph(true);
        directedGraph.addVertex(a);
        directedGraph.addVertex(b);
        directedGraph.addVertex(c);
        directedGraph.addVertex(d);

        directedGraph.addEdge(a, b);
        directedGraph.addEdge(b, c);
        directedGraph.addEdge(c, d);

        GraphPrinter.printGraph(directedGraph);


    }
}

