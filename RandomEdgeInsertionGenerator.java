import java.util.ArrayList;
import java.util.Random;

public class RandomEdgeInsertionGenerator implements TreeGenerator {

    private final Random gen = new Random();

    @Override
    public ArrayList<Edge> generate(Graph graph) {

        int n = graph.order;
        ArrayList<Edge> tree = new ArrayList<>();

        // Mettre toutes les arêtes du graphe dans une liste
        ArrayList<Edge> edges = new ArrayList<>();
        for (Edge e : graph) edges.add(e);

        // Union-Find pour éviter les cycles
        UnionFind uf = new UnionFind(n);

        // Tant qu'on n'a pas n-1 arêtes dans l'arbre
        while (tree.size() < n - 1) {

            // Choisir une arête au hasard
            Edge e = edges.get(gen.nextInt(edges.size()));

            int u = e.getSource();
            int v = e.getDest();

            // Tester si elle crée un cycle
            if (uf.find(u) != uf.find(v)) {
                tree.add(e);
                uf.union(u, v);
            }
        }

        return tree;
    }
}
