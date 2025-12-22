package fr.univlille.tac.lucy.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.repository.SearchRepository
import fr.univlille.tac.lucy.presentation.ui.model.SearchMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SearchViewModel(
    private val searchRepository: SearchRepository
) : ViewModel() {


    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query


    private val _searchMode = MutableStateFlow(SearchMode.LOCAL)
    val searchMode: StateFlow<SearchMode> = _searchMode





    val results: StateFlow<List<MusicTrack>> =
        combine(query, searchMode) { q, mode -> q to mode }
            .flatMapLatest { (q, mode) ->
                searchRepository.search(q, mode == SearchMode.REMOTE)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )


    fun updateQuery(value: String) {
        _query.value = value
    }


    fun setSearchMode(mode: SearchMode) {
        _searchMode.value = mode
    }

    fun onTrackClicked(track: MusicTrack) {
        viewModelScope.launch {
            searchRepository.onTrackClicked(
                track = track,
                isRemote = (_searchMode.value == SearchMode.REMOTE)
            )
        }
    }


    fun toggleFavorite(track: MusicTrack) {
        viewModelScope.launch {
       //     searchRepository.musicRepository.toggleFavorite(track)
        }
    }
}
