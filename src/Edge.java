public class Edge {
    private final int from; // Sommet source
    private final int to;   // Sommet destination
    private final double capacity; // Capacité de l'arête
    private double flow;    // Flut actuel

    // Constructeur : initialise les arêtes avec une capacité et un flux initial de 0
    public Edge(int from, int to, double capacity) {
        this.from = from;
        this.to = to;
        this.capacity = capacity;
        this.flow = 0.0; // Flux initial est de 0
    }

    // Retourne le sommet source de l'arête
    public int from() {
        return from;
    }

    // Retourne le sommet destination de l'arête
    public int to() {
        return to;
    }

    // Retourne l'autre sommet si l'on connaît l'un des deux sommets
    public int other(int vertex) {
        if (vertex == from) return to;
        else if (vertex == to) return from;
        else throw new IllegalArgumentException("Sommet non valide");
    }

    // Retourne la capacité résiduelle d'une arête pour un sommet donné
    public double residualCapacityTo(int vertex) {
        if (vertex == to) return capacity - flow; // Capacité résiduelle vers le sommet destination
        else if (vertex == from) return flow;     // Capacité résiduelle inverse vers le sommet source
        else throw new IllegalArgumentException("Sommet non valide");
    }

    // Ajoute un flot résiduel à l'arête, soit en augmentant ou en diminuant selon la direction
    public void addResidualFlowTo(int vertex, double delta) {
        if (vertex == to) flow += delta;    // Ajout de flot vers le sommet destination
        else if (vertex == from) flow -= delta; // Réduction du flot vers le sommet source
        else throw new IllegalArgumentException("Sommet non valide");
    }

    // Retourne la capacité totale de l'arête
    public double capacity() {
        return capacity;
    }

    // Retourne le flux actuel de l'arête
    public double flow() {
        return flow;
    }
}
