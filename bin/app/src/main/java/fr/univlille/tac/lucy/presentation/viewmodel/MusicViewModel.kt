package fr.univlille.tac.lucy.presentation.viewmodel

import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.repository.MusicRepository
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

class MusicViewModel(
    private val repository: MusicRepository
) : ViewModel() {

    // StateFlow exposé à l'UI
    val topTracks: StateFlow<List<MusicTrack>> = repository.getTopTracks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Lazily,
            initialValue = emptyList()
        )

    val favoriteTracks: StateFlow<List<MusicTrack>> = repository.favoriteTracks
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    init {
        viewModelScope.launch {
            repository.initializeDatabaseIfEmpty()
        }
    }


    fun toggleFavorite(track: MusicTrack) {
        viewModelScope.launch {
            repository.toggleFavorite(track)
        }
    }



    fun searchTrack(term: String) {
        viewModelScope.launch {
            try {
                val track = repository.getTrack(term) // fonction API + fallback DB
                // Mettre à jour topTracks ou un StateFlow séparé selon l'usage
            } catch (e: Exception) {
                Log.e("MusicViewModel", "Erreur lors de la recherche du track", e)
            }
        }
    }
}
