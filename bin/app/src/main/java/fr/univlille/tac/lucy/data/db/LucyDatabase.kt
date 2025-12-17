package fr.univlille.tac.lucy.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import fr.univlille.tac.lucy.data.db.dao.FavoriteTrackDao
import fr.univlille.tac.lucy.data.db.dao.TrackDao
import fr.univlille.tac.lucy.data.db.entities.FavoriteTrack
import fr.univlille.tac.lucy.data.db.entities.TrackEntity

@Database(
    entities = [TrackEntity::class], // plus FavoriteTrack
    version = 2, // version incrémentée pour migration
    exportSchema = false
)
abstract class LucyDatabase : RoomDatabase() {

    abstract fun trackDao(): TrackDao
    // plus de FavoriteTrackDao

    companion object {
        @Volatile
        private var INSTANCE: LucyDatabase? = null

        fun getDatabase(context: Context): LucyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LucyDatabase::class.java,
                    "lucy_database"
                )
                    // Migration simple ou destructive si tu ne veux pas conserver l'ancien schéma
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}

