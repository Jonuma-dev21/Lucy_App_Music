package fr.univlille.tac.lucy.data.db.dao


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import fr.univlille.tac.lucy.data.db.entities.TrackEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface TrackDao {

    @Query("SELECT * FROM tracks")
    suspend fun getAllTracks(): List<TrackEntity>

    @Query("SELECT * FROM tracks WHERE title LIKE '%' || :name || '%' LIMIT 1")
    suspend fun getTrackByName(name: String): TrackEntity?

    @Query("SELECT COUNT(*) FROM tracks")
    suspend fun countTracks(): Int

    @Query("SELECT * FROM tracks WHERE id = :id LIMIT 1")
    suspend fun getTrackById(id: String): TrackEntity?

    @Query("""
        SELECT tracks.* FROM tracks
        INNER JOIN favorites
        ON tracks.id = favorites.trackId
    """)
    suspend fun getFavoriteTracks(): List<TrackEntity>

    @Query("""
    SELECT tracks.* FROM tracks
    INNER JOIN favorites
    ON tracks.id = favorites.trackId
""")
    fun getFavoriteTracksFlow(): Flow<List<TrackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTrack(track: TrackEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tracks: List<TrackEntity>)

    @Delete
    suspend fun deleteTrack(track: TrackEntity)

    @Query("DELETE FROM tracks WHERE title LIKE '%' || :keyword || '%'")
    suspend fun deleteTracksByKeyword(keyword: String)

    @Query("DELETE FROM tracks")
    suspend fun clearAll()

}