# Élimination au baseball par flot maximal

Une équipe de baseball peut-elle encore **gagner sa division**, compte tenu des victoires actuelles et des matchs restants ? Le problème se ramène à un **flot maximal** dans un réseau de transport, résolu avec l'algorithme de **Ford-Fulkerson**.

## Principe

Pour chaque équipe testée, on construit un réseau :
source → matchs restants entre les autres équipes → équipes → puits.
L'équipe est éliminée si le flot maximal ne sature pas tous les arcs sortant de la source.

## Structure

```
src/
├── Main.java            # lecture d'une instance et affichage des résultats
├── Championnat.java     # données du championnat
├── Equipe.java
├── ReseauTransport.java # construction du réseau pour une équipe
├── FlowNetwork.java
├── Edge.java
├── FordFulkerson.java   # calcul du flot maximal
└── JDD1.txt … JDD3.txt  # jeux de données
rapport/rapport.pdf
```

Format d'une instance : nombre d'équipes, puis une ligne par équipe avec `id nom victoires matchs_restants` et le nombre de matchs restants contre chaque autre équipe.

## Utilisation

```bash
cd src
javac *.java
java Main          # utilise JDD1.txt (modifiable dans Main.java)
```

## Auteurs

- Gaya Yadel
- Melyssa Ben Hamoudi

*Master 1 ORO — Nantes Université, 2024-2025.*
