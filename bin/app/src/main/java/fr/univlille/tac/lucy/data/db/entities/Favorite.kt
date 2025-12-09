package fr.univlille.tac.lucy.data.db.entities

import androidx.room.*

@Entity(
    tableName = "favorites",
    foreignKeys = [
        ForeignKey(
            entity = TrackEntity::class,
            parentColumns = ["id"],
            childColumns = ["trackId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("trackId")]
)
data class FavoriteTrack(
    @PrimaryKey val trackId: String
)
