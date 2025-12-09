package fr.univlille.tac.lucy.data.db.dao


import androidx.room.*
import fr.univlille.tac.lucy.data.db.entities.FavoriteTrack

@Dao
interface FavoriteTrackDao {

    @Query("SELECT * FROM favorites")
    suspend fun getAllFavorites(): List<FavoriteTrack>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteTrack)

    @Delete
    suspend fun removeFavorite(favorite: FavoriteTrack)

    @Query("SELECT * FROM favorites WHERE trackId = :id LIMIT 1")
    suspend fun isFavorite(id: String): FavoriteTrack?
}

