import java.util.*;

public class Championnat {
    private List<Equipe> equipes;

    // Constructeur
    public Championnat(List<Equipe> equipes) {
        if (equipes == null || equipes.isEmpty()) {
            throw new IllegalArgumentException("La liste des équipes ne peut pas être vide ou nulle.");
        }
        this.equipes = equipes;
    }

    public ReseauTransport creerReseauPourEquipe(Equipe equipe) {
        return new ReseauTransport(equipe, this.equipes); // Crée le réseau pour l'équipe donnée
    }



    // Tester l'élimination pour une équipe donnée
    public boolean testElimination(Equipe equipeK) {
        ReseauTransport reseau = creerReseauPourEquipe(equipeK); // Utilisation de la méthode centralisée
        return reseau.testElimination(equipeK);
    }

    // Tester l'élimination pour toutes les équipes
    public void testEliminationToutes() {
        int eliminees = 0;
        for (Equipe equipe : equipes) {
            if (testElimination(equipe)) {
                System.out.println(equipe.getNom() + " est éliminée.");
                eliminees++;
            } else {
                System.out.println(equipe.getNom() + " n'est pas éliminée.");
            }
        }
        System.out.println("\nTotal d'équipes éliminées : " + eliminees + "/" + equipes.size());
    }
}
