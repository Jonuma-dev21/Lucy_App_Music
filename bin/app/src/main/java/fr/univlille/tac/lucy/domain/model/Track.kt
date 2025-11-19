package fr.univlille.tac.lucy.domain.model

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val imageUrl: String,
    val previewUrl: String,
    val isFavorite: Boolean = false
)