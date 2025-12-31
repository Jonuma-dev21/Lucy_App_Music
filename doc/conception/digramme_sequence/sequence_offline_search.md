sequenceDiagram
    autonumber
    participant UI as SearchScreen (UI)
    participant VM as SearchViewModel
    participant RepoS as SearchRepository
    participant RepoM as MusicRepository
    participant DAO as TrackDao
    participant API as ApiService
    participant UIState as UI State
    participant Snackbar as SnackbarHost

    %% Début : utilisateur saisit une query
    UI->>VM: updateQuery("top hits")
    VM->>VM: _query.value = "top hits"

    %% L'utilisateur sélectionne le mode Remote
    UI->>VM: setSearchMode(SearchMode.REMOTE)
    VM->>VM: _searchMode.value = REMOTE

    %% Observation de l'état online
    VM->>RepoS: observe isOnline
    RepoS-->>VM: false

    %% Tentative de recherche Remote en offline
    VM->>RepoS: search(query="top hits", isRemote=true, isOnline=false)
    RepoS-->>VM: flowOf(emptyList())

    %% Emission UIState pour informer l'utilisateur
    VM->>UIState: emit(Offline/Empty)
    UI->>UI: Render message "Impossible de rechercher : hors connexion"
    VM->>Snackbar: showSnackbar("Mode hors connexion")

    %% Reconnexion : état online détecté
    RepoS-->>VM: isOnline = true
    VM->>Snackbar: showSnackbar("Connexion rétablie")
    VM->>RepoS: search(query="top hits", isRemote=true, isOnline=true)
    RepoS->>RepoM: searchRemote(query="top hits")
    RepoM->>API: search(term="top hits", entity="music", limit=10)
    API-->>RepoM: ITunesResponse(results)
    RepoM-->>RepoS: List<MusicTrack>
    RepoS-->>VM: Flow<List<MusicTrack>>

    %% UI update avec données de l'API
    VM->>UIState: emit(Loading)
    VM->>UIState: emit(Success)
    UI->>UI: Render list (top hits)
    
    %% En parallèle, reload de la base locale pour fallback
    VM->>RepoM: initializeDatabaseIfEmpty()
    RepoM->>DAO: getAllTracks()
    DAO-->>RepoM: List<TrackEntity>
    RepoM-->>VM: confirmation

