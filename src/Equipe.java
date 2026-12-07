public class Equipe {
    private String nom;
    private int victoires;
    private int matchsRestants;
    private int[] matchsRestantsContreAutres;

    // Constructeur
    public Equipe(String nom, int victoires, int matchsRestants, int[] matchsRestantsContreAutres) {
        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'équipe ne peut pas être nul ou vide.");
        }
        if (victoires < 0) {
            throw new IllegalArgumentException("Le nombre de victoires ne peut pas être négatif.");
        }
        if (matchsRestants < 0) {
            throw new IllegalArgumentException("Le nombre de matchs restants ne peut pas être négatif.");
        }
        if (matchsRestantsContreAutres == null || matchsRestantsContreAutres.length == 0) {
            throw new IllegalArgumentException("Le tableau des matchs restants contre les autres équipes ne peut pas être nul ou vide.");
        }

        this.nom = nom;
        this.victoires = victoires;
        this.matchsRestants = matchsRestants;
        this.matchsRestantsContreAutres = matchsRestantsContreAutres;
    }

    // Getters
    public String getNom() {
        return nom;
    }

    public int getVictoires() {
        return victoires;
    }

    public int getMatchsRestants() {
        return matchsRestants;
    }

    public int getMatchsRestantsContre(int index) {
        if (index < 0 || index >= matchsRestantsContreAutres.length) {
            throw new IllegalArgumentException("Index invalide : " + index);
        }
        return matchsRestantsContreAutres[index];
    }

    // Calcul du score maximum potentiel
    public int getScoreMax() {
        return victoires + matchsRestants;
    }

    // Vérifie s'il reste des matchs contre une autre équipe
    public boolean resteMatchsContre(int index) {
        if (index < 0 || index >= matchsRestantsContreAutres.length) {
            throw new IllegalArgumentException("Index invalide : " + index);
        }
        return matchsRestantsContreAutres[index] > 0;
    }

    // Représentation en chaîne pour affichage
    @Override
    public String toString() {
        return "Équipe: " + nom + ", Victoires: " + victoires + ", Matchs Restants: " + matchsRestants;
    }
}
