package fr.univlille.tac.lucy.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import fr.univlille.tac.lucy.data.api.model.SortType
import fr.univlille.tac.lucy.data.api.model.UserPreferencesKeys
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UserPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {

    val sortTypeFlow: Flow<SortType> =
        dataStore.data.map { prefs ->
            SortType.valueOf(
                prefs[UserPreferencesKeys.SORT_TYPE] ?: SortType.RECENT.name
            )
        }

    suspend fun saveSortType(sortType: SortType) {
        dataStore.edit { prefs ->
            prefs[UserPreferencesKeys.SORT_TYPE] = sortType.name
        }
    }
}
