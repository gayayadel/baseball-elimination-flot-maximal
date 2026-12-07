import java.util.*;

public class FordFulkerson {
    private boolean[] marked;  // Pour savoir si un sommet a été visité
    private Edge[] edgeTo;    // Garder la trace des arêtes du chemin trouvé
    private double maxFlow;   // Le flot maximum
    private FlowNetwork network; // Ajouter une variable pour le réseau

    // Constructeur
    public FordFulkerson(FlowNetwork network, int source, int sink) {
        this.network = network; // Stocker le réseau dans la variable d'instance

        // Validation des arguments
        if (source < 0 || source >= network.V()) {
            throw new IllegalArgumentException("Index source invalide : " + source);
        }
        if (sink < 0 || sink >= network.V()) {
            throw new IllegalArgumentException("Index sink invalide : " + sink);
        }
        if (source == sink) {
            throw new IllegalArgumentException("La source et le puits doivent être différents.");
        }

        maxFlow = 0.0;

        // Tant qu'un chemin augmentant existe, augmenter le flot
        while (hasAugmentingPath(network, source, sink)) {
            double bottleneck = Double.POSITIVE_INFINITY;

            // Trouver le goulot d'étranglement (la capacité minimale sur le chemin augmentant)
            for (int v = sink; v != source; v = edgeTo[v].other(v)) {
                bottleneck = Math.min(bottleneck, edgeTo[v].residualCapacityTo(v));
            }

            // Ajouter ce flot au réseau en mettant à jour les capacités résiduelles
            for (int v = sink; v != source; v = edgeTo[v].other(v)) {
                edgeTo[v].addResidualFlowTo(v, bottleneck);
            }

            // Augmenter la valeur du flot maximum
            maxFlow += bottleneck;
        }
    }

    // Méthode pour récupérer le réseau
    public FlowNetwork getNetwork() {
        return this.network;
    }

    // Retourne true si un chemin augmentant existe entre la source et le puits
    private boolean hasAugmentingPath(FlowNetwork network, int source, int sink) {
        marked = new boolean[network.V()];
        edgeTo = new Edge[network.V()];

        Queue<Integer> queue = new LinkedList<>();
        queue.add(source);
        marked[source] = true;

        while (!queue.isEmpty()) {
            int v = queue.poll();

            for (Edge e : network.adj(v)) {  
                int w = e.other(v);

                // Si la capacité résiduelle > 0 et le sommet w n'a pas encore été visité
                if (e.residualCapacityTo(w) > 0 && !marked[w]) {
                    edgeTo[w] = e;  // Mémoriser l'arête pour reconstruire le chemin
                    marked[w] = true;
                    queue.add(w);

                    // Si on atteint le puits, un chemin augmentant a été trouvé
                    if (w == sink) return true;
                }
            }
        }

        return false;  // Aucun chemin augmentant trouvé
    }

    // Retourne la valeur du flot maximum
    public double value() {
        return maxFlow;
    }
}
