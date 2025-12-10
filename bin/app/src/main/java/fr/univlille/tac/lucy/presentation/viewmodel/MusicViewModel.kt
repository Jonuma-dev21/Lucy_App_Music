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
    private val repository: MusicRepository
) : ViewModel() {


    private val _topTracks = MutableStateFlow<List<MusicTrack>>(emptyList())
    val topTracks: StateFlow<List<MusicTrack>> = _topTracks

    init {
        loadTop100()
    }

    /**
     * Charge le top 100 si la base est vide, sinon renvoie le contenu local.
     * La liste est observée en StateFlow pour l’UI.
     */
    private fun loadTop100() {
        viewModelScope.launch {
            try {
                val result = repository.getOrRefreshTop100()
                _topTracks.value = result

                Log.d("VM", "Top100 chargé (${result.size}) musiques")
            } catch (e: Exception) {
                Log.e("VM", "Erreur chargement Top100", e)
            }
        }
    }

}
