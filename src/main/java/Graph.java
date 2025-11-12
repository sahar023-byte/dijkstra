import java.util.*;

public class Graph {

    private final Map<String, List<Edge>> adj = new HashMap<>();

    public void addEdge(String a, String b, double w) {
        adj.putIfAbsent(a, new ArrayList<>());
        adj.putIfAbsent(b, new ArrayList<>());
        // undirected
        adj.get(a).add(new Edge(b, w));
        adj.get(b).add(new Edge(a, w));
    }

    public Set<String> getNodes() {
        return adj.keySet();
    }

    public DijkstraResult dijkstra(String start) {
        Map<String, Double> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();

        for (String v : adj.keySet()) {
            dist.put(v, Double.POSITIVE_INFINITY);
            prev.put(v, null);
        }
        dist.put(start, 0.0);

        PriorityQueue<NodeDist> pq = new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.dist));
        pq.add(new NodeDist(start, 0.0));

        while (!pq.isEmpty()) {
            NodeDist cur = pq.poll();
            if (cur.dist > dist.get(cur.node)) continue;

            for (Edge e : adj.get(cur.node)) {
                double nd = cur.dist + e.weight;
                if (nd < dist.get(e.to)) {
                    dist.put(e.to, nd);
                    prev.put(e.to, cur.node);
                    pq.add(new NodeDist(e.to, nd));
                }
            }
        }

        return new DijkstraResult(dist, prev);
    }

    public List<String> buildPath(Map<String, String> prev, String target) {
        List<String> path = new ArrayList<>();
        String cur = target;
        while (cur != null) {
            path.add(cur);
            cur = prev.get(cur);
        }
        Collections.reverse(path);
        return path;
    }

    private static class Edge {
        String to;
        double weight;
        Edge(String t, double w) { to = t; weight = w; }
    }

    private static class NodeDist {
        String node;
        double dist;
        NodeDist(String n, double d) { node = n; dist = d; }
    }

    public static class DijkstraResult {
        public final Map<String, Double> dist;
        public final Map<String, String> prev;
        public DijkstraResult(Map<String, Double> d, Map<String, String> p) {
            this.dist = d;
            this.prev = p;
        }
    }
}
