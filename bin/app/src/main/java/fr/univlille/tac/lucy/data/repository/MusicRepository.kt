package fr.univlille.tac.lucy.data.repository
import fr.univlille.tac.lucy.data.model.MusicTrack
import fr.univlille.tac.lucy.data.network.RetrofitInstance
import fr.univlille.tac.lucy.domain.repository.IMusicRepository


class MusicRepository : IMusicRepository {

    override suspend fun getTracks(term: String): List<MusicTrack> {
        val response = RetrofitInstance.api.searchTracks(term)
       return response.results.map { it.toMusicTrack() }
    }
}
