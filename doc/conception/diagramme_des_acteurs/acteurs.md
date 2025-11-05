# Diagramme des acteurs et de leurs cas d'utilisations

#### Internaute

```mermaid
graph TD
    %% --------------------------
    %% Internaute
    %% --------------------------
    I[Internaute]

    %% Cas d'utilisation Internaute
    I --> RC([Rechercher musique])
    I --> VP([Voir playlists publiques])
    I --> CC([Creer compte])

```
#### Utilisateur

```mermaid
graph TD
    I[Internaute]
    %% --------------------------
    %% Utilisateur (extends Internaute)
    %% --------------------------
    U[Utilisateur]
    U -.-> I

    %% Cas d'utilisation Utilisateur
    U --> CP([Creer playlist])
    U --> EC([Ecouter extrait])
    U --> AF([Ajouter aux favoris])
    U --> HE([Historique d'ecoute])
```

#### Createur

```mermaid
graph TD
    U[Utilisateur]
    %% --------------------------
    %% Createur (extends Utilisateur)
    %% --------------------------
    C[Createur]
    C -.-> U

    %% Cas d'utilisation Createur
    C --- UM([Uploader musique])
    %%C --- GA([Gerer les musique])
    C --- VS([Voir statistiques])
```

#### Administrateur

```mermaid
graph TD
    U[Utilisateur]
    %% --------------------------
    %% Administrateur(extends Utilisateur)
    %% --------------------------
    A[Administrateur]
    A -.-> U
    %% Cas d'utilisation Administrateur
    A --- SM([Supprimer/moderer musique])
    A --- GU([Gerer comptes utilisateurs])
    A --- VSG([Voir statistiques globales])
```