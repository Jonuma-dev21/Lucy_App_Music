package fr.univlille.tac.lucy.data.repository
import android.util.Log
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance.api
import fr.univlille.tac.lucy.data.db.dao.FavoriteTrackDao
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.db.entities.FavoriteTrack
import fr.univlille.tac.lucy.data.mappers.toDomain
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.domain.repository.IMusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map


class MusicRepository(private val dao: TrackDao) {

    val allTracks: Flow<List<MusicTrack>> = dao.getAllTracks()
        .map { list -> list.map { it.toDomain() } }

    val favoriteTracks: Flow<List<MusicTrack>> = dao.getFavoriteTracks()
        .map { list -> list.map { it.toDomain() } }

    fun getTrack(name: String): Flow<MusicTrack?> = dao.getTrackByName(name)
        .map { it?.toDomain() }

    suspend fun addOrUpdateTrack(track: MusicTrack) {
        dao.insertTrack(track.toEntity())
    }

    fun getTopTracks(): Flow<List<MusicTrack>> {

        val networkFlow: Flow<List<MusicTrack>?> = flow {
            try {
                Log.d("NETWORK", "Appel API fetchTopTracks")
                val response = RetrofitInstance.api.search("top")
                emit(response.results)
            } catch (e: Exception) {
                emit(null)
            }
        }

        return combine(
            favoriteTracks,
            networkFlow,
            allTracks
        ) { favorites, apiTracks, dbTracks ->

            val sourceTracks = apiTracks ?: dbTracks

            val combined = sourceTracks.map { track ->
                favorites.find { it.id == track.id } ?: track
            }

            val missingFavorites =
                favorites.filter { fav -> combined.none { it.id == fav.id } }

            (combined + missingFavorites)
                .distinctBy { it.id }
                .take(100)

        }.flowOn(Dispatchers.IO)
    }


    suspend fun initializeDatabaseIfEmpty() {
        val count = dao.countTracks()
        if (count == 0) {
            try {
                val response = RetrofitInstance.api.searchTracks("top")
                val tracks = response.results
                dao.insertAll(tracks.map { it.toEntity() })
                Log.d("Repository", "Database initialized with ${tracks.size} tracks")
            } catch (e: Exception) {
                Log.e("Repository", "Impossible de charger les données initiales", e)
            }
        }
    }

    suspend fun toggleFavorite(track: MusicTrack) {
        dao.updateFavorite(
            trackId = track.id,
            isFavorite = !track.isFavorite
        )
    }

    fun searchLocal(query: String): Flow<List<MusicTrack>> {
        return dao.searchTracks(query)
            .map { list -> list.map { it.toDomain() } }
    }

    fun searchRemote(query: String): Flow<List<MusicTrack>> = flow {
        val response = api.searchTracks(query)
        emit(response.results)
    }.flowOn(Dispatchers.IO)

    suspend fun insertIfNotExists(track: MusicTrack) {
        val existe = dao.getTrackById(track.id)
        if (existe == null) {
            dao.insertTrack(track.toEntity())
        }
    }

}
