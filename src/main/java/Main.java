import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner in = new Scanner(System.in);

        System.out.print("Graph file to read from: ");
        String fileName = in.nextLine().trim();

        Graph g = new Graph();

        // read edges from file
        Scanner fileScanner = new Scanner(new File(fileName));
        while (fileScanner.hasNextLine()) {
            String line = fileScanner.nextLine().trim();
            if (line.isEmpty()) continue;
            // format: A B 2
            String[] parts = line.split("\\s+");
            String a = parts[0];
            String b = parts[1];
            double w = Double.parseDouble(parts[2]);
            g.addEdge(a, b, w);
        }
        fileScanner.close();

        // show nodes
        List<String> nodes = new ArrayList<>(g.getNodes());
        Collections.sort(nodes);
        System.out.println("List of nodes: " + String.join(", ", nodes));

        while (true) {
            System.out.print("\nNode to start at: ");
            String start = in.nextLine().trim();
            if (start.isEmpty()) break;
            if (!g.getNodes().contains(start)) {
                System.out.println("Node not in graph.");
                continue;
            }

            Graph.DijkstraResult res = g.dijkstra(start);

            for (String n : nodes) {
                if (n.equals(start)) continue;
                double d = res.dist.get(n);
                if (Double.isInfinite(d)) {
                    System.out.println(start + " -> " + n + ": no path");
                } else {
                    List<String> path = g.buildPath(res.prev, n);
                    System.out.printf("%s -> %s dist: %.1f  path: %s%n",
                            start, n, d, String.join(" -> ", path));
                }
            }
        }
        //src/main/resources/graph.txt
        in.close();
    }
}
