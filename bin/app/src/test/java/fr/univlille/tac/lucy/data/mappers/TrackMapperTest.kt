package fr.univlille.tac.lucy.data.mappers

import fr.univlille.tac.lucy.data.api.model.FavoriteExport
import fr.univlille.tac.lucy.data.api.model.MusicTrack
import fr.univlille.tac.lucy.data.db.entities.TrackEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class TrackMapperTest {

    @Test
    fun musicTrackToEntity_preservesAllFields() {
        val track = MusicTrack(
            id = "123",
            title = "Song title",
            artist = "Artist",
            album = "Album",
            duration = 215_000L,
            imageUrl = "https://example.com/image.jpg",
            previewUrl = "https://example.com/preview.mp3",
            isFavorite = true
        )

        val expected = TrackEntity(
            id = "123",
            title = "Song title",
            artist = "Artist",
            album = "Album",
            duration = 215_000L,
            imageUrl = "https://example.com/image.jpg",
            previewUrl = "https://example.com/preview.mp3",
            isFavorite = true
        )

        assertEquals(expected, track.toEntity())
    }

    @Test
    fun trackEntityToMusicTrack_preservesAllFields() {
        val entity = TrackEntity(
            id = "456",
            title = "Another song",
            artist = "Another artist",
            album = "Another album",
            duration = 180_000L,
            imageUrl = "https://example.com/another-image.jpg",
            previewUrl = "https://example.com/another-preview.mp3",
            isFavorite = false
        )

        val expected = MusicTrack(
            id = "456",
            title = "Another song",
            artist = "Another artist",
            album = "Another album",
            duration = 180_000L,
            imageUrl = "https://example.com/another-image.jpg",
            previewUrl = "https://example.com/another-preview.mp3",
            isFavorite = false
        )

        assertEquals(expected, entity.toDomain())
    }

    @Test
    fun musicTrackToFavoriteExport_excludesFavoriteState() {
        val track = MusicTrack(
            id = "789",
            title = "Exported song",
            artist = "Export artist",
            album = "Export album",
            duration = 200_000L,
            imageUrl = "https://example.com/export-image.jpg",
            previewUrl = "https://example.com/export-preview.mp3",
            isFavorite = true
        )

        val expected = FavoriteExport(
            id = "789",
            title = "Exported song",
            artist = "Export artist",
            album = "Export album",
            duration = 200_000L,
            imageUrl = "https://example.com/export-image.jpg",
            previewUrl = "https://example.com/export-preview.mp3"
        )

        assertEquals(expected, track.toExport())
    }
}
