import java.util.ArrayList;
import java.util.List;

public class FlowNetwork {
    private final int V;                  // Nombre de sommets
    private final List<Edge>[] adj;       // Listes d'adjacence

    public FlowNetwork(int V) {
        if (V <= 0) throw new IllegalArgumentException("Le nombre de sommets doit être positif");
        this.V = V;
        adj = (ArrayList<Edge>[]) new ArrayList[V];
        for (int v = 0; v < V; v++) {
            adj[v] = new ArrayList<>();
        }
    }

    // Ajoute une arête au réseau (pour un graphe orienté)
    public void addEdge(Edge e) {
        adj[e.from()].add(e);  // Ajoute l'arête dans la direction de from à to
        adj[e.to()].add(new Edge(e.to(), e.from(), 0));  // Arête inverse avec capacité nulle
    }

    public Iterable<Edge> adj(int v) {
        return adj[v];
    }

    public int V() {
        return V;
    }
}
