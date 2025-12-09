package fr.univlille.tac.lucy.presentation.viewmodel

import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.repository.MusicRepository
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MusicViewModel(
    private val repository: MusicRepository = MusicRepository()
) : ViewModel() {

    private val _tracks = MutableStateFlow<List<MusicTrack>>(emptyList())
    val tracks: StateFlow<List<MusicTrack>> = _tracks

    init {
        fetchTracks("sia")
    }

    private fun fetchTracks(term: String) {
        viewModelScope.launch {
            try {
                val result = repository.getTracks(term)
                _tracks.value = result


                result.forEach { track ->
                    Log.d("API_TEST", "Artwork URL: ${track.imageUrl}")
                }

            } catch (e: Exception) {
                Log.e("API_TEST", "Erreur API iTunes", e)
            }
        }
    }
}
