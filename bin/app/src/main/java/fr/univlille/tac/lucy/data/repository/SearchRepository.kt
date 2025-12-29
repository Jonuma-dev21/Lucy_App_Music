package fr.univlille.tac.lucy.data.repository

import fr.univlille.tac.lucy.data.api.model.MusicTrack
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class SearchRepository(
    private val musicRepository: MusicRepository
) {

    fun search(
        query: String,
        isRemote: Boolean
    ): Flow<List<MusicTrack>> {
        if (query.isBlank()) {
            return flowOf(emptyList())
        }

        return if (isRemote) {
            searchRemote(query)
        } else {
            searchLocal(query)
        }
    }

    private fun searchLocal(query: String): Flow<List<MusicTrack>> {
        return musicRepository.searchLocal(query)
    }

    private fun searchRemote(query: String): Flow<List<MusicTrack>> {
        return musicRepository.searchRemote(query)
    }

    suspend fun toggleFavorite(track: MusicTrack) {
       musicRepository.toggleFavorite(track)
    }

    suspend fun onTrackClicked(track: MusicTrack, isRemote: Boolean) {
        if (isRemote) {
            musicRepository.insertIfNotExists(track)

        }
    }
}

