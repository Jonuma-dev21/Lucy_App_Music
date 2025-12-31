sequenceDiagram
    autonumber
    participant UI as HomeScreen (UI)
    participant VM as MusicViewModel
    participant Repo as MusicRepository
    participant DAO as TrackDao
    participant API as ApiService
    participant Pref as UserPreferencesRepository
    participant UIState as UI State

    %% Début : lancement UI
    UI->>VM: onStart()
    VM->>UIState: emit(Loading)

    %% Vérification réseau
    VM->>Repo: observeIsOnline()
    Repo-->>VM: true

    %% Mode online : récupération topTracks
    VM->>Repo: getTopTracks()
    Repo->>API: search(term="top")
    API-->>Repo: ITunesResponse
    Repo-->>VM: Flow<List<Track>> (topTracks)
    
    %% Reload de la base en parallèle
    VM->>VM: reloadIfEmpty()
    VM->>Repo: initializeDatabaseIfEmpty()
    Repo->>DAO: getAllTracks()
    DAO-->>Repo: tracks list
    Repo->>DAO: insertAll(tracks) if empty
    Repo-->>VM: confirmation reload done

    %% Appliquer tri utilisateur
    VM->>Pref: sortTypeFlow
    Pref-->>VM: dernier tri choisi

    %% Emission UI
    VM->>UIState: emit(Refreshing)
    VM->>UIState: emit(Success)
    UI->>UI: Render list (topTracks from API)
    UI->>UI: Show Snackbar "Connexion rétablie"

    %% Action utilisateur : partager un track
    UI->>VM: onTrackClicked(track)
    VM->>UI: triggerShareIntent(track)

