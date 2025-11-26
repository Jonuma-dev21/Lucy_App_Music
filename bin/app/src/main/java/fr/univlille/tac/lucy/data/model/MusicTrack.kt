package fr.univlille.tac.lucy.data.model
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ITunesResponse(
    val resultCount: Int,
    val results: List<MusicTrackResponse>
)




@JsonClass(generateAdapter = true)
data class MusicTrackResponse(
    val trackId: Long?,
    val trackName: String?,
    val artistName: String?,
    val collectionName: String?,
    val trackTimeMillis: Long?,
    val artworkUrl100: String?,
    val previewUrl: String?
) {
    fun toMusicTrack() = MusicTrack(
        id = trackId?.toString() ?: "",
        title = trackName ?: "",
        artist = artistName ?: "",
        album = collectionName ?: "",
        duration = trackTimeMillis ?: 0L,
        imageUrl = artworkUrl100 ?: "",
        previewUrl = previewUrl ?: ""
    )
}

data class MusicTrack(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val imageUrl: String,
    val previewUrl: String,
    val isFavorite: Boolean = false
)
