import java.util.*;

class Dijkstra {

    public static String shortestPath(Graph graph, int source, int dest, Map<Integer, String> indexToCity) {

        int V = graph.getVertices();

        int[] dist = new int[V];
        int[] parent = new int[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        dist[source] = 0;

        PriorityQueue<Node> pq =
                new PriorityQueue<>(Comparator.comparingInt(n -> n.weight));

        pq.add(new Node(source, 0));

        while (!pq.isEmpty()) {
            Node cur = pq.poll();
            int u = cur.vertex;

            for (Node n : graph.getAdjList().get(u)) {
                int v = n.vertex;
                int w = n.weight;

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    parent[v] = u;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }

        if (dist[dest] == Integer.MAX_VALUE) {
            return "No path exists!";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Shortest Path:\n");

        buildPath(dest, parent, indexToCity, sb);

        sb.append("\nTotal Cost: ").append(dist[dest]);

        return sb.toString();
    }

    private static void buildPath(int v, int[] parent,
                                  Map<Integer, String> map,
                                  StringBuilder sb) {
        if (v == -1) return;

        buildPath(parent[v], parent, map, sb);
        sb.append(map.get(v)).append(" → ");
    }
}