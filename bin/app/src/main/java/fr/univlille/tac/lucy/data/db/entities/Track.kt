package fr.univlille.tac.lucy.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val imageUrl: String,
    val previewUrl: String,
    val isFavorite: Boolean = false
)

