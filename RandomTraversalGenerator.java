import java.util.ArrayList;
import java.util.Random;

public class RandomTraversalGenerator implements TreeGenerator {

    private final Random gen = new Random();

    @Override
    public ArrayList<Edge> generate(Graph graph) {

        int n = graph.order;
        boolean[] visited = new boolean[n];
        ArrayList<Edge> tree = new ArrayList<>();

        //Choix de la racine aléatoire
        int root = gen.nextInt(n);
        visited[root] = true;

        //Initialisation de la frontière
        ArrayList<Arc> frontier = new ArrayList<>();
        for (Arc a : graph.outNeighbours(root)) {
            int v = a.getDest();
            if (!visited[v]) frontier.add(a);
        }

        while (tree.size() < n - 1 && !frontier.isEmpty()) {

            //Choisir un arc aléatoire dans la frontière
            int i = gen.nextInt(frontier.size());
            Arc a = frontier.remove(i);

            //Vérifier si le sommet d’arrivée est déjà visité
            int v = a.getDest();
            if (visited[v]) continue;

            //Ajouter l’arête à l’arbre
            tree.add(a.support);
            visited[v] = true;

            //Mettre à jour la frontière avec les voisins de v
            for (Arc b : graph.outNeighbours(v)) {
                int w = b.getDest();
                if (!visited[w]) frontier.add(b);
            }
        }

        return tree;
    }
}
