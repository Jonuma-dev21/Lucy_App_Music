package fr.univlille.tac.lucy.data.repository
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance.api
import fr.univlille.tac.lucy.data.db.dao.FavoriteTrackDao
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.db.entities.FavoriteTrack
import fr.univlille.tac.lucy.data.mappers.toDomain
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.domain.repository.IMusicRepository
import kotlinx.coroutines.flow.map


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


        dao.insertTrack(remote.toEntity())

      return remote
    }

    suspend fun getOrRefreshTop100(): List<MusicTrack> {


        val count = dao.countTracks()

        if (count == 0) {

            val response = RetrofitInstance.api.searchTracks("top")

            val tracks = response.results
                .take(100)

            dao.clearAll()
            dao.insertAll(tracks.map { it.toEntity() })

            return tracks.map { it }
        }

        return dao.getAllTracks().map { it.toDomain() }
    }




}
