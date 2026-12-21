package fr.univlille.tac.lucy.data.db.dao

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import fr.univlille.tac.lucy.data.db.LucyDatabase
import fr.univlille.tac.lucy.data.db.entities.TrackEntity
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TrackDaoTest {

    private lateinit var database: LucyDatabase
    private lateinit var trackDao: TrackDao

    @Before
    fun createDatabase() {
        val context = InstrumentationRegistry
            .getInstrumentation()
            .targetContext

        database = Room.inMemoryDatabaseBuilder(
            context,
            LucyDatabase::class.java
        ).build()

        trackDao = database.trackDao()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun insertTrack_thenRetrieveById() = runBlocking {
        // Arrange : préparer un morceau
        val track = TrackEntity(
            id = "track_1",
            title = "Numb",
            artist = "Linkin Park",
            album = "Meteora",
            duration = 185000L,
            imageUrl = "image.jpg",
            previewUrl = "preview.mp3",
            isFavorite = true
        )

        // Act : insérer le morceau
        trackDao.insertTrack(track)

        // Récupérer le morceau par son identifiant
        val result = trackDao.getTrackByIdOnce("track_1")

        // Assert : vérifier le résultat
        assertEquals(track, result)
    }

    @Test
    fun updateFavorite_changesTrackFavoriteStatus() = runBlocking {

    // Arrange: create a track that is not a favorite
    val track = TrackEntity(
        id = "track_2",
        title = "In The End",
        artist = "Linkin Park",
        album = "Hybrid Theory",
        duration = 216000L,
        imageUrl = "image.jpg",
        previewUrl = "preview.mp3",
        isFavorite = false
    )

        // Act: insert the track
        trackDao.insertTrack(track)

        // Change its favorite status
        trackDao.updateFavorite("track_2", true)

        // Retrieve the updated track
        val result = trackDao.getTrackByIdOnce("track_2")

        // Assert: verify the favorite status
        assertEquals(true, result?.isFavorite)
    }
}