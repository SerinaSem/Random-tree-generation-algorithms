import java.util.*;

public class KruskalGenerator implements TreeGenerator {

    private final Random gen = new Random();

    @Override
    public ArrayList<Edge> generate(Graph graph) {
        ArrayList<Edge> tree = new ArrayList<>();

        for (Edge e : graph) {
            e.weight = gen.nextDouble();
        }

        ArrayList<Edge> edges = new ArrayList<>();
        for (Edge e : graph) {
            edges.add(e);
        }
        Collections.sort(edges);

        UnionFind uf = new UnionFind(graph.order);

        for (Edge e : edges) {
            int u = e.getSource();
            int v = e.getDest();
            if (uf.find(u) != uf.find(v)) {
                uf.union(u, v);
                tree.add(e);
                if (tree.size() == graph.order - 1) break;
            }
        }

        return tree;
    }
}
