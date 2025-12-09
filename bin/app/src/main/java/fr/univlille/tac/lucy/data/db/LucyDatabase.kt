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
    entities = [TrackEntity::class, FavoriteTrack::class],
    version = 1,
    exportSchema = false
)
abstract class LucyDatabase : RoomDatabase() {

    abstract fun trackDao(): TrackDao
    abstract fun favoriteTrackDao(): FavoriteTrackDao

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
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
