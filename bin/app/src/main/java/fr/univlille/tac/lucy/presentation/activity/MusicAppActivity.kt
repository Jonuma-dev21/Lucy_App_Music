package fr.univlille.tac.lucy.presentation.activity

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.univlille.tac.lucy.data.db.LucyDatabase
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.preference.userPreferencesDataStore
import fr.univlille.tac.lucy.data.repository.MusicRepository
import fr.univlille.tac.lucy.data.repository.SearchRepository
import fr.univlille.tac.lucy.data.repository.UserPreferencesRepository
import fr.univlille.tac.lucy.presentation.ui.screen.MusicApp
import fr.univlille.tac.lucy.presentation.ui.screen.MusicScreenList
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModel
import fr.univlille.tac.lucy.presentation.viewmodel.MusicViewModelFactory
import fr.univlille.tac.lucy.presentation.viewmodel.SearchViewModel
import fr.univlille.tac.lucy.presentation.viewmodel.SearchViewModelFactory
import kotlin.getValue
import kotlin.lazy


class MusicAppActivity : ComponentActivity() {


    @SuppressLint("CoroutineCreationDuringComposition")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database: LucyDatabase by lazy { LucyDatabase.getDatabase(applicationContext) }
        val dao: TrackDao by lazy { database.trackDao() }
        val repository: MusicRepository by lazy { MusicRepository(dao) }
        val searchRepository: SearchRepository by lazy { SearchRepository(repository) }
        val preferencesRepository by lazy {
            UserPreferencesRepository(
                dataStore = applicationContext.userPreferencesDataStore
            )
        }

        val viewmusic: MusicViewModel by viewModels { MusicViewModelFactory(repository,preferencesRepository) }
        val searchViewModel: SearchViewModel by viewModels { SearchViewModelFactory(searchRepository) }


        setContent {
            MusicApp(viewmusic, searchViewModel)
            // MusicScreenList(viewmusic)
            // testMusicDatabase()
        }
    }
}




