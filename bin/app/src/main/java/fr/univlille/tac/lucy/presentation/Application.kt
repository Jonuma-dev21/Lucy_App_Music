package fr.univlille.tac.lucy.presentation

import android.app.Application
import android.util.Log
import fr.univlille.tac.lucy.data.db.LucyDatabase
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.data.repository.MusicRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MyApplication : Application() {

    // Database Room
    val database: LucyDatabase by lazy {
        LucyDatabase.getDatabase(this)
    }

    // DAO
    val dao: TrackDao by lazy {
        database.trackDao()
    }

    // Repository
    val repository: MusicRepository by lazy {
        MusicRepository(dao)
    }

    override fun onCreate() {
        super.onCreate()

        // Utilisation d'une coroutine pour lancer le test
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // 1. Recherche quelques musiques d'Eminem depuis iTunes
                val tracks = repository.getTracks("Eminem")

                // 2. On les insère dans la base Room
                tracks.forEach { track ->
                    dao.insert(track.toEntity())
                    Log.d("MyApp", "Inserted track: ${track.title} by ${track.artist}")
                }

                // 3. On récupère toutes les musiques depuis la base pour test
                val allTracks = dao.getAllTracks()
                allTracks.forEach { entity ->
                    Log.d("MyApp", "DB Track: ${entity.title} - ${entity.artist}")
                }

                // 4. Test d'une recherche par nom
                val searchTrack = dao.getTrackByName("Lose Yourself")
                Log.d("MyApp", "Found track by name: ${searchTrack?.title} - ${searchTrack?.artist}")

            } catch (e: Exception) {
                Log.e("MyApp", "Error fetching tracks: ${e.message}", e)
            }
        }
    }
}
