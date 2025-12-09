package fr.univlille.tac.lucy.presentation.activity

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import fr.univlille.tac.lucy.data.db.LucyDatabase
import fr.univlille.tac.lucy.data.mappers.toEntity
import fr.univlille.tac.lucy.data.repository.MusicRepository
import fr.univlille.tac.lucy.presentation.ui.screen.MusicListScreen
import fr.univlille.tac.lucy.presentation.ui.theme.LucyTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.getValue
import kotlin.text.insert

class MusicAppActivity : ComponentActivity() {
    private val database by lazy { LucyDatabase.getDatabase(this) }
    private val dao by lazy { database.trackDao() }
    private val repository by lazy { MusicRepository(dao) }

    @SuppressLint("CoroutineCreationDuringComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           // MusicListScreen()
            testMusicDatabase()
        }
    }

    private fun testMusicDatabase() {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                // 1. Recherche quelques musiques d'Eminem
                val tracks = repository.getTracks("Eminem")

                // 2. Insertion dans Room
                tracks.forEach { track ->
                    dao.insert(track.toEntity())
                    Log.d("MainActivity", "Inserted track: ${track.title} by ${track.artist}")
                }

                // 3. Récupérer toutes les pistes depuis la base pour vérifier
                val allTracks = dao.getAllTracks()
                allTracks.forEach { entity ->
                    Log.d("MainActivity", "DB Track: ${entity.title} - ${entity.artist}")
                }

                // 4. Test d'une recherche par nom
                val searchTrack = dao.getTrackByName("Lose Yourself")
                Log.d(
                    "MainActivity",
                    "Found track by name: ${searchTrack?.title} - ${searchTrack?.artist}"
                )

            } catch (e: Exception) {
                Log.e("MainActivity", "Error fetching tracks: ${e.message}", e)
            }
        }
    }
}



@Composable
fun MusicApp() {

            LucyTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Text(
                        text = "Music App",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }



