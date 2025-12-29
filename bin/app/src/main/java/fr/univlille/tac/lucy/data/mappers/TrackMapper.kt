package fr.univlille.tac.lucy.data.mappers

import fr.univlille.tac.lucy.data.api.model.FavoriteExport
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.db.entities.TrackEntity

// Entity → Domain
fun TrackEntity.toDomain() = MusicTrack(
    id = id,
    title = title,
    artist = artist,
    album = album,
    duration = duration,
    imageUrl = imageUrl,
    previewUrl = previewUrl,
    isFavorite = isFavorite
)

// Domain → Entity
fun MusicTrack.toEntity() = TrackEntity(
    id = id,
    title = title,
    artist = artist,
    album = album,
    duration = duration,
    imageUrl = imageUrl,
    previewUrl = previewUrl,
    isFavorite = isFavorite
)

fun MusicTrack.toExport() = FavoriteExport(
    id = id,
    title = title,
    artist = artist,
    album = album,
    duration = duration,
    imageUrl = imageUrl,
    previewUrl = previewUrl
)
