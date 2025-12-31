package fr.univlille.tac.lucy.data.repository
import android.content.Context
import android.net.Uri
import android.os.Environment
import android.util.Log
import androidx.compose.ui.platform.LocalContext
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import fr.univlille.tac.lucy.data.api.model.FavoriteExport
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance
import fr.univlille.tac.lucy.data.api.network.RetrofitInstance.api
import fr.univlille.tac.lucy.data.api.network.manager.NetworkManager
import fr.univlille.tac.lucy.data.db.dao.FavoriteTrackDao
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.db.entities.FavoriteTrack
import fr.univlille.tac.lucy.data.mappers.toDomain
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.domain.repository.IMusicRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import java.io.File


class MusicRepository(private val dao: TrackDao,  private val networkManager: NetworkManager, private val context: Context) {


    val allTracks: Flow<List<MusicTrack>> = dao.getAllTracks()
        .map { list -> list.map { it.toDomain() } }

    val favoriteTracks: Flow<List<MusicTrack>> = dao.getFavoriteTracks()
        .map { list -> list.map { it.toDomain() } }

    val isOnline: Flow<Boolean> = networkManager.isOnline

    fun getTrack(name: String): Flow<MusicTrack?> = dao.getTrackByName(name)
        .map { it?.toDomain() }

    suspend fun addOrUpdateTrack(track: MusicTrack) {
        dao.insertTrack(track.toEntity())
    }

    fun getTopTracks(): Flow<List<MusicTrack>> {

        val networkFlow: Flow<List<MusicTrack>?> =
            networkManager.isOnline.flatMapLatest { online ->
                if (online) {
                    flow {
                        try {
                            Log.d("NETWORK", "Online → API")
                            val response = RetrofitInstance.api.search("top")
                            emit(response.results)
                        } catch (e: Exception) {
                            Log.e("NETWORK", "API error", e)
                            emit(null)
                        }
                    }
                } else {
                    Log.d("NETWORK", "Offline → no API")
                    flowOf(null)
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
                favorites.filter { fav ->
                    combined.none { it.id == fav.id }
                }

            (combined + missingFavorites)
                .distinctBy { it.id }


        }.flowOn(Dispatchers.IO)
    }



    suspend fun initializeDatabaseIfEmpty() {
        val count = dao.countTracks()
        if (count == 0) {
            try {
                val response = RetrofitInstance.api.search("top")
                val tracks = response.results
                dao.insertAll(tracks.map { it.toEntity() })
                Log.d("Repository", "Database initialized with ${tracks.size} tracks")
            } catch (e: Exception) {
                Log.e("Repository", "Impossible de charger les données initiales", e)
            }
        }
    }

    suspend fun toggleFavorite(track: MusicTrack) {
        val existing = dao.getTrackByIdOnce(track.id)

        if (existing != null) {

            dao.updateFavorite(
                trackId = track.id,
                isFavorite = !existing.isFavorite
            )
        } else {

            dao.insertTrack(
                track.copy(isFavorite = true).toEntity()
            )
        }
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
        val existe = dao.getTrackByIdOnce(track.id)
        if (existe == null) {
            dao.insertTrack(track.toEntity())
        }
    }

    suspend fun removeAll()
    {
        dao.clearAll()
    }

    suspend fun exportFavoritesToJson(uri: Uri) {
        val favorites = dao.getFavoriteTracksOnce()
            .map { it.toDomain() }

        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        val type = Types.newParameterizedType(
            List::class.java,
            MusicTrack::class.java
        )

        val adapter = moshi.adapter<List<MusicTrack>>(type)

        val json = adapter.indent("  ").toJson(favorites)

        context.contentResolver.openOutputStream(uri)?.use { output ->
            output.write(json.toByteArray())
        }
    }

    suspend fun importFavoritesFromJson(uri: Uri) {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()

        val type = Types.newParameterizedType(
            List::class.java,
            MusicTrack::class.java
        )

        val adapter = moshi.adapter<List<MusicTrack>>(type)

        val json = context.contentResolver
            .openInputStream(uri)
            ?.bufferedReader()
            ?.use { it.readText() }
            ?: return

        val tracks = adapter.fromJson(json) ?: return

        tracks.forEach { track ->
            val favoriteTrack = track.copy(isFavorite = true)
            dao.insertTrack(favoriteTrack.toEntity())
        }
    }



}
