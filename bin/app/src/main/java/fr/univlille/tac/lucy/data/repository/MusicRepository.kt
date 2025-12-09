package fr.univlille.tac.lucy.data.repository
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance.api
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.mappers.toDomain
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.domain.repository.IMusicRepository


class MusicRepository (private val dao: TrackDao) {

     suspend fun getTracks(term: String): List<MusicTrack> {
        val response = RetrofitInstance.api.searchTracks(term)
       return response.results.map { it }
    }

   suspend fun getTrack(term: String): MusicTrack {

        val local = dao.getTrackByName(term)
        if (local != null) {
            return local.toDomain()   // Mapper vers le domaine
        }


        val response = api.searchOneTrack(term)
        val remote = response.results.firstOrNull()
            ?: throw Exception("Track not found")


        dao.insert(remote.toEntity())


      //return remote.toDomain()
       return MusicTrack(
       )
    }

}
