package fr.univlille.tac.lucy.data.api.model
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class ITunesResponse(
    val resultCount: Int,
    val results: List<MusicTrack>
)




@JsonClass(generateAdapter = true)
data class MusicTrack(
    @Json(name = "trackId") val id: String = "",
    @Json(name = "trackName") val title: String = "",
    @Json(name = "artistName") val artist: String = "",
    @Json(name = "collectionName") val album: String = "",
    @Json(name = "trackTimeMillis") val duration: Long = 0L,
    @Json(name = "artworkUrl100") val imageUrl: String = "",
    @Json(name = "previewUrl") val previewUrl: String = "",
    val isFavorite: Boolean = false
)

data class FavoriteExport(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val duration: Long,
    val imageUrl: String,
    val previewUrl: String
)
