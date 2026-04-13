import java.util.*;

class Graph {
    private int vertices;
    private List<List<Node>> adjList;

    public Graph(int vertices) {
        this.vertices = vertices;
        adjList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int w) {
        adjList.get(u).add(new Node(v, w));
        adjList.get(v).add(new Node(u, w)); // undirected
    }

    public List<List<Node>> getAdjList() {
        return adjList;
    }

    public int getVertices() {
        return vertices;
    }
}

class Node {
    int vertex, weight;

    public Node(int v, int w) {
        vertex = v;
        weight = w;
    }
}