sequenceDiagram
    autonumber
    participant UI as HomeScreen (UI)
    participant VM as MusicViewModel
    participant Repo as MusicRepository
    participant DAO as TrackDao
    participant API as ApiService
    participant Pref as UserPreferencesRepository
    participant UIState as UI State
    participant Snackbar as SnackbarHost

    %% Début : lancement UI en offline
    UI->>VM: onStart()
    VM->>Repo: isOnline ?
    Repo-->>VM: false
    VM->>Repo: getTopTracks() (offline)
    Repo->>DAO: getAllTracks()
    DAO-->>Repo: List<MusicTrack> (peut être vide)
    Repo-->>VM: Flow<List<MusicTrack>>
    
    alt Base vide
        VM->>UIState: emit(EmptyOffline)
        UI->>UI: Affiche "Pas de données à afficher (hors connexion)"
        VM->>Snackbar: showSnackbar("Mode hors connexion")
    else Base non vide
        VM->>UIState: emit(SuccessOffline)
        UI->>UI: Affiche liste locale
        VM->>Snackbar: showSnackbar("Mode hors connexion")
    end

    %% Passage en ligne
    VM->>Repo: isOnline ?
    Repo-->>VM: true
    VM->>UIState: emit(Loading)
    VM->>Repo: getTopTracks() (online)
    Repo->>API: search("top")
    API-->>Repo: List<MusicTrack>
    Repo->>DAO: reload database if empty via initializeDatabaseIfEmpty()
    DAO-->>Repo: database updated
    Repo-->>VM: Flow<List<MusicTrack>> (API results)
    VM->>UIState: emit(SuccessOnline)
    UI->>UI: Affiche liste provenant de l'API
    VM->>Snackbar: showSnackbar("Connexion rétablie")

    %% Tri & préférences utilisateur
    VM->>Pref: getSortTypeFlow()
    Pref-->>VM: sortType
    VM->>UIState: emit(SortedList)
    UI->>UI: Affiche liste triée selon préférences

