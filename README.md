# Gestion de notes en Java

## Contexte du projet

Ce projet a été réalisé dans le cadre d'un TP sur l'utilisation de Git et GitHub pour sauvegarder, organiser et suivre l'évolution d'un projet informatique.

Il s'agit d'une application en console développée en Java avec Apache NetBeans. Elle permet à un élève d'enregistrer ses notes et de calculer sa moyenne pondérée en fonction des coefficients.

## Objectifs

- Développer un programme fonctionnel avec un menu interactif.
- Ajouter, afficher et supprimer des notes.
- Calculer une moyenne pondérée par les coefficients.
- Éviter les erreurs liées aux saisies numériques incorrectes.
- Utiliser Git et GitHub pour suivre les différentes étapes du développement.
- Documenter le projet avec un fichier README.

## Fonctionnalités

Le programme propose les fonctionnalités suivantes :

- Ajouter une note : saisir la matière, la note sur 20 et son coefficient.
- Afficher les notes : afficher la liste numérotée des notes enregistrées.
- Calculer la moyenne : calculer la moyenne pondérée en tenant compte des coefficients.
- Supprimer une note :supprimer une note à partir de son numéro.
- Quitter : fermer le programme.

Le programme vérifie les saisies numériques et accepte la virgule comme séparateur décimal.

## Technologies utilisées

- Java : langage de programmation.
- Apache NetBeans: environnement de développement.
- Git : gestion des versions du projet.
- GitHub : hébergement du dépôt et suivi de l'historique.
- GitHub Desktop : gestion des commits et envoi des modifications.

## Organisation du projet

Les principaux fichiers du projet sont :

- `Main.java` : contient le menu principal et les méthodes de gestion des notes.
- `Note.java` : représente une note avec sa matière, sa valeur et son coefficient.
- `README.md` : présente le projet et son fonctionnement.

Les fichiers Java de la version finale se trouvent dans le dossier `src`.

## Calcul de la moyenne pondérée

La moyenne est calculée en multipliant chaque note par son coefficient, puis en divisant la somme obtenue par la somme des coefficients.

Exemple :

Avec une note de 12/20 de coefficient 2 et une note de 16/20 de coefficient 1 :

`(12 × 2 + 16 × 1) / (2 + 1) = 13,33/20`

## Tests réalisés

Les tests manuels effectués dans NetBeans portent sur :

- L'ajout de plusieurs notes.
- L'affichage de la liste des notes.
- Le calcul de la moyenne pondérée.
- La suppression d'une note.
- La saisie de caractères à la place d'un nombre.
- La fermeture du programme.

## Gestion des versions

Git et GitHub ont été utilisés tout au long du développement afin de conserver l'historique des modifications.

Le projet comporte plusieurs commits correspondant aux différentes étapes : création du dépôt, ajout de la classe `Note`, gestion des notes, calcul de la moyenne, suppression, contrôle des saisies, documentation et version finale.

## Limites et améliorations possibles

Plusieurs améliorations pourraient être ajoutées :

- Enregistrer les notes dans un fichier pour les conserver après la fermeture du programme.
- Vérifier que le nom de la matière n'est pas vide.
- Permettre de modifier une note existante.
- Calculer une moyenne par matière.


