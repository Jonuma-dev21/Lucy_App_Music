package fr.univlille.tac.lucy.presentation.viewmodel

import android.net.Uri
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.repository.MusicRepository
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univlille.tac.lucy.data.api.model.SortType
import fr.univlille.tac.lucy.data.repository.UserPreferencesRepository
import fr.univlille.tac.lucy.presentation.ui.model.SearchMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException
import java.io.File

class MusicViewModel(
    private val repository: MusicRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    val sortType: StateFlow<SortType> =
        preferencesRepository.sortTypeFlow
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = SortType.RECENT
            )

    val topTracks: StateFlow<List<MusicTrack>> =
        combine(
            repository.getTopTracks(),
            sortType
        ) { tracks, sort ->
            when (sort) {
                SortType.FAVORITE ->
                    tracks.sortedByDescending { it.isFavorite }

                SortType.ALPHANUMERIC ->
                    tracks.sortedBy { it.title.lowercase() }

                SortType.RECENT ->
                    tracks
            }
        }.stateIn(
            viewModelScope,
            SharingStarted.Lazily,
            emptyList()
        )

    val allTracks: StateFlow<List<MusicTrack>> =
        repository.allTracks
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = emptyList()
            )

    val favoriteTracks: StateFlow<List<MusicTrack>> = repository.favoriteTracks
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())


    val isOnline: StateFlow<Boolean> =
        repository.isOnline
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), true)


    init {
        viewModelScope.launch {
           // repository.initializeDatabaseIfEmpty()
        }
    }

    fun loadData(){
        viewModelScope.launch {
             repository.initializeDatabaseIfEmpty()
        }
    }

    fun onTrackClicked(track: MusicTrack) {
        viewModelScope.launch {
            repository.insertIfNotExists(track)
        }
    }

    fun toggleFavorite(track: MusicTrack) {
        viewModelScope.launch {
            repository.toggleFavorite(track)
        }
    }

    fun setSortType(sortType: SortType) {
        viewModelScope.launch {
            preferencesRepository.saveSortType(sortType)
        }
    }

    fun searchTrack(term: String) {
        viewModelScope.launch {
            try {
                val track = repository.getTrack(term)

            } catch (e: Exception) {
                Log.e("MusicViewModel", "Erreur lors de la recherche du track", e)
            }
        }
    }


    fun exportFavorites(uri: Uri) {
        viewModelScope.launch {
            repository.exportFavoritesToJson(uri)
        }
    }

    fun importFavorites(uri: Uri) {
        viewModelScope.launch {
            try {
                repository.importFavoritesFromJson(uri)
            } catch (e: Exception) {
                Log.e("IMPORT", "Erreur import JSON", e)
            }
        }
    }


}
