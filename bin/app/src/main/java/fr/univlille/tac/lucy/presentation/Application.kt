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


    }
}
