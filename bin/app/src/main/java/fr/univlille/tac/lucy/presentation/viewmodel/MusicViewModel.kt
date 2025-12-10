package fr.univlille.tac.lucy.presentation.viewmodel

import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.repository.MusicRepository
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

class MusicViewModel(
    private val repository: MusicRepository
) : ViewModel() {


    private val _topTracks = MutableStateFlow<List<MusicTrack>>(emptyList())
    val topTracks: StateFlow<List<MusicTrack>> = _topTracks

    init {
        loadTop100()
    }


    private fun loadTop100() {
        viewModelScope.launch {
            try {
                val result = repository.getOrRefreshTop100()
                _topTracks.value = result

                Log.d("VM", "Top100 chargé (${result.size}) musiques")
            } catch (e: IOException) {
                Log.e("VM", "Erreur réseau lors du chargement du Top100", e)
            } catch (e: HttpException) {
                Log.e("VM", "Erreur HTTP lors du chargement du Top100", e)
            } catch (e: Exception) {
                Log.e("VM", "Erreur inconnue lors du chargement du Top100", e)
            }
        }
    }

}
