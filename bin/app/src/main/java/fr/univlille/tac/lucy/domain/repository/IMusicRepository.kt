package fr.univlille.tac.lucy.domain.repository

import fr.univlille.tac.lucy.data.api.model.MusicTrack


interface IMusicRepository {
    suspend fun getTracks(term: String): List<MusicTrack>

}
