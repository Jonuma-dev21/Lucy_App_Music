# Cas d’utilisation : Voir playlists publiques

## Acteur principal
**Internaute**

## Acteurs secondaires
- Système de gestion des playlists (serveur de contenu)
- Interface utilisateur de l’application Lucy

---

## Objectif
L’internaute souhaite consulter les playlists publiques partagées par d’autres utilisateurs ou créateurs afin de découvrir de nouvelles musiques.

---

## Préconditions
- L’application Lucy est ouverte et connectée au réseau.  
- Le catalogue de playlists publiques est disponible et accessible.  

---

## Postconditions
- Les playlists publiques sont affichées à l’écran.  
- L’internaute peut parcourir, écouter un extrait ou consulter le détail d’une playlist choisie.

---

## Scénario nominal
1. L’internaute sélectionne la section **“Playlists publiques”** depuis la page d’accueil.  
2. Le système interroge la base de données des playlists publiques.  
3. Le système renvoie la liste des playlists avec leur titre, créateur, et illustration.  
4. L’application affiche les playlists dans une grille ou une liste.  
5. L’internaute choisit une playlist pour en consulter le contenu.  
6. Le système affiche les morceaux de la playlist sélectionnée.  
7. L’internaute peut écouter un extrait ou marquer la playlist comme “intéressante”.

---

## Scénarios alternatifs

### 1a. Aucune playlist publique disponible
1. Le système ne trouve aucune playlist publique à afficher.  
2. L’application affiche un message : “Aucune playlist publique n’est disponible pour le moment.”  
3. L’internaute peut revenir à la page d’accueil ou réessayer plus tard.

### 2a. Problème de connexion au serveur
1. Le système détecte une erreur de réseau ou un serveur injoignable.  
2. L’application affiche un message : “Erreur de connexion. Veuillez vérifier votre réseau.”  
3. L’internaute peut réessayer ou passer en mode hors ligne (si supporté).

### 3a. Données incomplètes
1. Certaines playlists publiques ne contiennent pas d’informations valides (titre ou image manquants).  
2. Le système affiche quand même la playlist, mais en indiquant “informations indisponibles”.  
3. L’internaute peut tout de même consulter son contenu.

---

## Exigences supplémentaires
- Les playlists publiques doivent être chargées en **moins de 3 secondes**.  
- Le système doit permettre un **scroll infini** pour parcourir la liste.  
- L’affichage doit s’adapter à tous les formats d’écran (responsive).  
- Le cache local doit permettre la **consultation hors ligne des dernières playlists vues**.

[Retour <-](./../scenarios.md)