# TP Gestion Pressing

## Contexte
Ce mini-projet s'inscrit dans le cadre du TP de Conception et Programmation Objet (2ème année EPF). Il simule le suivi des vêtements confiés à un pressing afin de savoir à tout moment si un habit est encore en cours de traitement ou prêt à être récupéré.

## Objectifs
- Modéliser un vêtement et son état d'avancement en programmation orientée objet (Java).
- Formaliser la logique de gestion dans un fichier algorithmique (`src/gestion_pressing.algo`).
- Versionner le projet avec Git/GitHub (au moins 5 commits distincts sur `main` et une release figée).

## Fonctionnalités
- Création d'un vêtement avec son libellé (ex. `Costume noir`, `Chemise blanche`) et un état initial *En traitement*.
- Passage de l'état *En traitement* à *Prêt à récupérer* (`marquerPret()`).
- Vérification lors du retrait (`recuperer()`) : empêche la récupération si l'habit n'est pas encore prêt.
- Affichage clair de l'état courant dans la console (`toString()`).

## Technologies & Structure
- **Langage :** Java (compilé et exécuté sous Apache NetBeans)
- **Gestion de versions :** Git & GitHub
- **Structure du dépôt :**
  - `src/gestion_pressing.algo` : algorithme de gestion des états
  - `Vetement.java` : classe métier représentant un habit
  - `Main.java` : scénarios de test et exécution console
  - `README.md` : présentation du projet
