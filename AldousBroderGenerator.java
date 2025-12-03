import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AldousBroderGenerator implements TreeGenerator {

    private final Random gen = new Random();

    @Override
    public ArrayList<Edge> generate(Graph graph) {

        int n = graph.order;
        boolean[] visited = new boolean[n];
        ArrayList<Edge> tree = new ArrayList<>();

        //Choisir un sommet initial au hasard
        int current = gen.nextInt(n);
        visited[current] = true;
        int visitedCount = 1;

        //Marche aléatoire jusqu'à avoir visité tous les sommets
        while (visitedCount < n) {

            // Choisir un voisin au hasard parmi les arcs sortants
            List<Arc> neigh = graph.outNeighbours(current);
            Arc a = neigh.get(gen.nextInt(neigh.size()));

            int next = a.getDest();

            // Si on arrive pour la première fois sur un sommet
            if (!visited[next]) {
                visited[next] = true;
                visitedCount++;

                // Ajouter l'arête dans l'arbre
                tree.add(a.support);
            }

            // Avancer dans la marche
            current = next;
        }

        return tree;
    }
}
