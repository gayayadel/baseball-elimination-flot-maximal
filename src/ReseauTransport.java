import java.util.*;

public class ReseauTransport {
    private Equipe equipeK;  // L'équipe pour laquelle nous vérifions l'élimination
    private List<Equipe> equipes;
    private int[][] capacites;  // Matrice des capacités entre les équipes (nombre de matchs restants entre elles)
    private int V;             // Nombre total de sommets (y compris source et sink)
    private int source;        // Indice de la source
    private int sink;          // Indice du sink (puits)

    // Constructeur pour initialiser le réseau de transport
    public ReseauTransport(Equipe equipeK, List<Equipe> equipes) {
        this.V = equipes.size() + 2; // +2 pour inclure la source et le sink
        this.equipeK = equipeK;
        this.equipes = equipes;
        this.sink = V - 1; // Dernier sommet comme puits
        this.source = 0;   // Premier sommet comme source
        this.capacites = new int[V][V]; // Inclut source et puit
        initialiserCapacites();
    }

    public int getSource() {
        return this.source; // La source est le sommet 0
    }

    public int getSink() {
        return this.sink; // Le puits est le dernier sommet
    }

    // Méthode pour initialiser la matrice des capacités
    private void initialiserCapacites() {
        int n = equipes.size();

        // Initialiser les capacités entre équipes pour les matchs restants
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (equipes.get(i).resteMatchsContre(j) && equipes.get(i).getMatchsRestantsContre(j) != -1) {
                    int matchIndex = i * n + j; // Sommet représentant le match i-j

                    // Vérifier si l'index est dans les limites du tableau
                    if (matchIndex < capacites.length) {
                        capacites[source][matchIndex] = equipes.get(i).getMatchsRestantsContre(j);
                        capacites[matchIndex][i] = Integer.MAX_VALUE; // Lien vers l'équipe i
                        capacites[matchIndex][j] = Integer.MAX_VALUE; // Lien vers l'équipe j
                    }
                }
            }
        }

        // Ajouter les capacités des équipes au sink
        for (int i = 0; i < n; i++) {
            int maxScorePossible = equipeK.getScoreMax() - equipes.get(i).getVictoires();
            if (maxScorePossible < 0) {
                maxScorePossible = 0; // Pas de capacité négative
            }
            capacites[i][sink] = maxScorePossible;
        }
    }

    public FlowNetwork buildFlowNetwork(Equipe equipeK) {
        FlowNetwork network = new FlowNetwork(equipes.size() + 2);  // Ajout de la source et du puits

        // Initialiser les arêtes entre les équipes et la source/puits comme précédemment
        for (int i = 0; i < equipes.size(); i++) {
            for (int j = i + 1; j < equipes.size(); j++) {
                if (i != j) {
                    int matchsRestants = equipes.get(i).getMatchsRestantsContre(j);
                    if (matchsRestants > 0) {
                        network.addEdge(new Edge(i + 1, j + 1, matchsRestants));
                    }
                }
            }
        }

        // Ajouter des arêtes entre la source (sommet 0) et chaque équipe, et entre chaque équipe et le puits (sommet V-1)
        for (int i = 0; i < equipes.size(); i++) {
            if (equipeK != equipes.get(i)) {
                network.addEdge(new Edge(0, i + 1, equipes.get(i).getMatchsRestants()));  // Source -> équipe
                network.addEdge(new Edge(i + 1, network.V() - 1, equipes.get(i).getMatchsRestants()));  // Équipe -> Puits
            }
        }

        return network;
    }

    public boolean estEliminee(FordFulkerson maxFlow) {
        double maxPossibleFlow = 0;  
        // Vérification de la condition d'élimination basée sur w_k + g_k - w_i
        for (int i = 0; i < equipes.size(); i++) {
            Equipe equipeI = equipes.get(i);
            int wK = equipeK.getVictoires();  // Nombre de victoires pour l'équipe K
            int gK = equipeK.getMatchsRestants();  // Nombre de matchs restants pour l'équipe K
            int wI = equipeI.getVictoires();  // Nombre de victoires pour l'équipe I

            // Calcul de w_k + g_k - w_i pour l'équipe K contre chaque équipe I
            int diff = wK + gK - wI;

            // Si diff est négatif, l'équipe K est éliminée directement
            if (diff < 0) {
                System.out.println("L'équipe " + equipeK.getNom() + " est éliminée directement en raison de la condition w_k + g_k - w_i <=0 .");
                return true;
            }
        }

        // Calculer la capacité totale du réseau
        for (Edge e : maxFlow.getNetwork().adj(0)) {  // Réseau à ajuster selon la structure
            maxPossibleFlow += e.capacity();
        }

        // Vérifier si le flot maximum est inférieur à la capacité totale attendue
        if (maxFlow.value() < maxPossibleFlow) {
            return true;  // L'équipe est éliminée
        }
        return false;  // L'équipe n'est pas éliminée
    }

    public boolean testElimination(Equipe equipeK) {
        // Condition 2: Comparer l'équipe K avec toutes les autres équipes
        for (Equipe equipe : equipes) {
            if (equipe != equipeK) {
                int wK_plus_gK = equipeK.getVictoires() + equipeK.getMatchsRestants();
                int wh_plus_gh = equipe.getVictoires() + equipe.getMatchsRestants();
                
                // Si l'équipe K est éliminée selon la condition (w_K + g_K < w_h + g_h), on marque l'équipe h comme éliminée
                if (wK_plus_gK < wh_plus_gh) {
                    System.out.println("L'équipe " + equipe.getNom() + " est éliminée car w_K + g_K < w_h + g_h.");
                    return true; // Équipe K est éliminée
                }
            }
        }

        // Si aucune des conditions d'élimination n'est satisfaite, l'équipe n'est pas éliminée
        System.out.println("L'équipe " + equipeK.getNom() + " n'est pas éliminée.");
        return false;
    }
}
