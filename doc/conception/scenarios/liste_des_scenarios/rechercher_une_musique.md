# Cas d’utilisation : Rechercher musique

## Acteur principal
**Internaute**

## Acteurs secondaires
- Système de recherche (moteur interne de Lucy)
- Système de gestion de la bibliothèque musicale (catalogue local / en ligne)

---

## Objectif
L’internaute souhaite trouver rapidement une musique, un artiste ou un album à partir d’un mot-clé saisi dans la barre de recherche de l’application Lucy.

---

## Préconditions
- L’application Lucy est ouverte et connectée au service de musique.  
- La base de données musicale (locale ou distante) est accessible.  

---

## Postconditions
- La liste des morceaux correspondant au mot-clé est affichée à l’utilisateur.  
- L’internaute peut lancer la lecture ou consulter les détails d’une musique trouvée.

---

## Scénario nominal
1. L’internaute saisit un mot-clé (titre, artiste, album) dans la barre de recherche.  
2. Le système de recherche transmet la requête au catalogue musical.  
3. Le catalogue filtre les morceaux correspondant au mot-clé.  
4. Le système renvoie les résultats sous forme de liste à l’application.  
5. L’application affiche la liste des musiques trouvées.  
6. L’internaute sélectionne un morceau pour en consulter les détails ou lancer la lecture.

---

## Scénarios alternatifs

### 1a. Aucun résultat trouvé
1. Le système informe l’internaute qu’aucun titre ne correspond à sa recherche.  
2. L’internaute peut reformuler sa recherche ou accéder à des suggestions automatiques.  

### 2a. Problème de connexion ou d’accès au catalogue
1. Le système de recherche signale une erreur de connexion à la base musicale.  
2. L’application affiche un message d’erreur : “Impossible d’accéder au catalogue.”  
3. L’internaute peut réessayer plus tard ou passer en mode hors ligne (si disponible).  

### 3a. Recherche trop large
1. Le système détecte trop de résultats (plus de 100).  
2. Il propose à l’internaute d’affiner la recherche avec des filtres (artiste, genre, durée…).

---

## Exigences supplémentaires
- Le moteur de recherche doit retourner les résultats en moins de **2 secondes**.  
- La recherche doit fonctionner même **en mode hors ligne** (catalogue local).  
- Le système doit gérer les **fautes de frappe** via une recherche floue (*fuzzy search*).  
- Les suggestions doivent apparaître dès **3 caractères saisis** (auto-complétion).

[Retour <-](./../scenarios.md)