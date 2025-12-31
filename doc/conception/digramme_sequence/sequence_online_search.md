sequenceDiagram
    autonumber
    participant UI as SearchScreen (UI)
    participant VM as SearchViewModel
    participant RepoS as SearchRepository
    participant RepoM as MusicRepository
    participant DAO as TrackDao
    participant API as ApiService
    participant Pref as UserPreferencesRepository
    participant UIState as UI State

    %% Début : utilisateur saisit une query
    UI->>VM: updateQuery("top hits")
    VM->>VM: _query.value = "top hits"
    
    %% L'utilisateur sélectionne le mode Remote
    UI->>VM: setSearchMode(SearchMode.REMOTE)
    VM->>VM: _searchMode.value = REMOTE

    %% Observation de l'état online
    VM->>RepoS: observe isOnline
    RepoS-->>VM: true

    %% Recherche en ligne
    VM->>RepoS: search(query="top hits", isRemote=true, isOnline=true)
    RepoS->>RepoM: searchRemote(query="top hits")
    RepoM->>API: search(term="top hits", entity="music", limit=10)
    API-->>RepoM: ITunesResponse(results)
    RepoM-->>RepoS: List<MusicTrack>
    RepoS-->>VM: Flow<List<MusicTrack>>

    %% Emission des résultats vers l'UI
    VM->>UIState: emit(Loading)
    VM->>UIState: emit(Success)
    UI->>UI: Render list (top hits)

    %% Action utilisateur : cliquer sur un track
    UI->>VM: onTrackClicked(track)
    VM->>RepoS: onTrackClicked(track, isRemote=true)
    RepoS->>RepoM: insertIfNotExists(track)
    RepoM->>DAO: insertTrack(track)
    DAO-->>RepoM: confirmation insert
    RepoM-->>RepoS: confirmation
    RepoS-->>VM: confirmation

