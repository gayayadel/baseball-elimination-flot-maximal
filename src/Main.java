import java.io.*;
import java.util.*;


public class Main {
    public static void main(String[] args) {
        try {
            // Vérification du chemin et existence de l'argument
            File file = new File("JDD1.txt");  // Utilisation directe du fichier dans le répertoire src

            // Lecture du fichier d'entrée avec Scanner
            Scanner sc = new Scanner(file);

            // Vérification si le fichier est vide
            if (!sc.hasNextLine()) {
                System.out.println("Erreur : le fichier est vide.");
                return;
            }

            // Lecture du nombre d'équipes
            int n = Integer.parseInt(sc.nextLine().trim());  // Nombre d'équipes
            if (n <= 0) {
                System.out.println("Erreur : nombre d'équipes invalide.");
                return;
            }

            List<Equipe> equipes = new ArrayList<>();

            // Lecture des informations sur chaque équipe
            for (int i = 0; i < n; i++) {
                if (!sc.hasNextLine()) {
                    System.out.println("Erreur : données manquantes pour l'équipe " + (i + 1));
                    return;
                }

                String[] line = sc.nextLine().split(" ");
                if (line.length < 4 + n) {  // Vérifie si la ligne contient toutes les données nécessaires
                    System.out.println("Erreur : ligne mal formatée pour l'équipe " + (i + 1));
                    return;
                }

                String nom = line[1];  // Nom de l'équipe
                int victoires = Integer.parseInt(line[2]);  // Nombre de victoires
                int matchsRestants = Integer.parseInt(line[3]);  // Nombre de matchs restants
                int[] matchsContre = new int[n];  // Nombre de matchs restants contre chaque équipe

                // Lecture des matchs restants entre cette équipe et les autres
                for (int j = 0; j < n; j++) {
                    int matchsRestantsContre = Integer.parseInt(line[4 + j]);
                    // Si le match contre soi-même, on met 0
                    matchsContre[j] = (matchsRestantsContre == -1) ? 0 : matchsRestantsContre;
                }

                // Création de l'objet Equipe et ajout à la liste
                equipes.add(new Equipe(nom, victoires, matchsRestants, matchsContre));
            }

            // Fermeture du scanner après lecture
            sc.close();

            // Création du championnat
            Championnat championnat = new Championnat(equipes);

            // Pour chaque équipe, tester l'élimination
            for (Equipe equipe : equipes) {
                // Création du réseau de flot pour l'équipe en question
                ReseauTransport reseau = championnat.creerReseauPourEquipe(equipe);  // Création du réseau
                FlowNetwork network = reseau.buildFlowNetwork(equipe);  // Construction du réseau de flot

                // Calcul du flot maximum avec Ford-Fulkerson
                FordFulkerson maxFlow = new FordFulkerson(network, reseau.getSource(), reseau.getSink());

                // Vérification de l'élimination
                if (reseau.estEliminee(maxFlow)) {
                    System.out.println("L'équipe " + equipe.getNom() + " est éliminée.");
                } else {
                    System.out.println("L'équipe " + equipe.getNom() + " n'est pas éliminée.");
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Erreur : le fichier d'entrée est introuvable. Vérifiez le chemin.");
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier.");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Une erreur inattendue s'est produite.");
            e.printStackTrace();
        }
    }
}
