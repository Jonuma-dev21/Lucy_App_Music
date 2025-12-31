```mermaid
---
config:
  theme: neutral
---
classDiagram
direction TB
	namespace Presentation {
        class HomeScreen {
        }

        class SearchScreen {
        }

        class FavoriteScreen {
        }

        class MusicViewModel {
	        +topTracks : StateFlow~List~Track~~
	        +favoriteTracks : StateFlow~List~Track~~
	        +isOnline : StateFlow~Boolean~
	        +toggleFavorite(track)
        }

        class SearchViewModel {
	        +query : StateFlow~String~
	        +searchMode : StateFlow~SearchMode~
	        +results : StateFlow~List~Track~~
        }

	}
	namespace Domain {
        class IMusicRepository {
	        +getTopTracks() Flow~List~Track~~
	        +toggleFavorite(track)
        }

        class ISearchRepository {
	        +searchLocal(query) Flow~List~Track~~
	        +searchRemote(query) Flow~List~Track~~
        }

        class IUserPreferencesRepository {
	        +sortTypeFlow : Flow~SortType~
	        +setSortType(type)
        }

	}
	namespace Data {
        class MusicRepository {
	        +getTopTracks() Flow~List~Track~~
	        +toggleFavorite(track)
	        +exportFavoritesToJson(uri)
	        +importFavoritesFromJson(uri)
        }

        class SearchRepository {
	        +searchLocal(query) Flow~List~Track~~
	        +searchRemote(query) Flow~List~Track~~
        }

        class UserPreferencesRepository {
	        +sortTypeFlow : Flow~SortType~
	        +setSortType(type)
        }

        class TrackDao {
	        +getAllTracks() Flow~List~TrackEntity~~
	        +getFavoriteTracks() Flow~List~TrackEntity~~
	        +insertTrack(entity)
        }

        class TrackEntity {
	        id : String
	        title : String
	        isFavorite : Boolean
        }

        class ApiService {
	        +search(term) ITunesResponse
        }

        class NetworkManager {
	        +isOnline : Flow~Boolean~
        }

        class TrackMapper {
	        +toDomain()
	        +toEntity()
        }

	}

	<<interface>> IMusicRepository
	<<interface>> ISearchRepository
	<<interface>> IUserPreferencesRepository

    MusicViewModel --> IMusicRepository
    MusicViewModel --> IUserPreferencesRepository
    SearchViewModel --> ISearchRepository
    IMusicRepository <|.. MusicRepository
    ISearchRepository <|.. SearchRepository
    IUserPreferencesRepository <|.. UserPreferencesRepository
    MusicRepository --> TrackDao
    MusicRepository --> ApiService
    MusicRepository --> NetworkManager
    MusicRepository --> TrackMapper
    SearchRepository --> MusicRepository
    TrackDao --> TrackEntity
    TrackEntity --> TrackMapper
    HomeScreen --> MusicViewModel
    FavoriteScreen --> MusicViewModel
    SearchScreen --> SearchViewModel
```
